package io.github.yurii.penki.model;

import java.util.ArrayList;
import java.util.Scanner;

public class Game {
  private Deck deck;
  private ArrayList<Player> players;
  private int currentPlayer;

  Scanner in = new Scanner(System.in);

  public Game() {
    deck = new Deck();
    players = new ArrayList<>();
  }

  // Main game loop
  public void startGame() {
    setup();
    while (!deck.isEmpty()) {
      takeTurnPhase1();
    }
  }

  // Initialising players and shuffling the deck
  public void setup() {
    System.out.println("How many players are going to play?: ");
    int numOfPlayers = Integer.parseInt(in.nextLine());
    while (players.size() < numOfPlayers) {
      String name = in.nextLine();
      addPlayer(name);
    }

    deck.shuffle();

    drawInitialCards();

    System.out.print("\033[H\033[2J");
  }

  // The first half of the game
  public void takeTurnPhase1() {
    Player player = players.get(currentPlayer);

    System.out.println("\n" + player.getName() + "'s turn.");
    System.out.println("1. Draw a card");
    Card card = askToDraw();

    while (true) {
      System.out.println("Cards left: " + deck.size());
      Player validPile = findTarget(card); // null means no pile is 1 rank lower
      boolean mustTake = (validPile == null);

      System.out.println();
      printHands();
      System.out.println();

      Player target;
      if (mustTake) {
        target = askWhoToGive(card, player, "You must take this card yourself.");
      } else {
        target = askWhoToGive(card, validPile, "You cannot place it there.");
      }
      target.getHand().add(card);

      // The card had nowhere to go, so the player took it and the turn ends
      if (mustTake || deck.isEmpty()) {
        break;
      }

      // The card was placed correctly, so the player draws again
      System.out.println();
      card = deck.draw();
      System.out.println("Drew: " + card);
    }

    currentPlayer = (currentPlayer + 1) % players.size();

    System.out.print("\033[H\033[2J");
  }

  public void takeTurnPhase2() {

  }

  public void endGame() {

  }

  public void addPlayer(String name) {
    players.add(new Player(name));
  }

  public void printTopCard() {
    for (Player player : players) {
      System.out.println(player.getName() + ":");
      for (int i = 0; i < player.getPenki().size(); i++) {
        System.out.print("|?|" + " ");
      }
      System.out.print(player.getHand().get(player.getHand().size() - 1) + " ");
    }
  }

  public void printHands() {
    // Print each player's hand
    System.out.println("----------------------------------------");
    for (Player player : players) {
      System.out.println(player.getName() + ":");
      for (int i = 0; i < player.getPenki().size(); i++) {
        System.out.print("|?|" + " ");
      }
      for (int i = 0; i < player.getHand().size(); i++) {
        System.out.print(player.getHand().get(i) + " ");
      }
      System.out.println();
      System.out.println();
    }
    System.out.print("\033[1A\033[2K");
    System.out.println("----------------------------------------");
  }

  public void drawInitialCards() {
    for (Player player : players) {
      player.drawPenki(deck);
      player.drawPenki(deck);
      player.drawCard(deck);
    }
  }

  public Card askToDraw() {
    Card card = null;
    String choice;
    while (card == null) {
      choice = in.nextLine();
      if (choice.equals("1")) {
        card = deck.draw();
        System.out.println();
        System.out.println("Drew: " + card);
      } else {
        System.out.println("Please enter 1 to draw a card.");
      }
    }
    return card;
  }

  // Closest player (starting with the current player, going right) whose top card
  // is 1 rank lower than the drawn card, or null if there is none
  private Player findTarget(Card drawn) {
    for (int i = 0; i < players.size(); i++) {
      Player p = players.get((currentPlayer + i) % players.size());
      ArrayList<Card> hand = p.getHand();
      if (!hand.isEmpty()
          && hand.get(hand.size() - 1).getRank().getValue() == drawn.getRank().getValue() - 1) {
        return p;
      }
    }
    return null;
  }

  // Asks who to give the card to. If 'required' is not null, only that player is
  // accepted.
  // Asks who to give the card to. Only 'required' is accepted; anything else
  // prints 'errorMessage'.
  private Player askWhoToGive(Card card, Player required, String errorMessage) {
    while (true) {
      System.out.println("Choose who to give " + card + " to:");
      for (int i = 0; i < players.size(); i++) {
        System.out.println((i + 1) + ". " + players.get((currentPlayer + i) % players.size()).getName());
      }

      int index;
      try {
        index = Integer.parseInt(in.nextLine()) - 1;
      } catch (NumberFormatException e) {
        index = -1;
      }

      if (index < 0 || index >= players.size()) {
        System.out.println("Please enter a number from 1 to " + players.size() + ".");
        continue;
      }

      Player chosen = players.get((currentPlayer + index) % players.size());
      if (chosen != required) {
        System.out.println(errorMessage);
        continue;
      }
      return chosen;
    }
  }
}