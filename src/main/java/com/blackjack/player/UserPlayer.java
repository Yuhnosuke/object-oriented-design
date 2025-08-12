package com.blackjack.player;

import java.util.Scanner;

import com.blackjack.hand.Hand;

public class UserPlayer extends Player {
  static private Scanner input = new Scanner(System.in);
  private int balance;

  public UserPlayer(int balance, Hand hand) {
    super(hand);
    this.balance = balance;
  }

  public int getBalance() {
    return balance;
  }

  public int placeBet(int amount) {
    if (amount > balance) {
      throw new Error("Insufficient funds");
    }
    balance -= amount;
    return amount;
  }

  public void receiveWinnings(int amount) {
    balance += amount;
  }

  @Override
  public boolean makeMove() {
    if (this.getHand().getScore() > 21) {
      return false;
    }
    System.out.print("Draw card? [y/n] ");
    String move = input.nextLine();
    return move.equals("y");
  }

}
