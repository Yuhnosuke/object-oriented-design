package com.connectfour.game;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import com.connectfour.grid.Grid;
import com.connectfour.grid.GridPosition;
import com.connectfour.player.Player;

public class Game {
  static Scanner input = new Scanner(System.in);
  private Grid grid;
  private int connectN;
  private Player[] players;
  private Map<String, Integer> score;
  private int targetScore;

  public Game(Grid grid, int connextN, int targetScore) {
    this.grid = grid;
    this.connectN = connextN;
    this.targetScore = targetScore;

    this.players = new Player[] {
        new Player("Player 1", GridPosition.YELLOW),
        new Player("Player 2", GridPosition.RED),
    };

    this.score = new HashMap<>();
    for (Player player : this.players) {
      this.score.put(player.getName(), 0);
    }
  }

  private void printBoard() {
    System.out.println("Board:");
    int[][] grid = this.grid.getGrid();
    for (int i = 0; i < grid.length; i++) {
      String row = "";
      for (int piece : grid[i]) {
        if (piece == GridPosition.EMPTY.ordinal()) {
          row += "0 ";
        } else if (piece == GridPosition.YELLOW.ordinal()) {
          row += "Y ";
        } else if (piece == GridPosition.RED.ordinal()) {
          row += "R ";
        }
      }
      System.out.println(row);
    }
    System.out.println();
  }

  private int[] playMove(Player player) {
    printBoard();
    System.out.println(player.getName() + "'s turn");
    int columnCount = this.grid.getColumns();

    System.out.println("Enter column between 0 and " + (columnCount - 1) + " to add piece: ");
    int moveColumn = input.nextInt();
    int moveRow = this.grid.placePiece(moveColumn, player.getPiece());
    return new int[] { moveRow, moveColumn };
  }

  private Player playRound() {
    while (true) {
      for (Player player : this.players) {
        int[] position = playMove(player);
        int row = position[0];
        int columns = position[1];
        GridPosition pieceColor = player.getPiece();
        if (this.grid.checkWin(this.connectN, row, columns, pieceColor)) {
          this.score.put(player.getName(), this.score.get(player.getName()) + 1);
          return player;
        }
      }
    }
  }

  public void play() {
    int maxScore = 0;
    Player winner = null;
    while (maxScore < this.targetScore) {
      winner = playRound();
      System.out.println(winner.getName() + " won the round");
      maxScore = Math.max(this.score.get(winner.getName()), maxScore);

      this.grid.initGrid();
    }
    System.out.println(winner.getName() + " won the game");
  }
}
