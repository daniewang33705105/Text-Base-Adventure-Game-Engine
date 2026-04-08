package view;
import javax.swing.*;
import java.awt.*;

public class BackgroundPanel extends JPanel {
  private Image backgroundImage;

  // Constructor to load the image
  public BackgroundPanel(String imagePath) {
	backgroundImage = new ImageIcon(imagePath).getImage();
  }

  @Override
  protected void paintComponent(Graphics g) {
	super.paintComponent(g);
	g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
  }

  public static void main(String[] args) {
	JFrame frame = new JFrame("JPanel with Background Image");
	BackgroundPanel panel = new BackgroundPanel("background.jpg"); // Provide the image path
	frame.setContentPane(panel);

	frame.setSize(800, 600);
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	frame.setVisible(true);
  }
}