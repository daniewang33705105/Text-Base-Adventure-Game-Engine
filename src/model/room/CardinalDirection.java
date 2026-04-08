package model.room;

/**
 * The CardinalDirection enumeration groups the four cardinal directions as constants.
 */
public enum CardinalDirection {
  NORTH("N", "North"),
  EAST("E", "East"),
  SOUTH("S", "South"),
  WEST("W", "West");

  private String letter;
  private String word;

  /**
   * Attaches to the enum String values of both the first letter and the full word of the direction.
   *
   * @param letter direction's first letter
   * @param word direction's matching word
   */
  CardinalDirection(String letter, String word) {
    this.letter = letter;
    this.word = word;
  }

  /**
   * Returns direction's first letter.
   * @return direction's first letter
   */
  public String getLetter() {
    return letter;
  }

  /**
   * Returns direction's matching String word
   * @return String direction
   */
  public String getWord() {
    return word;
  }
}
