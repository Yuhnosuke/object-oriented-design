package com.connectfour.grid;

public class Grid {
  private int rows;
  private int columns;

  private int[][] grid;

  public Grid(int rows, int columns) {
    this.rows = rows;
    this.columns = columns;
    initGrid();
  }

  public void initGrid() {
    this.grid = new int[rows][columns];
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < columns; c++) {
        grid[r][c] = GridPosition.EMPTY.ordinal();
      }
    }
  }

  public int getColumns() {
    return columns;
  }

  public int[][] getGrid() {
    return grid;
  }

  public boolean checkWin(int connectN, int row, int col, GridPosition piece) {
    // check horizontal
    int count = 0;
    for (int c = 0; c < this.columns; c++) {
      if (this.grid[row][c] == piece.ordinal()) {
        count++;
      } else {
        count = 0;
      }

      if (count == connectN) {
        return true;
      }
    }

    // check vertical
    count = 0;
    for (int r = 0; r < this.rows; r++) {
      if (this.grid[r][col] == piece.ordinal()) {
        count++;
      } else {
        count = 0;
      }

      if (count == connectN) {
        return true;
      }
    }

    // check diagonal
    count = 0;
    for (int r = 0; r < this.rows; r++) {
      int c = row + col - r; // row + col = r + c, for a diagonal
      if (c >= 0 && c < this.columns && this.grid[r][c] == piece.ordinal()) {
        count++;
      } else {
        count = 0;
      }
      if (count == connectN) {
        return true;
      }
    }

    // check anti-diagonal
    count = 0;
    for (int r = 0; r < this.rows; r++) {
      int c = col - row + r; // row - col = r - c, for an anti-diagonal
      if (c >= 0 && c < this.columns && this.grid[r][c] == piece.ordinal()) {
        count++;
      } else {
        count = 0;
      }
      if (count == connectN) {
        return true;
      }
    }

    return false;

  }

  public int placePiece(int column, GridPosition piece) {
    if (column < 0 || column >= this.columns) {
      throw new Error("Invalid column");
    }
    if (piece == GridPosition.EMPTY) {
      throw new Error("Invalid piece");
    }
    // Place piece in the lowest empty row
    for (int row = this.rows - 1; row >= 0; row--) {
      if (this.grid[row][column] == GridPosition.EMPTY.ordinal()) {
        this.grid[row][column] = piece.ordinal();
        return row;
      }
    }
    return -1;
  }
}
