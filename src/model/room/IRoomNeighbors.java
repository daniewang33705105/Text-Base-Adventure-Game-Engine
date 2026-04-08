package model.room;

import java.util.Map;

/**
 * The IRoomNeighbors interface manages a Room's neighboring rooms, so the avatar has access
 * to open rooms and is barred from locked rooms.
 */
public interface IRoomNeighbors {

  /**
   * Sets the value of the NEIGHBORS attribute at the given CardinalDirection to the given
   * room number.
   *
   * @param direction direction of neighboring room
   * @param room room number of neighbor
   */
  void setNeighbor(CardinalDirection direction, int room);

  /**
   * Returns the room at the given CardinalDirection. Not a copy. Returns null if the
   * neighboring room is blocked (either because there is no entrance or because a monster
   * or puzzle is blocking the entrance).
   *
   * @param direction direction of target room
   *
   * @return target room
   */
  IRoom getRoom(CardinalDirection direction);

  /**
   * Unlocks any rooms blocked by an obstacle. This is done by turning any negative numbers
   * into their positive counterparts so the room is returned when called by the
   * getRoom method.
   */
  void unlockRooms();

  /**
   * Returns the room number of a room at the given CardinalDirection     .
   *
   * @param direction direction of neighboring room
   * @return room number of neighboring room
   */
  int getRoomNumber(CardinalDirection direction);

  /**
   * Returns the rooms attribute.
   *
   * @return list of rooms
   */
  Map<Integer, IRoom> getRooms();
}
