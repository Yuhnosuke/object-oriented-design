package com.connectfour;

import java.util.Random;
import java.util.Scanner;

public class Game {
  final int PLAYER_NUMBERS = 2;
  final int GRID_ROWS = 6;
  final int GRID_COLUMNS = 7;
  private Player[] players;
  private Grid grid;
  private int connectN;

  private int rounds;
  private final Scanner sc;

  public Game(Scanner sc) {
    this.sc = sc;
  }

  private Player currentPlayer() {
    return players[rounds % players.length];
  }

  private void start() {
    initializeAppData();

    System.out.println("Connect " + connectN + " Started");

    while (true) {

      boolean isGameOver = playOneTurn();

      if (isGameOver) {
        System.out.println("Still play? Y for continue");
        if (!sc.nextLine().trim().equalsIgnoreCase("Y")) {
          break;
        } else {
          grid = new Grid(GRID_ROWS, GRID_COLUMNS);
          rounds = 0;
        }
      }

    }
    displaySummary();
  }

  private void displaySummary() {
    System.out.println("Total Ronds: " + rounds);
    System.out.println("Players Score");
    for (Player p : players) {
      System.out.println(p.getScore());
    }
  }

  private boolean playOneTurn() {
    System.out.println("\n--- Round: " + rounds + " ---");
    System.out.println("Current Turn: " + currentPlayer().getName());

    grid.displayGrid();

    obtainDisk();

    if (grid.isConnected(connectN, currentPlayer().getColor())) {
      grid.displayGrid();
      System.out.println(currentPlayer() + " wins.");
      currentPlayer().obtainScore();
      return true;
    }

    rounds++;
    return false;
  }

  private void obtainDisk() {
    while (true) {
      System.out.println(currentPlayer().getName() + ", place disc");

      try {
        int c = Integer.parseInt(sc.nextLine());
        if (grid.putDisk(c, currentPlayer().getColor())) {
          break;
        }
        System.out.println("Invalid move. Column is full or out of bounds. Try again.");

      } catch (NumberFormatException e) {
        e.printStackTrace();
      }
    }
  }

  private void initializeAppData() {
    players = new Player[PLAYER_NUMBERS];
    players[0] = new Player("Player 1");
    players[0].chooseColor(new Random().nextInt() > 0.5 ? Color.RED : Color.YELLOW);

    players[1] = new Player("Player 2");
    players[1].chooseColor(players[0].getColor() == Color.RED ? Color.YELLOW : Color.RED);

    grid = new Grid(GRID_ROWS, GRID_COLUMNS);
    connectN = 4;
    rounds = 0;
  }

  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      Game game = new Game(sc);
      game.start();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
