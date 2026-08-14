package com.connectfour;

public class Player {
  private String name;
  private Color color;
  private int score;

  public Player(String name) {
    this.name = name;
    this.score = 0;
  }

  public String getName() {
    return name;
  }

  public Color getColor() {
    return color;
  }

  public void chooseColor(Color color) {
    this.color = color;
  }

  public void obtainScore() {
    this.score += 1;
  }

  public int getScore() {
    return score;
  }

  @Override
  public String toString() {
    return "Player: " + this.name + ", Color: " + color;
  }
}
