package com.chess;

public class Knight extends Piece {

  public Knight(Color color) {
    super(color);
  }

  @Override
  public boolean isValidMove(int startRow, int startCol, int endRow, int endCol, Square[][] board) {
    if (!isWithinGrid(endRow, endCol))
      return false;

    int rowMovement = Math.abs(endRow - startRow);
    int colMovement = Math.abs(endCol - startCol);

    // the only valid move for knight is to move in an L shape, 1 block along the x
    // axis and 2 blocks along y, or vice versa. the knight can jump over pieces

    if (rowMovement == 2 && colMovement == 1 || rowMovement == 1 && colMovement == 2) {
      // there is a friendly piece
      if (board[endRow][endCol].getPiece() != null && board[endRow][endCol].getPiece().getColor() == this.getColor()) {
        return false;
      }

      // there is an enemy piece or the square is empty at the destination
      return true;
    }

    return false;
  }

  @Override
  public String getSymbol() {
    return (this.getColor() == Color.WHITE) ? "N" : "n";
  }

}