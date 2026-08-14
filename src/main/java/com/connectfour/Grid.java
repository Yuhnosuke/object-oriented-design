package com.connectfour;

public class Grid {
  private int rows;
  private int columns;
  private Color[][] grid;

  private int lastPlacedRow = -1;
  private int lastPlacedCol = -1;

  public Grid(int rows, int columns) {
    this.rows = rows;
    this.columns = columns;
    this.grid = new Color[rows][columns];
  }

  public int getRows() {
    return rows;
  }

  public int getColumns() {
    return columns;
  }

  public boolean putDisk(int c, Color color) {
    if (c < 0 || c >= columns) {
      return false;
    }
    if (isOverFlow(c)) {
      return false;
    }

    for (int r = rows - 1; r >= 0; r--) {
      if (!isOccupied(r, c)) {
        grid[r][c] = color;
        lastPlacedRow = r;
        lastPlacedCol = c;
        return true;
      }
    }
    return false;
  }

  public int getLastPlacedRow() {
    return lastPlacedRow;
  }

  public int getLastPlacedCol() {
    return lastPlacedCol;
  }

  public boolean isOccupied(int r, int c) {
    return grid[r][c] != null;
  }

  public boolean isOverFlow(int c) {
    for (int r = 0; r < rows; r++) {
      if (!isOccupied(r, c)) {
        return false;
      }
    }
    return true;
  }

  public void displayGrid() {
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < columns; c++) {
        System.out.print(grid[r][c] + "\t");
      }
      System.out.println();
    }
  }

  public boolean isConnected(int n, Color color) {
    if (lastPlacedRow == -1 || lastPlacedCol == -1) {
      return false;
    }

    return isConnectedHelper(n, color, 1, 0) ||
        isConnectedHelper(n, color, 0, 1) ||
        isConnectedHelper(n, color, 1, 1) ||
        isConnectedHelper(n, color, 1, -1);
  }

  public boolean isConnectedHelper(int n, Color color, int dr, int dc) {
    int count = 1;

    for (int i = 1; i < n; i++) {
      int nr = lastPlacedRow + dr * i;
      int nc = lastPlacedCol + dc * i;
      if (nr < 0 || nr >= rows || nc < 0 || nc >= columns || grid[nr][nc] != color) {
        break;
      }
      count++;
    }

    for (int i = 1; i < n; i++) {
      int nr = lastPlacedRow - dr * i;
      int nc = lastPlacedCol - dc * i;
      if (nr < 0 || nr >= rows || nc < 0 || nc >= columns || grid[nr][nc] != color) {
        break;
      }
      count++;
    }

    return count >= n;
  }

}
