package com.blackjack;

import com.blackjack.deck.Deck;
import com.blackjack.geme.GameRound;
import com.blackjack.hand.Hand;
import com.blackjack.player.Dealer;
import com.blackjack.player.UserPlayer;

public class Main {
  public static void main(String[] args) {
    UserPlayer player = new UserPlayer(1000, new Hand());
    Dealer dealer = new Dealer(new Hand());

    while (player.getBalance() > 0) {
      new GameRound(player, dealer, new Deck()).play();
    }
  }

}
