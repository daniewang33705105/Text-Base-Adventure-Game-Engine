package model.room;

import java.util.HashMap;
import java.util.Map;

/**
 * The RoomNeighbors class acts as a manager for a Room instance's "neighboring" rooms (i.e., the
 * rooms that a Player can access from the room they are currently in). These are stored using the
 * CardinalDirection enumeration to prevent more than four rooms being added.
 */
public class RoomNeighbors implements IRoomNeighbors{
  private final Map<CardinalDirection, Integer> NEIGHBORS; // Rewrite so value is [Integer, Room]
  private final Map<Integer, IRoom> ROOMS;

  /**
   * RoomNeighbors constructor takes in a list including all the Room objects in a Game. The
   * CardinalDirections in the HashMap are not set until after all the room's have been created.
   *
   * @param rooms list of game's room objects
   */
  public RoomNeighbors(Map<Integer, IRoom> rooms) {
    NEIGHBORS = new HashMap<CardinalDirection, Integer>();
    this.ROOMS = new HashMap<Integer, IRoom>(rooms);
  }

  @Override
  public void setNeighbor(CardinalDirection direction, int room) {
    if (NEIGHBORS.containsKey(direction)) {
      throw new IllegalArgumentException("Direction " + direction + " is already set");
    } else if (Math.abs(room) > ROOMS.size()) {
      throw new IllegalArgumentException("Room " + room + " does not exist");
    }
    else {
      NEIGHBORS.put(direction, room);
    }
  }

  @Override
  public IRoom getRoom(CardinalDirection direction) {
    if (NEIGHBORS.get(direction) < 1) {
      return null;
    }
    return ROOMS.get(NEIGHBORS.get(direction));
  }

  @Override
  public void unlockRooms() {
    for (CardinalDirection direction : NEIGHBORS.keySet()) {
      if (NEIGHBORS.get(direction) < 0) {
        NEIGHBORS.put(direction, Math.abs(NEIGHBORS.get(direction)));
      }
    }
  }

  @Override
  public int getRoomNumber(CardinalDirection direction) {
    return NEIGHBORS.get(direction);
  }

  @Override
  public Map<Integer, IRoom> getRooms() {
    return new HashMap<Integer, IRoom>(ROOMS);
  }
}
