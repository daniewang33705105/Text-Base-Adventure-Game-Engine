package model.game;

import java.util.List;
import java.util.Map;

import model.avatar.Avatar;
import model.elements.Fixtures;
import model.elements.Item;
import model.obstacle.Enemy;
import model.obstacle.Puzzle;
import model.room.IRoom;

/**
 * The IGame interface is the entrypoint to the game for both a controller in an MVC setup
 * and for interaction with JSON data files.
 */
public interface IGame {

  /**
   * Used by the AvatarController class to load a game. Changes the data of this
   * game from current data to a new JSON data set.
   *
   * @param data Game attribute data
   */
  void switchGame(JsonData data);

  /**
   * Return game name.
   *
   * @return game name
   */
  String getName();

  /**
   * Return game version.
   *
   * @return game version
   */
  String getVersion();

  /**
   * Returns this game's avatar attribute.
   *
   * @return game's Avatar object
   */
  Avatar getAvatar();

  /**
   * Returns a shallow copy of the Game's rooms in an ArrayList.
   *
   * @return game.Game's rooms
   */
  Map<Integer, IRoom> getRooms();

  /**
   * Return's a single room.Room instance given the room number. The index is offset because room numbers
   * are one-indexed.
   *
   * @param roomNumber desired room.Room instance's room number.
   * @return desire room.Room
   */
  IRoom getRoom(int roomNumber);

  /**
   * Returns a shallow copy of the items attribute.
   *
   * @return copy of item list
   */
  List<Item> getItems();

  /**
   * Returns an item with the given string name or null if the item does
   * not exist.
   *
   * @param name item name
   * @return desired item
   */
  Item getItem(String name);

  /**
   * Return shallow copy of fixtures attribute.
   *
   * @return copy of fixtures list
   */
  List<Fixtures> getFixtures();

  /**
   * Returns a specific Fixture matching the given String name or returns null if
   * fixture does not exist.
   *
   * @param name Fixture name
   * @return desire fixture
   */
  Fixtures getFixture(String name);

  /**
   * Returns a shallow copy of the monsters attribute.
   *
   * @return copy of the monsters list
   */
  List<Enemy> getMonsters();

  /**
   * Returns a specific Enemy matching the given String name or returns null if the Enemy
   * is not found.
   *
   * @param name monster name
   * @return desired monster
   */
  Enemy getMonster(String name);

  /**
   * Returns a shallow copy of the puzzles attribute.
   *
   * @return copy of puzzle list
   */
  List<Puzzle> getPuzzles();

  /**
   * Returns a specific Puzzle with the matching string name or null if the Puzzle does not exist.
   *
   * @param name fixture name
   * @return desired fixture
   */
  Puzzle getPuzzle(String name);

  /**
   * Saves the current Game instance in a json file through a JsonData class.
   */
  void save();

  /**
   * Restores a previous game by changing all the data in the current Game object with the
   * data from a JsonData object create from a json file.
   * @return
   */
  boolean restore();
}
