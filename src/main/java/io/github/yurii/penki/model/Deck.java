package io.github.yurii.penki.model;

import java.util.List;
import java.util.ArrayList;

public class Deck {
  private final List<Card> deck = new ArrayList<>();;

  public Deck() {
    for (Suit suit : Suit.values()) {
      for (Rank rank : Rank.values()) {
        deck.add(new Card(suit, rank));
      }
    }
  }

  public int size() {
    return deck.size();
  }

  public void shuffle() {
    java.util.Collections.shuffle(deck);
  }

  public boolean isEmpty() {
    return deck.size() <= 0;
  }

  public Card draw() {
    return deck.remove(deck.size() - 1);
  }
}
