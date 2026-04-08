package model.avatar;

import model.elements.IElements;
import model.holder.Bag;
import model.room.CardinalDirection;
import model.room.IRoom;
import model.room.Room;

public interface IAvatar {

  /**
   * move to the given direction.
   * @param direction
   * @return
   */
  public String moveRoom(CardinalDirection direction);

  /**
   * get room.
   * @return
   */
  public IRoom getLoc();

  /**
   * add item to bag.
   *
   * @param item
   * @return
   */
  public String addToBag(IElements item);


  /**
   * get the health info.
   * @return
   */
  public int getHealth();

  /**
   * set the health info.
   * @param health
   */
  public void setHealth(int health);

  /**
   * return player inventory status.
   * @return bag
   */
  public Bag getBag();

  /**
   * to String method
   * @return Player status
   */
  public String toString();

  /**
   * Name setter.
   */
  public void setName();

  /**
   * Setter for player's score
   * @param score player's score
   */
  public void setScore (int score);

  /**
   * getter for the score.
   * @return score.
   */
  public int getScore();

}
