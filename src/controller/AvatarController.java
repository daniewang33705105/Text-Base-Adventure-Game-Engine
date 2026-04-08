package controller;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import model.obstacle.Enemy;
import view.GameCommandReader;
import model.avatar.Avatar;
import model.elements.IElements;
import model.game.Game;
import model.holder.Bag;
import model.obstacle.IObstacle;
import model.room.CardinalDirection;

import static java.lang.System.exit;

/**
 * Controller class.
 */
public class AvatarController {
  private Game game;
  private GameCommandReader userReader;
  private Avatar player;
  private boolean save = false;
  private final String MENU = "To move, enter: (N)orth, (S)outh, (E)ast or (W)est.\n" +
          "Other actions: (I)nventory, (L)ook around the location, (U)se an item\n" +
          "(T)ake an item, (D)rop an item, or e(X)amine something. \n" +
          "(A)nswer a question or provide a text solution. \n" +
          "To end the game, enter (Q)uit to quit and exit.\n" +
          "To save the game, enter sa(V)e to quit and exit.\n" +
          "To restore the game, enter (R)estore.\n";

  /**
   * Controller constructor.
   * @param game
   * @param userReader
   */
  public AvatarController(Game game, GameCommandReader userReader) {
    this.game = game;
    this.userReader = userReader;
    this.player = this.game.getAvatar();
  }

  /**
   * Controller constructor for avatar unit test.
   * @param avatar
   */
  public AvatarController(Avatar avatar) {
    this.game = null;
    this.player = avatar;
  }

  /**
   * Gaming loop.
   */
  public void go() {

    // Get user's desired avatar name from userReader input
    userReader.sendOut("Please enter your name: ");
    this.userReader.getDataFromUser();

    // Set avatar name using the entire input given by user
    // MAYBE ADD LENGTH LIMIT ???
    game.getAvatar().setName(this.userReader.getLine());

    // Print menu of command options
    userReader.sendOut(MENU);

    // Continue the while loop while user has not quit
    while(userReader.getDataFromUser()) {

      // Call the control method, which manages the different input commands
      this.Control(userReader.getCommand(), userReader.getDetails());

      boolean monsterActive = game.getAvatar().getLoc().getObstacle() != null
              && game.getAvatar().getLoc().getObstacle() instanceof Enemy
              && game.getAvatar().getLoc().getObstacle().getActiveState();

      // Check if there is an active monster
      if (monsterActive) {
        IObstacle obstacle = game.getAvatar().getLoc().getObstacle();

        // Decrement avatar health based on monster damage and send necessary
        // update messages to userReader's output
        userReader.sendOut(obstacle.getEffects());
        game.getAvatar().setHealth(game.getAvatar().getHealth() + obstacle.getDamage());
        userReader.sendOut(game.getAvatar().toString());
      }

      boolean dead = game.getAvatar().getHealth() == 0;

      // If avatar dies, I mean goes to sleep, send game over message and end exit program
      if (dead) {
        userReader.sendOut("Game Over \n" + "Your score is: ");
        userReader.sendOut(String.valueOf(game.getAvatar().getScore()));
        exit(0);
      }

      // Reprint menu for each turn the user takes
      userReader.sendOut(MENU);
    }
  }

  /**
   * Control method.
   * @param instruction Sting of instruction and further instruct.
   * @return String of output
   */
  public String Control (String ... instruction) {
    String instruct = (instruction.length > 0) ? instruction[0] : "";

    //Moving.
    if (instruct.equalsIgnoreCase("W")
            || instruct.equalsIgnoreCase("West")
            || instruct.equalsIgnoreCase("E")
            || instruct.equalsIgnoreCase("East")
            || instruct.equalsIgnoreCase("N")
            || instruct.equalsIgnoreCase("North")
            || instruct.equalsIgnoreCase("S")
            || instruct.equalsIgnoreCase("South")) {
      for (CardinalDirection dir : CardinalDirection.values()) {
        if (dir.getLetter().equalsIgnoreCase(instruct)
                || dir.getWord().equalsIgnoreCase(instruct)) {

          String result = this.player.moveRoom(dir);
          userReader.sendOut(result);
          userReader.sendOut("You are now in: " + player.getLoc().getRoomName());
          userReader.sendOut(player.getLoc().getDescription());
          return result;
        }
      }
    }

    //Pick-up item.
    else if (instruct.equalsIgnoreCase("T")
            || instruct.equalsIgnoreCase("Take")) {
      String furtherInstruct = (instruction.length > 0) ? instruction[1] : "";

      // Get item from the avatar's current location
      IElements item = this.player.getLoc().getRoomItem(furtherInstruct);

      boolean itemPresent = item != null;

      // If item is in the room, add it to player's bag and remove it from player's location
      if (itemPresent) {
        userReader.sendOut(this.player.addToBag(item));
        return "";

      // Otherwise, return failure message
      } else{
        userReader.sendOut(furtherInstruct + " is not here!");
        return "";
      }
    }

    // Examine item
    else if (instruct.equalsIgnoreCase("I")
            || instruct.equalsIgnoreCase("Inventory")) {
      userReader.sendOut(player.getBag().toString());
      return player.getBag().toString();
    }
    //Look around.
    else if (instruct.equalsIgnoreCase("L")
            || instruct.equalsIgnoreCase("Look")) {
      userReader.sendOut(player.getLoc().toString());
      return player.getLoc().toString();
    }

    //Use item
    else if (instruct.equalsIgnoreCase("U")
            || instruct.equalsIgnoreCase("Use")) {
      String targetItem = (instruction.length > 0) ? instruction[1] : "";
      userReader.sendOut(player.useItem(targetItem));
      return "";
    }

    //Drop item.
    else if (instruct.equalsIgnoreCase("D")
            || instruct.equalsIgnoreCase("Drop")) {

      String furtherInstruct = (instruction.length > 0) ? instruction[1] : "";

      // removeFromBag takes the item out of the avatar's bag and places it in the player's
      // current location
      userReader.sendOut(player.removeFromBag(furtherInstruct));
      return "";
    }

    //examine item.
    else if (instruct.equalsIgnoreCase("X")
            || instruct.equalsIgnoreCase("Examine")) {
      String furtherInstruct = (instruction.length > 0) ? instruction[1] : "";

      userReader.sendOut(player.examine(furtherInstruct));
      return "";
    }

    // Solve puzzle with an answer.
    else if (instruct.equalsIgnoreCase("A")
            || instruct.equalsIgnoreCase("Answer")) {
      String answer = (instruction.length > 0) ? instruction[1] : "";
      userReader.sendOut(player.answerQuestion(answer));
      return "";
    }

    // Quit
    else if (instruct.equalsIgnoreCase("Q")
            || instruct.equalsIgnoreCase("Quit")) {

      userReader.sendOut("Game Quit \n");
      userReader.sendOut("Your current score is: ");
      userReader.sendOut(String.valueOf(player.getScore()));
      exit(0);
    }

    //Saving.
    else if (instruct.equalsIgnoreCase("V")
            || instruct.equalsIgnoreCase("Save")) {

      userReader.sendOut("Game saving");
      this.game.save();

      Path path = Paths.get(this.game.getName() + "_save_file.json");

      if (Files.exists(path)) {
        this.save = true;
        return "Game saving";
      } else {
        userReader.sendOut("Saving Failed");
        return "Saving Failed";
      }
    }

    //Restore
    else if (instruct.equalsIgnoreCase("R")
            || instruct.equalsIgnoreCase("Restore")) {

      userReader.sendOut("Game restoring");
      boolean loaded = this.game.restore();
      if (loaded == false) {
        return "Game file not found.";
      }
      this.player = this.game.getAvatar();
      return "Game restoring";
    }

    userReader.sendOut("I'm sorry, I didn't understand that command");
    return "";

  }

}
