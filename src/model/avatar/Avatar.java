package model.avatar;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import model.elements.IElements;
import model.elements.Item;
import model.game.AvatarData;
import model.game.Game;
import model.game.ItemData;
import model.holder.Bag;
import model.obstacle.Enemy;
import model.obstacle.IObstacle;
import model.room.CardinalDirection;
import model.room.IRoom;
import model.room.Room;

/**
 * Avatar class.
 */
public class Avatar implements IAvatar{

  private int score = 0;
  private Game game;
  private int health;
  private String name;
  private Bag inventory = new Bag(13);
  private IRoom loc;

  /**
   * Avatar constructor for testing.
   * @param health player health set to be 100
   * @param name Player name
   * @param init initial location
   */
  public Avatar(int health, String name, Room init) {
    this.health = health;
    this.name = name;
    this.loc = init;
  }

  /**
   * Avatar constructor.
   * @param game
   * @param avatar
   */
  public Avatar(Game game, AvatarData avatar) {
    this.game = game;
    this.health = avatar.getHealth();
    this.name = avatar.getName();
    this.loc = game.getRoom(avatar.getRoom());
    this.score = avatar.getScore();
    setInventory(avatar.getBag());
  }

  /**
   * Avatar constructor without name.
   * @param game
   */
  public Avatar(Game game) {
    this.game = game;
    this.health = 100;
    this.name = "";
    this.loc = this.game.getRoom(1);
  }

  /**
   * Avatar constructor without game and name.
   */
  public Avatar() {
    this.health = 100;
    this.name = "";
  }

  /**
   * Name setter.
   */
  public void setName() {
    Scanner scanner = new Scanner(System.in);
    String name = scanner.nextLine();
    this.name = name;
  }

  /**
   * name setter.
   * @param name
   */
  public void setName(String name) {
    this.name = name;
  }


  /**
   * Set Inventory.
   * @param inventory Inventory
   */
  private void setInventory(String inventory) {
    if (inventory != null) {
      List<String> itemsList = Arrays.asList(inventory.split("\\s*,\\s*"));
      for (String item : itemsList) {
        for (IElements i : this.game.getItems()) {
          if (i.getName().equals(item)) {
            this.inventory.addItem(i);
          }
        }
      }
    }
  }


  /**
   * set inventory with Item
   * @param items
   */
  private void setInventory(List<ItemData> items) {
    for (ItemData item : items) {
      Item itemObject = this.game.getItem("item");
      this.inventory.addItem(itemObject);
    }
  }

  /**
   * move to the given direction.
   * @param direction Cardinal Direction enum
   * @return
   */
  @Override
  public String moveRoom(CardinalDirection direction) {

    if (this.loc.getNeighbor(direction) == null) {
      return "fail to move";
    }

    this.loc = this.loc.getNeighbor(direction);
    return "Successfully move to next destination";

  }

  /**
   * Name getter.
   * @return player name
   */
  public String getName() {
    return this.name;
  }

  /**
   * getter for current location
   * @return current location room
   */
  public IRoom getLoc() {
    return this.loc;
  }

  /**
   * add item to bag.
   *
   * @param item IElement
   * @return True if success.
   */
  @Override
  public String addToBag(IElements item) {

    boolean successfulAdd = this.inventory.addItem(item);

    if(successfulAdd) {
      this.loc.getRoomItems().remove(item);
      return "Successfully added " + item.getName() + " to bag";
    } else {
      return "Not enough space to add " + item.getName() + " to bag";
    }
  }

  /**
   * Removes the item with the given name from the player's bag and places it in the
   * player's location. If there is no matching item, an error message is returned.
   *
   * @param name name of target item
   * @return item with matching name
   */
  public String removeFromBag(String name) {
    for (IElements item : this.inventory.getItem()) {
      if (item.getName().equalsIgnoreCase(name)) {
        this.inventory.removeItem(name);
        this.loc.getRoomItems().add(item);
        return "Successfully removed " + item.getName() + " from bag";
      }
    }
    return name + " is not in your bag";
  }

  /**
   * get the health info.
   * @return return health info
   */
  @Override
  public int getHealth() {
    return this.health;
  }

  /**
   * set the health info.
   * @param health health setter
   */
  @Override
  public void setHealth(int health) {
    this.health = health;
  }

  /**
   * return player inventory status.
   * @return bag
   */
  @Override
  public Bag getBag() {
    return this.inventory;
  }


  /**
   * Setter for player's score
   * @param score player's score
   */
  public void setScore (int score) {
    this.score = this.score + score;
  }

  /**
   * getter for the score.
   * @return score.
   */
  public int getScore() {
    return this.score;
  }

  /**
   * Searches through the avatar's inventory and the avatar's current room to see if the given
   * string matches an IElement's name. Returns a String description of the name if it is present
   * or an error message if it is not.
   *
   * @param elementName name of examined element
   * @return description of element
   */
  public String examine(String elementName) {

    // Return information about avatar if input is self
    if (elementName.equalsIgnoreCase("self")) {
      return toString();
    }

    // Return description of the item if it is in the room
    IElements roomItem = loc.getRoomItem(elementName);
    if (roomItem != null) {
      return roomItem.getDescription();
    }

    // Return description of the fixture
    IElements roomFixture = loc.getRoomFixture(elementName);
    if (roomFixture != null) {
      return roomFixture.getDescription();
    }

    // Return description of the item if it is in your bag
    IElements bagItem = null;
    for (IElements element : inventory.getItem()) {
      if (element.getName().equalsIgnoreCase(elementName)) {
        bagItem = element;
        return bagItem.getDescription();
      }
    }

    // Return error if the element is not found
    return elementName + " is not here!";
  }

  /**
   * Avatar uses an item to solve the obstacle in the current room. Searches for the given
   * String in the avatar's bag. If it is not present, return an error message. If the
   * obstacle is successfully cleared, return a positive outcome message. Otherwise, return
   * an error message. Method also decrements item usage counter, and removes items when
   * they have no uses left.
   *
   * @param name name of used item
   *
   * @return outcome of item use
   */
  public String useItem(String name) {

    // Find item in avatar's inventory
    for (IElements item : inventory.getItem()) {
      if (item.getName().equalsIgnoreCase(name)) {
        String outcome = loc.solveObstacle(name);

        IObstacle obstacle = game.getAvatar().getLoc().getObstacle();

        // Check if the obstacle was solved
        boolean obstacleCleared;
        if (obstacle instanceof Enemy) {
          obstacleCleared = outcome.equals(
                  "You have cleared the monster for " + obstacle.getValue() + " points!");
        } else {
          obstacleCleared = obstacle != null
                  && outcome.equals(
                  "You have solved the puzzle for " + obstacle.getValue() + " points!");
        }

        // Increment score if the obstacle was solved
        if (obstacleCleared) {
          score += obstacle.getValue();
        }

        item.decrementUsesRemaining();

        // Remove item from bag and send error message if usage limit is reached
        if (item.usesRemaining() <= 0) {
          getBag().removeItem(item.getName());
          return outcome
                  + "\nMaximum usage limit reached. " + item.getName() + " is destroyed.";
        }

        return outcome;
      }
    }

    // Return error message if item is not in bag
    return name + " is not in your bag.";
  }

  public String answerQuestion(String answer) {

    answer = "'" + answer + "'";
    String outcome = loc.solveObstacle(answer);

    IObstacle obstacle = this.getLoc().getObstacle();

    // Check if the obstacle was solved
    boolean obstacleCleared;
    if (obstacle instanceof Enemy) {
      obstacleCleared = outcome.equals(
              "You have cleared the monster for " + obstacle.getValue() + " points!");
    } else {
      obstacleCleared = obstacle != null
              && outcome.equals(
              "You have solved the puzzle for " + obstacle.getValue() + " points!");
    }

    // Increment score if the obstacle was solved
    if (obstacleCleared) {
      score += obstacle.getValue();
    }

    return outcome;
  }

  /**
   * to String method
   * @return Player status
   */
  @Override
  public String toString() {
    String status = "";
    if (this.health <= 0 )
      status =  HEALTH_STATUS.SLEEP.getText();
    if(this.health < 40)
      status =  HEALTH_STATUS.WOOZY.getText();
    if(this.health < 70)
      status =  HEALTH_STATUS.FATIGUED.getText();
    if(this.health >=70)
      status =  HEALTH_STATUS.AWAKE.getText();

    String result = "Name: " + this.name
            + "\n Health: " + this.health + " feeling " + status;
    return result;
  }
}
