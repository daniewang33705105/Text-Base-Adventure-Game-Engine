package model.room;

import java.util.List;
import java.util.Map;

import model.elements.IElements;
import model.obstacle.IObstacle;

/**
 * The IRoom interface represents the location of the player's avatar. It contains all the
 * data necessary for the player to interact with elements in their location.
 */
public interface IRoom {

  /**
   * Creates a RoomNeighbors class that tracks a room's neighboring rooms.
   *
   * @param rooms list of all room's in Game
   */
  void createNeighbors(Map<Integer, IRoom> rooms);

  /**
   * Returns room name.
   *
   * @return room name
   */
  String getRoomName();

  /**
   * Returns room number.
   *
   * @return room number
   */
  int getRoomNumber();

  /**
   * Returns description of room.
   *
   * @return room description
   */
  String getDescription();

  /**
   * Returns the room at the given room.CardinalDirection relative to the current room.Room instance.
   *
   * @param direction room.CardinalDirection of target room
   * @return target room
   */
  IRoom getNeighbor(CardinalDirection direction);

  /**
   * Returns the room number of the neighboring room at the given CardinalDirection.
   *
   * @param direction direction of neighboring room from current room
   *
   * @return neighboring room number
   */
  int getNeighborNumber(CardinalDirection direction);

  /**
   * Returns room obstacle.
   *
   * @return room's obstacle
   */
  IObstacle getObstacle();

  /**
   * Returns room picture.
   *
   * @return room's picture
   */
  String getPicture();

  /**
   * Returns the RoomFixtures attribute.
   *
   * @return roomFixtures
   */
  List<IElements> getRoomFixtures();

  /**
   * Returns a specific fixture from the room fixtures attribute based on the given String name.
   *
   * @param fixtureName name of target fixture
   * @return fixture with matching name
   */
  IElements getRoomFixture(String fixtureName);

  /**
   * Returns the roomItems attribute.
   *
   * @return roomItems
   */
  List<IElements> getRoomItems();

  /**
   * Returns a specific item from the roomItems attribute based on the given String name.
   *
   * @param itemName name of target item
   * @return item with matching name
   */
  IElements getRoomItem(String itemName);

  /**
   * Takes in a "solution" for the room's obstacle (enemy or puzzle). Returns a String
   * stating the outcome (success or failure) or if nothing happened (i.e., there is no obstacle
   * present.
   *
   * @param solution solution to room obstacle
   *
   * @return String reporting success or failure
   */
  String solveObstacle(String solution);
}
