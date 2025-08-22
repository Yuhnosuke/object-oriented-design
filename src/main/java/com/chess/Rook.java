package com.chess;

public class Rook extends Piece {

  public Rook(Color color) {
    super(color);
  }

  @Override
  public boolean isValidMove(int startRow, int startCol, int endRow, int endCol, Square[][] board) {
    return MovementUtil.isValidStraightMove(startRow, startCol, endRow, endCol, this.getColor(), board);
  }

  @Override
  public String getSymbol() {
    return (this.getColor() == Color.WHITE) ? "R" : "r";
  }

}