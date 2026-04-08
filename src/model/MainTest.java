package model;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;

import enginedriver.GameEngineApp;

public class MainTest {

  public static void main(String[] args) throws IOException {

		// Pass game file, source input and output to start the game.
		GameEngineApp gameEngineApp = new GameEngineApp("json_files/align_quest_game_elements.json", new InputStreamReader(System.in), System.out);

		// Start the game flow.
		gameEngineApp.start();

	}
}