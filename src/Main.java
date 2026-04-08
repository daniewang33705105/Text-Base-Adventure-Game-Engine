import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

import enginedriver.GameEngineApp;

public class Main {

  private static String version;
  private static String gameFile;
  private static String sourceFile;
  private static String targetFile;


  public static void main(String[] args) throws IOException {


	// Test the flows by uncommenting the following 4 lines of code.
	//args = new String[]{"json_files/align_quest_game_elements.json", "-text"};
	//args = new String[]{"json_files/align_quest_game_elements.json", "-graphics"};
	//args = new String[]{"json_files/align_quest_game_elements.json", "-batch", "myInput.txt"};
	//args = new String[]{"json_files/align_quest_game_elements.json", "-batch", "myInput.txt", "myOutput.txt"};


	// Establish what game type user wants to play.
	version = args[1].trim();
	System.out.println( "Version: " + version);

	// Establish the game the user wants to access.
	gameFile = args[0].trim();
	System.out.println( "Game file: " + gameFile);



	//**************************************
	// Play the game manually via the console/terminal.
	// Input: Terminal, Output: Terminal
	// game_engine.jar json_files/align_quest_game_elements.json -text
	//**************************************
	// Check the game version requested.
	if (version.contains("text")) {
	  System.out.println( "Playing game: " + gameFile);

	  // Pass game file, source input and output to start the game.
	  GameEngineApp gameEngineApp = new GameEngineApp(gameFile, new InputStreamReader(System.in), System.out);

	  // Start the game flow.
	  gameEngineApp.start();
	}

	//**************************************
	// Play the game through the view controller/graphical interface.
	// Input: FileReader, Output: Terminal
	// game_engine.jar json_files/align_quest_game_elements.json -graphics
	//**************************************
	// Check the game version requested.
	if (version.contains("graphics")) {

	  // Send a boolean to GameEngineApp to signify a graphics based game
	  boolean graphicsOn = true;

	  // Pass game file, source input and output to start the game.
	  GameEngineApp gameEngineApp = new GameEngineApp(gameFile, new InputStreamReader(System.in), System.out, graphicsOn);

	  // Start the game flow.
	  gameEngineApp.start();
	}

	//**************************************
	// Start playing the game from file instructions and transfer to the console/terminal.
	// Input: FileReader, Output: Terminal
	// game_engine.jar json_files/align_quest_game_elements.json -batch sourceFile
	//**************************************
	// Check the game version requested.
	if (version.contains("batch") && args.length == 3) {
	  sourceFile = args[2];
 	  FileReader fileReader = new FileReader(sourceFile);

	  //Pass game file, source input and output to start the game.
	  GameEngineApp gameEngineApp = new GameEngineApp(gameFile, fileReader, System.out);
	  gameEngineApp.start();

	}

	//**************************************
	// Start playing the game from file instructions and the output is written to a file.
	// Input: FileReader, Output: FileWriter
	// game_engine.jar json_files/align_quest_game_elements.json -batch sourceFile targetFile
	//**************************************
	// Check the game version requested.
	  if (version.contains("batch") && args.length == 4) {
		sourceFile = args[2];
		targetFile = args[3];
	    FileReader fileReader = new FileReader(sourceFile);
        FileWriter fileWriter = new FileWriter(targetFile);

	 //Pass game file, source input and output to start the game.
	      GameEngineApp gameEngineApp = new GameEngineApp(gameFile, fileReader, fileWriter);
	      gameEngineApp.start();

	}

  }
}