package io.github.yurii.penki.model;

enum Suit {
  DIAMOND("\u2666"),
  CLUB("\u2663"),
  HEART("\u2665"),
  SPADE("\u2660");

  private final String suit;

  private Suit(String suit) {
    this.suit = suit;
  }

  public String getSuit() {
    return suit;
  }
}
