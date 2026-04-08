package model.room;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import model.elements.IElements;
import model.game.Game;
import model.game.RoomData;
import model.obstacle.IObstacle;

/**
 * The Room class represents the location of the player's avatar. It is the central hub for any
 * interactable elements in the game including roomItems, roomFixtures, puzzles, and monsters.
 */
public class Room implements IRoom {
  private final Game GAME;
  private final String NAME;
  private final int NUMBER;
  private final String DESCRIPTION;
  private final int[] DIRECTIONS;
  private IRoomNeighbors neighbors;
  private IObstacle obstacle;
  private final List<IElements> ROOM_ITEMS;
  private final List<IElements> ROOM_FIXTURES;
  private final String PICTURE;

  /**
   * Room's overloaded constructor takes in all the necessary elements that make up the Room
   * as specified below.
   *
   * @param roomName the name of the room
   * @param roomNumber the room number
   * @param description a String description of the room
   * @param n room number of room to the north
   * @param s room number of room to the south
   * @param e room number of room to the east
   * @param w room number of room to the west
   * @param puzzle the puzzle in the room
   * @param monster the puzzle in the room
   * @param items the roomItems in the room
   * @param fixtures the roomFixtures in the room
   * @param picture image that depicts the room
   */
  public Room(Game game, String roomName, int roomNumber, String description,
              int n, int s, int e, int w, String puzzle,
              String monster, String items, String fixtures,
              String picture) {
    this.GAME = game;
    this.NAME = roomName;
    this.NUMBER = roomNumber;
    this.DESCRIPTION = description;
    this.DIRECTIONS = new int[]{n, s, e, w};
    this.neighbors = new RoomNeighbors(this.GAME.getRooms());
    setNeighbors();
    setObstacle(monster, puzzle);
    this.ROOM_ITEMS = new ArrayList<>();
    setRoomItems(items);
    this.ROOM_FIXTURES = new ArrayList<>();
    setRoomFixtures(fixtures);
    this.PICTURE = picture;
  }

  /**
   * Room constructor that takes in a Game and a RoomData object. The Game is set as the Room's
   * game attribute so the room can access any necessary data from the Game class. The RoomData
   * object is an intermediary class between Room and the JSON file containing the data
   * specifications for a specific Room instance.
   *
   * @param game Room's game attribute
   * @param data attribute data for Room
   */
  public Room(Game game, RoomData data) {
    this.GAME = game;
    this.NAME = data.getRoomName();
    this.NUMBER = data.getRoomNumber();
    this.DESCRIPTION = data.getDescription();
    this.PICTURE = data.getPicture();

    // Save room numbers of neighbor rooms in an array
    this.DIRECTIONS = new int[]{data.getN(), data.getS(), data.getE(), data.getW()};

    // Set room obstacle so there is no more than one monster XOR puzzle
    setObstacle(data.getMonster(), data.getPuzzle());

    // Fill roomItems attribute with Item instances created with ItemData instances
    this.ROOM_ITEMS = new ArrayList<>();
    setRoomItems(data.getItems());

    // Fill roomFixtures attribute with Fixtures instances created with FixtureData instances
    this.ROOM_FIXTURES = new ArrayList<>();
    setRoomFixtures(data.getFixtures());
  }

  @Override
  public void createNeighbors(Map<Integer, IRoom> rooms) {
    this.neighbors = new RoomNeighbors(rooms);
    setNeighbors();
  }

  /**
   * Sets the neighbor rooms based on the numbers from the JSON data. The order of the numbers in
   * the directions array must be n, s, e, w.
   *
   */
  private void setNeighbors() {
    this.neighbors.setNeighbor(CardinalDirection.NORTH, DIRECTIONS[0]);
    this.neighbors.setNeighbor(CardinalDirection.SOUTH, DIRECTIONS[1]);
    this.neighbors.setNeighbor(CardinalDirection.EAST, DIRECTIONS[2]);
    this.neighbors.setNeighbor(CardinalDirection.WEST, DIRECTIONS[3]);
  }

  /**
   * Processes a String of Item names (format: 'item1, item2, etc') and adds the corresponding
   * Item object to the roomItems attribute.
   *
   * @param roomItems String of Item names
   */
  private void setRoomItems(String roomItems) {

    // Check that roomItems exists
    if (roomItems != null) {

      // Create a list of strings containing the names of items
      List<String> itemsList = Arrays.asList(roomItems.split("\\s*,\\s*"));

      // Check each name and see if it matches any items in the Game's item list
      for (String item : itemsList) {
        for (IElements i : this.GAME.getItems()) {

          // Add the Item to roomItems if the name matches
          if (i.getName().equals(item)) {
            this.ROOM_ITEMS.add(i);
          }
        }
      }
    }
  }

  /**
   * Processes a String of Fixture names (format: 'fixture1, fixture2, etc') and adds the
   * corresponding Fixture object to the roomFixtures attribute.
   *
   * @param roomFixtures String of Fixture names
   */
  private void setRoomFixtures(String roomFixtures) {

    // Check that roomFixtures exists
    if (roomFixtures != null) {

      // Create a list of strings containing the names of fixtures
      List<String> fixturesList = Arrays.asList(roomFixtures.split("\\s*,\\s*"));

      // Check each name and see if it matches any fixtures in the Game's fixture list
      for (String fixture : fixturesList) {
        for (IElements i : this.GAME.getFixtures()) {

          // Add the fixture to roomFixtures if the name matches
          if (i.getName().equals(fixture)) {
            this.ROOM_FIXTURES.add(i);
          }
        }
      }
    }
  }

  /**
   * Sets the obstacle parameter and ensures that there is no more than one enemy XOR one puzzle.
   *
   * @param enemy name of Enemy
   * @param puzzle name of Puzzle
   */
  private void setObstacle(String enemy, String puzzle) {

    // Case where there is no obstacle
    if (enemy == null && puzzle == null) {
      this.obstacle = null;

    // Case where there is a monster
    } else if (puzzle == null) {
      this.obstacle = GAME.getMonster(enemy);

    // Case where there is a puzzle
    } else if (enemy == null) {
      this.obstacle = GAME.getPuzzle(puzzle);

    // Throw an error if more than one is included
    } else {
      throw new IllegalArgumentException(
              "Only one enemy or one puzzle may be included, not both"
      );
    }
  }

  @Override
  public String getRoomName() {
    return NAME;
  }

  @Override
  public int getRoomNumber() {
    return NUMBER;
  }

  @Override
  public String getDescription() {
    if (this.obstacle != null) {
      return this.DESCRIPTION + getObstacle().getDescription();
    }
    return this.DESCRIPTION;
  }

  @Override
  public IRoom getNeighbor(CardinalDirection direction) {
    return neighbors.getRoom(direction);
  }

  @Override
  public int getNeighborNumber(CardinalDirection direction) {
    return neighbors.getRoomNumber(direction);
  }

  @Override
  public IObstacle getObstacle() {
    return obstacle;
  }

  @Override
  public String getPicture() {
    return PICTURE;
  }

  @Override
  public List<IElements> getRoomFixtures() {
    return ROOM_FIXTURES;
  }

  @Override
  public IElements getRoomFixture(String fixtureName) {
    for (IElements element: this.ROOM_FIXTURES) {
      if (element.getName().equalsIgnoreCase(fixtureName)) {
        return element;
      }
    }

    return null;
  }

  @Override
  public List<IElements> getRoomItems() {
    return this.ROOM_ITEMS;
  }

  @Override
  public IElements getRoomItem(String itemName) {
    for (IElements element: this.ROOM_ITEMS) {
      if (element.getName().equalsIgnoreCase(itemName)) {
        return element;
      }
    }

    return null;
  }

  @Override
  public String solveObstacle(String solution) {

    // Check that there is an obstacle
    if (obstacle != null && obstacle.getActiveState()) {

      // Get success or failure response from the obstacle class
      String response = this.obstacle.checkSolution(solution);

      // "Unlock" any rooms that were blocked by the obstacle if the solution was successful
      if (!this.obstacle.getActiveState()) {
        this.neighbors.unlockRooms();
      }

      return response;
    }

    // If there is no obstacle, there is nothing to solve!
    return "Nothing happened!";
  }

  @Override
  public String toString() {

    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("You are in ")
            .append(NAME)
            .append(".\n")
            .append(DESCRIPTION)
            .append("\n");
    if (!ROOM_ITEMS.isEmpty()) {
      stringBuilder.append("The items you see here:\n");
      for (IElements item : ROOM_ITEMS) {
        stringBuilder.append(item.getName()).append("\n");
      }
    } else {
      stringBuilder.append("There are no items in this room.\n");
    } if (!ROOM_FIXTURES.isEmpty()) {
      stringBuilder.append("The fixtures you see here:\n");
      for (IElements fixture : ROOM_FIXTURES) {
        stringBuilder.append(fixture.getName()).append("\n");
      }
    } else {
      stringBuilder.append("There are no fixtures in this room.\n");
    }

    return stringBuilder.toString();
    }
  }