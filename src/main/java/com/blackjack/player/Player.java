package com.blackjack.player;

import com.blackjack.card.Card;
import com.blackjack.hand.Hand;

public abstract class Player {

  private Hand hand;

  public Player(Hand hand) {
    this.hand = hand;
  }

  public Hand getHand() {
    return hand;
  }

  public void clearHand() {
    this.hand = new Hand();
  }

  public void addCard(Card card) {
    this.hand.addCard(card);
  }

  abstract boolean makeMove();

}
