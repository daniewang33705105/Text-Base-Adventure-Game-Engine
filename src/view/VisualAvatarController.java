package view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Timer;
import java.util.TimerTask;

import model.avatar.Avatar;
import model.elements.IElements;
import model.game.Game;
import model.holder.Bag;
import model.holder.RoomContents;
import model.obstacle.Enemy;
import model.obstacle.IObstacle;
import model.room.CardinalDirection;
import model.room.Room;

import static java.lang.System.exit;

/**
 * Controller class.
 */
public class VisualAvatarController implements ActionListener {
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
  //Changed
  private GameFrame view;

  /**
   * Controller constructor.
   * @param game
   * @param userReader
   */
  public VisualAvatarController(Game game, GameCommandReader userReader, GameFrame view) {
	//Changed
	this.game = game;
	this.userReader = userReader;
	this.player = this.game.getAvatar();
	this.view = view;
	this.view.setEventHandler(this);
  }

  /**
   * Controller constructor for avatar unit test.
   * @param avatar
   */
  public VisualAvatarController(Avatar avatar) {
	this.game = null;
	this.player = avatar;
  }

  @Override
  public void actionPerformed(ActionEvent e) {
	Control(e.getActionCommand());
  }

  public Avatar getAvatar() {
	return this.player;
  }

  public void go1() throws IOException {
	if (this.view != null) {
	  this.view.updateActionResult("It's great to have you on board");
	  this.view.updateCurrentLoc("You are now in: " + player.getLoc().getRoomName());
	  this.view.updateRoomContent("<html><div style='width:300px;'>" +
			  player.getLoc().getDescription() + "</div></html>");
	  this.view.updateRoomInventory(player.getLoc().getRoomItems(), player.getLoc().getRoomFixtures());
		this.view.updateRoomPic(player.getLoc().getPicture());
	}
	this.view.display();
	this.view.nameEnter();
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

	  // If avatar dies, send game over message and end exit program
	  if (dead) {
		userReader.sendOut("Game Over \n" + "Your score is: ");
		userReader.sendOut(String.valueOf(game.getAvatar().getScore()));
		//changed
		if (this.view != null) {
		  this.view.updateActionResult("Game Over, " + "Your score is: " +
				  String.valueOf(game.getAvatar().getScore()));
		}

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

	//Moving. updated
	if (instruct.equalsIgnoreCase("W") || instruct.equalsIgnoreCase("E") ||
			instruct.equalsIgnoreCase("N")|| instruct.equalsIgnoreCase("S")) {
	  for (CardinalDirection dir : CardinalDirection.values()) {
		if (dir.getLetter().equalsIgnoreCase(instruct)) {

		  String result = this.player.moveRoom(dir);

		  //changed
		  if (this.view != null) {
				this.view.updateBattleResult("");
			this.view.updateActionResult(result);
			this.view.updateCurrentLoc("You are now in: " + player.getLoc().getRoomName());
			this.view.updateRoomContent("<html><div style='width:300px;'>" +
					player.getLoc().getDescription() + "</div></html>");
			this.view.updateRoomPic(player.getLoc().getPicture());
			this.view.clearMonster();
			this.view.updateRoomInventory(player.getLoc().getRoomItems(), player.getLoc().getRoomFixtures());

		  }
		  return result;
		}
	  }
	}

	//Pick-up item. updated
	else if (instruct.equalsIgnoreCase("T")) {
	  String furtherInstruct = (instruction.length > 0) ? instruction[1] : "";
	  for (IElements items : this.player.getLoc().getRoomItems()) {
		if (items.getName().equalsIgnoreCase(furtherInstruct)) {
			if (this.player.getBag().checkUsage(items)) {
				this.player.addToBag(items);
				this.player.getLoc().getRoomItems().remove(items);
				//Changed
				if (this.view != null) {
					this.view.updateActionResult("Successfully pick up");
					this.view.updateRoomInventory(player.getLoc().getRoomItems(), player.getLoc().getRoomFixtures());
					this.view.updatePlayerInventory(player.getBag());
				}
				return "Successfully pick up";
			}
			this.view.updateActionResult("not enough space");
			return "not enough space";
		}
	  }
	  //Changed
	  if (this.view != null) {
		this.view.updateActionResult("There is no such thing here");
	  }
	  return "There is nothing here";
	}

	// Examine item x
	else if (instruct.equalsIgnoreCase("I")) {
	  return player.getBag().toString();
	}

	//Look around. x
	else if (instruct.equalsIgnoreCase("L")) {
	  return player.getLoc().toString();
	}

	//Use item updated
	else if (instruct.equalsIgnoreCase("U")) {
	  String targerItem = (instruction.length > 0) ? instruction[1] : "";
	  for (IElements item : this.player.getBag().getItem()) {
		if (item.getName().equalsIgnoreCase(targerItem)) {
		  String outcome = this.player.getLoc().solveObstacle(item.getName());

		  IObstacle obstacle = game.getAvatar().getLoc().getObstacle();
		  if (obstacle != null
				  && !(obstacle.getActiveState())) {
			this.player.setScore(obstacle.getValue() + this.player.getScore());
			this.view.clearMonster();
		  }
		  if (this.view != null) {
			this.view.updateActionResult(outcome);
		  }
		  item.decrementUsesRemaining();
		  if (item.usesRemaining() == 0) {
			this.player.getBag().removeItem(item.getName());

			if (this.view != null) {
			  this.view.updateActionResult("Maximum usage limit reached. " + item.getName() + " is destroyed");
				this.view.updatePlayerInventory(player.getBag());
			}
			return "Maximum usage limit reached. " + item.getName() + " is destroyed";
		  }
		  return outcome;
		}
	  }
	  if (this.view != null) {
		this.view.updateActionResult("There is no such thing in your bag");
	  }
	  return "There is no such thing in your bag";
	}

	//Drop item. updated
	else if (instruct.equalsIgnoreCase("D")) {
	  String furtherInstruct = (instruction.length > 0) ? instruction[1] : "";
	  for (IElements items : this.player.getBag().getItem()) {
		if (items.getName().equalsIgnoreCase(furtherInstruct)) {
		  this.player.getBag().removeItem(items.getName());
		  this.player.getLoc().getRoomItems().add(items);
		  if (this.view != null) {
			this.view.updateActionResult("Item Dropped");
			this.view.updateRoomInventory(player.getLoc().getRoomItems(), player.getLoc().getRoomFixtures());
			this.view.updatePlayerInventory(player.getBag());
		  }
		  return "Item Dropped";
		}
	  }
	  if (this.view != null) {
		this.view.updateActionResult("There is no such thing in your bag");
	  }
	  return "There is no such thing in your bag";
	}

	//examine item. updated
	else if (instruct.equalsIgnoreCase("X")) {
	  String furtherInstruct = (instruction.length > 1) ? instruction[1] : "";
	  Bag bag1 = player.getBag();
	  for (IElements items : bag1.getItem()) {
		if (items.getName().equalsIgnoreCase(furtherInstruct)) {
		  if (this.view != null) {
			this.view.updateActionResult("<html><div style='width:300px;'>" +
					items.getDescription() + "</div></html>");
		  }
		  return items.getDescription();
		}
	  }

	  for (IElements items : player.getLoc().getRoomItems()) {
		if (items.getName().equalsIgnoreCase(furtherInstruct)) {
		  if (this.view != null) {
			this.view.updateActionResult("<html><div style='width:300px;'>" +
					items.getDescription() + "</div></html>");
		  }
		  return items.getDescription();
		}
	  }

		for (IElements fixtures : player.getLoc().getRoomFixtures()) {
			if (fixtures.getName().equalsIgnoreCase(furtherInstruct)) {
				if (this.view != null) {
					this.view.updateActionResult("<html><div style='width:300px;'>" +
									fixtures.getDescription() + "</div></html>");
				}
				return fixtures.getDescription();
			}
		}

	  if(furtherInstruct.equalsIgnoreCase("self")) {
		if (this.view != null) {
		  this.view.updateActionResult(player.toString());
		}
		return player.toString();
	  }
	}

	// Solve puzzle with an answer.
	else if (instruct.equalsIgnoreCase("A")) {
	  String answer = (instruction.length > 0) ? instruction[1] : "";
	  String outcome = this.player.answerQuestion(answer);
	  if (this.view != null) {
		this.view.updateActionResult(outcome);
	  }
	  return outcome;
	}

	// Quit updated
	else if (instruct.equalsIgnoreCase("Q")) {

	  if ( !this.save ) {
        /*
        userReader.sendOut("Game haven't save yet \n");
        userReader.sendOut("Do you really want to Quit (Yes/No)?");
        Scanner scanner = new Scanner(System.in);
        String confirm = scanner.nextLine();
        if (confirm.equalsIgnoreCase("Yes")) {
          userReader.sendOut("Game Quit \n");
          userReader.sendOut("Your current score is: ");
          userReader.sendOut(player.getScore());
          exit(0);
        }
        else if (confirm.equalsIgnoreCase("No")) {
          userReader.sendOut("Game Resume");
          return "Game Resume";
        }
        else {
          userReader.sendOut("I guess you're gonna keep playing");
          return "I guess you're gonna keep playing";
        }
        */

	  }

	  if (this.view != null) {
		this.view.updateActionResult(
				"<html><div style='width:300px;'>" +
						"Game Quit \n" + "Your current score is: " +
						String.valueOf(player.getScore()) +
						"</div></html>");

	  }

	  exit(0);

	}

	//Saving. updated
	else if (instruct.equalsIgnoreCase("V")) {

	  if (this.view != null) {
		this.view.updateActionResult("Game saving");
	  }
	  this.game.save();

	  Path path = Paths.get(this.game.getName() + "_save_file.json");

	  if (Files.exists(path)) {
		this.save = true;
		if (this.view != null) {
		  this.view.updateActionResult("Game saving");
		}
		return "Game saving";
	  } else {
		if (this.view != null) {
		  this.view.updateActionResult("Saving Failed");
		}
		return "Saving Failed";
	  }
	}

	//Restore updated
	else if (instruct.equalsIgnoreCase("R")) {

	  boolean loaded = this.game.restore();
	  if (loaded == false) {
		if (this.view != null) {
		  this.view.updateActionResult("Game file not found.");
		}
		return "Game file not found.";
	  }
	  this.player = this.game.getAvatar();
	  if (this.view != null) {
		this.view.updateActionResult("Game restoring");
		this.view.updateRoomPic(this.player.getLoc().getPicture());
		if (this.player.getLoc().getObstacle() != null && this.player.getLoc().getObstacle().getActiveState()) {
			this.view.updateMonsterPic(this.player.getLoc().getObstacle().getImage());
		} else {
			this.view.clearMonster();
		}
		this.view.updateCurrentLoc("You are now in: " + player.getLoc().getRoomName());
		this.view.updateRoomContent("<html><div style='width:300px;'>" +
						player.getLoc().getDescription() + "</div></html>");
		this.view.updateRoomInventory(
						this.player.getLoc().getRoomItems(), player.getLoc().getRoomFixtures());
		this.view.updatePlayerInventory(this.player.getBag());
	  }
	  return "Game restoring";
	}

	if (this.view != null) {
	  this.view.updateActionResult("Please enter a valid move");
	}
	return "";

  }

}