package enginedriver;

import com.google.gson.Gson;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

import controller.AvatarController;
import model.game.Game;
import model.game.JsonData;
import view.GameCommandReader;
import view.GameFrame;
import view.VisualAvatarController;

public class GameEngineApp {

  private String gameFileName = "align_quest_game_elements.json";
  private Reader source;
  private Appendable output;
  private boolean graphicsOn = false;

  public GameEngineApp(String gameFileName, Reader source, Appendable output) {
	this.gameFileName = gameFileName;
	this.source = source;
	this.output = output;
  }

  public GameEngineApp(String gameFileName, Reader source, Appendable output, boolean graphicsOn) {
	this.gameFileName = gameFileName;
	this.source = source;
	this.output = output;
	this.graphicsOn = graphicsOn;
  }


  public void start() throws IOException {
	FileReader reader;

	{
	  try {
		reader = new FileReader(this.gameFileName);
	  } catch (FileNotFoundException e) {
		throw new RuntimeException(e);
	  }

	  if (!this.graphicsOn) {
		Gson gson = new Gson();
		JsonData data = gson.fromJson(reader, JsonData.class);
		Game game = new Game(data);

		GameCommandReader userReader = new GameCommandReader(this.source, this.output);
		AvatarController control =
				new AvatarController(game, userReader);
		control.go();
	  }

	  if (this.graphicsOn) {
		Gson gson = new Gson();
		JsonData data = gson.fromJson(reader, JsonData.class);
		Game game = new Game(data);

		GameCommandReader userReader = new GameCommandReader(this.source, this.output);
		GameFrame frame = new GameFrame("Play On!");
		VisualAvatarController control =
				new VisualAvatarController(game, userReader, frame);
		control.go1();
	  }


	}
  }
}
