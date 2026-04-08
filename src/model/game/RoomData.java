package model.game;

import com.google.gson.annotations.SerializedName;

import model.obstacle.Enemy;
import model.obstacle.Puzzle;
import model.room.CardinalDirection;
import model.room.IRoom;

/**
 * RoomData is an intermediary class between a JSON file and the Room class. Stores
 * all needed data to create a Room from a JSON file using a Gson object. Gson objects
 * use the default constructor to create Data objects.
 */
public class RoomData {
  @SerializedName("room_name")
  private String roomName;

  @SerializedName("room_number")
  private int roomNumber;

  @SerializedName("description")
  private String description;

  @SerializedName("N")
  private int N;

  @SerializedName("S")
  private int S;

  @SerializedName("E")
  private int E;

  @SerializedName("W")
  private int W;

  @SerializedName("puzzle")
  private String puzzle;

  @SerializedName("monster")
  private String monster;

  @SerializedName("items")
  private String items;

  @SerializedName("fixtures")
  private String fixtures;

  @SerializedName("picture")
  private String picture;

  /**
   * RoomData constructor takes a Room and converts its data back into Room for
   * storage in a JSON.
   *
   * @param room Room object being saved
   */
  public RoomData(IRoom room) {
    this.roomName = room.getRoomName();
    this.roomNumber = room.getRoomNumber();
    this.description = room.getDescription();
    this.N = room.getNeighborNumber(CardinalDirection.NORTH);
    this.S = room.getNeighborNumber(CardinalDirection.SOUTH);
    this.E = room.getNeighborNumber(CardinalDirection.EAST);
    this.W = room.getNeighborNumber(CardinalDirection.WEST);
    if (room.getObstacle() instanceof Enemy) {
      this.monster = room.getObstacle().getName();
    } else if (room.getObstacle() instanceof Puzzle) {
      this.puzzle = room.getObstacle().getName();
    }
    this.items = "";
    for (int i = 0; i < room.getRoomItems().size() - 1; i++) {
      this.items += (room.getRoomItems().get(i).getName() + ", ");
    }
    if (!room.getRoomItems().isEmpty()) {
      this.items += room.getRoomItems().get(room.getRoomItems().size() - 1).getName();
    }
    this.fixtures = "";
    for (int i = 0; i < room.getRoomFixtures().size() - 1; i++) {
      this.fixtures += (room.getRoomFixtures().get(i).getName() + ", ");
    }
    if (!room.getRoomFixtures().isEmpty()) {
      this.fixtures += room.getRoomFixtures().get(room.getRoomFixtures().size() - 1).getName();
    }
    this.picture = room.getPicture();
  }

  public String getRoomName() {
    return roomName;
  }

  public int getRoomNumber() {
    return roomNumber;
  }

  public String getDescription() {
    return description;
  }

  public int getN() {
    return N;
  }

  public int getS() {
    return S;
  }

  public int getE() {
    return E;
  }

  public int getW() {
    return W;
  }

  public String getPuzzle() {
    return puzzle;
  }

  public String getMonster() {
    return monster;
  }

  public String getItems() {
    return items;
  }

  public String getFixtures() {
    return fixtures;
  }

  public String getPicture() {
    return picture;
  }
}
