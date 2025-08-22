package com.chess;

public class Square {
  private Piece piece;
  private Color color;

  public Square(Color color) {
    this.color = color;
  }

  public Piece getPiece() {
    return piece;
  }

  public void setPiece(Piece piece) {
    this.piece = piece;
  }

  public Color getColor() {
    return color;
  }

}
