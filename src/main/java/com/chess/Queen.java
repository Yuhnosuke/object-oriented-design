package com.chess;

public class Queen extends Piece {

  public Queen(Color color) {
    super(color);
  }

  @Override
  public boolean isValidMove(int startRow, int startCol, int endRow, int endCol, Square[][] board) {
    return MovementUtil.isValidStraightMove(startRow, startCol, endRow, endCol, this.getColor(), board)
        || MovementUtil.isValidDiagonalMove(startRow, startCol, endRow, endCol, this.color, board);
  }

  @Override
  public String getSymbol() {
    return (this.getColor() == Color.WHITE) ? "Q" : "q";
  }

}