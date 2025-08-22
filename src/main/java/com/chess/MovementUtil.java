package com.chess;

public class MovementUtil {

  public static boolean isValidStraightMove(int startRow, int startCol, int endRow, int endCol, Color color,
      Square[][] board) {
    if (!Piece.isWithinGrid(endRow, endCol))
      return false;

    int rowMovement = Math.abs(endRow - startRow);
    int colMovement = Math.abs(endCol - startCol);

    if ((rowMovement != 0 && colMovement != 0) || (rowMovement == 0 && colMovement == 0)) {
      return false;
    } else {
      // Determine the direction of movement
      int rowIncrement = (endRow > startRow) ? 1 : -1;
      int colIncrement = (endCol > startCol) ? 1 : -1;

      if (rowMovement == 0) { // Moving horizontally
        int y = startCol + colIncrement;
        while (y != endCol) {
          if (board[startRow][y].getPiece() != null) {
            return false; // There's a piece blocking the path
          }
          y += colIncrement;
        }
      } else { // Moving vertically
        int x = startRow + rowIncrement;
        while (x != endRow) {
          if (board[x][startCol].getPiece() != null) {
            return false; // There's a piece blocking the path
          }
          x += rowIncrement;
        }
      }

      // Check the destination square
      if (board[endRow][endCol].getPiece() != null && board[endRow][endCol].getPiece().getColor() == color) {
        return false;
      }

      return true;
    }
  }

  public static boolean isValidDiagonalMove(int startRow, int startCol, int endRow, int endCol, Color color,
      Square[][] board) {
    if (!Piece.isWithinGrid(endRow, endCol))
      return false;

    int rowMovement = Math.abs(endRow - startRow);
    int colMovement = Math.abs(endCol - startCol);

    if (rowMovement == 0 || colMovement == 0)
      return false;

    if (rowMovement == colMovement) {
      int rowIncrement = (endRow > startRow) ? 1 : -1;
      int colIncrement = (endCol > startCol) ? 1 : -1;

      // our initial movement
      int x = startRow + rowIncrement;
      int y = startCol + colIncrement;

      // while we haven't reached our destination
      while (x != endRow && y != endCol) {
        // friendly piece is blocking the path.
        if (board[x][y].getPiece() != null) {
          if (board[x][y].getPiece().getColor() == color) {
            return false; // A friendly piece is blocking the path
          }
          return false; // An enemy piece blocks the path

        }

        x += rowIncrement;
        y += colIncrement;
      }

      if (board[endRow][endCol].getPiece() != null && board[endRow][endCol].getPiece().getColor() == color) {
        return false;
      }
      return true;

    } else {
      return false;
    }
  }

}