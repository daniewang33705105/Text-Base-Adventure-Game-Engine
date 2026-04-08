package view;

import com.google.gson.Gson;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import model.game.Game;
import model.game.JsonData;

public class VisualTest {
  public static void main(String [] args) throws IOException {
	FileReader reader;
	{
	  try {
		reader = new FileReader("test/align_quest_game_elements.json");
	  } catch (FileNotFoundException e) {
		throw new RuntimeException(e);
	  }
	}

	Gson gson = new Gson();
	JsonData data = gson.fromJson(reader, JsonData.class);
	Game game = new Game(data);

	GameCommandReader userReader = new GameCommandReader();
	GameFrame frame = new GameFrame("Test game");

	VisualAvatarController controller = new VisualAvatarController(game, userReader, frame);
	controller.go1();
  }
}