package com.chess;

public class Bishop extends Piece {
  public Bishop(Color color) {
    super(color);
  }

  @Override
  public boolean isValidMove(int startRow, int startCol, int endRow, int endCol, Square[][] board) {
    return MovementUtil.isValidDiagonalMove(startRow, startCol, endRow, endCol, this.getColor(), board);
  }

  @Override
  public String getSymbol() {
    return (this.getColor() == Color.WHITE) ? "B" : "b";
  }

}