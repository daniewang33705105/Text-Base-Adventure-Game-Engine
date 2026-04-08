package view;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.*;
import model.elements.IElements;
import model.holder.Bag;
import model.holder.RoomContents;
import model.obstacle.Enemy;
import model.obstacle.IObstacle;


import static java.lang.System.exit;

public class GameFrame extends JFrame {

  private VisualAvatarController controller;

  //Menu
  private JMenuItem save;
  private JMenuItem restore;
  private JMenuItem quit;
  private JMenuItem about;


  //RoomPic Panel
  private JPanel PicPanel;
	private JLayeredPane RoomPic;
	private JLabel RoomPicLabel;
	private JLabel MonsterPicLabel;

  //RoomContent panel
	private JPanel ScrollPanel;
  private JPanel ContentPanel;
  private JLabel CurrentLoc;
  private JLabel RoomContent;
  private JLabel ActionResult;
  private JLabel BattleContent;


  //Control Panel
  private JPanel ControlPanel;
  private JPanel DirectPanel;
  private JButton btnNorth;
  private JButton btnEast;
  private JButton btnSouth;
  private JButton btnWest;
  private JPanel ActionPanel;
  private JButton btnTake;
  private JButton btnExamine;
  private JButton btnAnswer;

  //Dynamic List
  private JPanel InventPanel;
  private DefaultListModel<String> listModel;
  private JList<String> list;
  private JButton btnInspect;
  private JButton btnUse;
  private JButton btnDrop;
  private JScrollPane scrollPane;

  //popup
  private DefaultListModel<String> listModel1;

  private String selectedItem;
  private String inspectClicked;

  public GameFrame(String caption) {
	super(caption);
	setSize(1000, 800);
	setLocation(350,200);
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


	PicPanel = new JPanel();
	PicPanel.setBackground(new Color(255, 255, 255));
	PicPanel.setLayout(null);
	RoomPic = new JLayeredPane();
	RoomPic.setOpaque(true);
	RoomPic.setLayout(null);
	RoomPic.setBounds(20, 20, 460,330);
	RoomPic.setBackground(new Color(74, 122, 100));
	RoomPicLabel = new JLabel();
	RoomPicLabel.setBounds(5,5,450,320);
	MonsterPicLabel = new JLabel();
	MonsterPicLabel.setBounds(150,100,150,150);
	RoomPic.add(RoomPicLabel, Integer.valueOf(1));
	RoomPic.add(MonsterPicLabel, Integer.valueOf(2));
	PicPanel.add(RoomPic);

	InventPanel = new JPanel();
	InventPanel.setBackground(new Color(74, 122, 100));
	InventPanel.setLayout(null);
	listModel = new DefaultListModel<>();
	list = new JList<>(listModel);
	scrollPane = new JScrollPane(list);
	listModel.addElement("self");
	scrollPane.setBounds(150, 30, 200,200);
	scrollPane.getViewport().setBackground(new Color(109, 150, 131));
	list.addMouseListener(new MouseAdapter() {
	  @Override
	  public void mouseClicked(MouseEvent e) {
		selectedItem = list.getSelectedValue();
		checkAndReturnInspect();
		checkBattle();
	  }
	});
	list.setBackground(new Color(109, 150, 131));
	btnDrop = new JButton("Drop");
	btnDrop.setBounds(205, 260, 80, 20);
	btnDrop.setBackground(new Color(13, 60, 39));
	btnDrop.setForeground(Color.WHITE);
	btnDrop.setFont(new Font("Arial", Font.BOLD, 10));
	btnDrop.setOpaque(true);
	btnDrop.setContentAreaFilled(true);
	btnDrop.setBorderPainted(false);
	btnDrop.addActionListener(new ActionListener() {
		@Override
		public void actionPerformed(ActionEvent e) {
		inspectClicked = "D";
		checkAndReturnDrop();
		checkBattle();
		}
	});
	btnInspect = new JButton("Inspect");
	btnInspect.setBounds(105, 260, 80, 20);
	btnInspect.setBackground(new Color(13, 60, 39));
	btnInspect.setForeground(Color.WHITE);
	btnInspect.setFont(new Font("Arial", Font.BOLD, 10));
	btnInspect.setOpaque(true);
	btnInspect.setContentAreaFilled(true);
	btnInspect.setBorderPainted(false);
	btnInspect.addActionListener(new ActionListener() {
	  @Override
	  public void actionPerformed(ActionEvent e) {
		inspectClicked = "X";
		checkAndReturnInspect();
		checkBattle();
	  }
	});
	btnUse = new JButton("Use");
	btnUse.setBounds(305, 260, 80, 20);
	btnUse.setBackground(new Color(13, 60, 39));
	btnUse.setForeground(Color.WHITE);
	btnUse.setFont(new Font("Arial", Font.BOLD, 10));
	btnUse.setOpaque(true);
	btnUse.setContentAreaFilled(true);
	btnUse.setBorderPainted(false);
	btnUse.addActionListener(new ActionListener() {
	  @Override
	  public void actionPerformed(ActionEvent e) {
		inspectClicked = "U";
		checkAndReturnUse();
		checkBattle();
	  }
	});
	InventPanel.add(scrollPane);
	InventPanel.add(btnDrop);
	InventPanel.add(btnInspect);
	InventPanel.add(btnUse);

	//Content
	ContentPanel = new JPanel();
	ContentPanel.setBackground(new Color(74, 122, 100));
	ContentPanel.setLayout(null);
	ScrollPanel = new BackgroundPanel("src/Assets/scroll.png");
	ScrollPanel.setLayout(null);
	ScrollPanel.setBackground(new Color(74, 122, 100));
	ScrollPanel.setBounds(15,0,470,370 );
	CurrentLoc = new JLabel("CurrentLoc");
	CurrentLoc.setBounds(50, 120, 500, 20);
	CurrentLoc.setFont(new Font("Arial", Font.BOLD, 12));
	CurrentLoc.setBackground(new Color(0, 0, 0, 0));
	RoomContent = new JLabel("RoomContent");
	RoomContent.setBounds(50, 240, 500, 80);
	RoomContent.setFont(new Font("Arial", Font.BOLD, 12));
	RoomContent.setBackground(new Color(0, 0, 0, 0));
	BattleContent = new JLabel("Battle Content");
	BattleContent.setBounds(50, 150, 500, 80);
	BattleContent.setFont(new Font("Arial", Font.BOLD, 12));
	BattleContent.setBackground(new Color(0, 0, 0, 0));
	ActionResult = new JLabel("Action Result");
	ActionResult.setBounds(50, 40, 500, 80);
	ActionResult.setBackground(new Color(100, 0, 0, 0));
	ActionResult.setFont(new Font("Arial", Font.BOLD, 12));
	ScrollPanel.add(ActionResult);
	ScrollPanel.add(CurrentLoc);
	ScrollPanel.add(RoomContent);
	ScrollPanel.add(BattleContent);
	ContentPanel.add(ScrollPanel);

	//Control
	ControlPanel = new JPanel();
	ControlPanel.setLayout(null);
	ControlPanel.setBackground(new Color(74, 122, 100));
	DirectPanel = new BackgroundPanel("src/Assets/—Pngtree—compass_595571.png");
	DirectPanel.setBackground(new Color(74, 122, 100));
	DirectPanel.setBounds(150,40,200,200 );
	DirectPanel.setLayout(null);
	btnNorth = new JButton();
	btnNorth.setText("N");
	btnNorth.setBounds(75, 0, 50, 50);
	btnNorth.setBackground(new Color(13, 60, 39));
	btnNorth.setMargin(new Insets(0, 0, 0, 0));
	btnNorth.setForeground(Color.WHITE);
	btnNorth.setFont(new Font("Arial", Font.PLAIN, 10));
	btnNorth.setHorizontalAlignment(SwingConstants.CENTER);
	btnNorth.setVerticalAlignment(SwingConstants.CENTER);
	btnNorth.setOpaque(true);
	btnNorth.setContentAreaFilled(true);
	btnNorth.setBorderPainted(false);
	btnNorth.addActionListener(new ActionListener() {
	  @Override
	  public void actionPerformed(ActionEvent e) {
		controller.Control("N");
		checkBattle();
	  }
	});
	btnEast = new JButton("E");
	btnEast.setBounds(150, 75, 50, 50);
	btnEast.setBackground(new Color(13, 60, 39));
	btnEast.setMargin(new Insets(0, 0, 0, 0));
	btnEast.setForeground(Color.WHITE);
	btnEast.setFont(new Font("Arial", Font.PLAIN, 10));
	btnEast.setHorizontalAlignment(SwingConstants.CENTER);
	btnEast.setVerticalAlignment(SwingConstants.CENTER);
	btnEast.setOpaque(true);
	btnEast.setContentAreaFilled(true);
	btnEast.setBorderPainted(false);
	btnEast.addActionListener(new ActionListener() {
	  @Override
	  public void actionPerformed(ActionEvent e) {
		controller.Control("E");
		checkBattle();
	  }
	});
	btnSouth = new JButton();
	btnSouth.setText("S");
	btnSouth.setBounds(75, 150, 50, 50);
	btnSouth.setBackground(new Color(13, 60, 39));
	btnSouth.setMargin(new Insets(0, 0, 0, 0));
	btnSouth.setForeground(Color.WHITE);
	btnSouth.setFont(new Font("Arial", Font.PLAIN, 10));
	btnSouth.setHorizontalAlignment(SwingConstants.CENTER);
	btnSouth.setVerticalAlignment(SwingConstants.CENTER);
	btnSouth.setOpaque(true);
	btnSouth.setContentAreaFilled(true);
	btnSouth.setBorderPainted(false);
	btnSouth.addActionListener(new ActionListener() {
	  @Override
	  public void actionPerformed(ActionEvent e) {
		controller.Control("S");
		checkBattle();
	  }
	});
	btnWest = new JButton("W");
	btnWest.setBounds(0, 75, 50, 50);
	btnWest.setBackground(new Color(13, 60, 39));
	btnWest.setMargin(new Insets(0, 0, 0, 0));
	btnWest.setForeground(Color.WHITE);
	btnWest.setFont(new Font("Arial", Font.PLAIN, 10));
	btnWest.setHorizontalAlignment(SwingConstants.CENTER);
	btnWest.setVerticalAlignment(SwingConstants.CENTER);
	btnWest.setOpaque(true);
	btnWest.setContentAreaFilled(true);
	btnWest.setBorderPainted(false);
	btnWest.addActionListener(new ActionListener() {
	  @Override
	  public void actionPerformed(ActionEvent e) {
		controller.Control("W");
		checkBattle();
	  }
	});
	DirectPanel.add(btnNorth);
	DirectPanel.add(btnEast);
	DirectPanel.add(btnSouth);
	DirectPanel.add(btnWest);

	ActionPanel = new JPanel();
	ActionPanel.setBounds(0,250,500,200 );
	ActionPanel.setBackground(new Color(51, 97, 76));
	btnTake = new JButton("Take");
	btnTake.setBackground(new Color(13, 60, 39));
	btnTake.setForeground(Color.WHITE);
	btnTake.setFont(new Font("Arial", Font.BOLD, 10));
	btnTake.setOpaque(true);
	btnTake.setContentAreaFilled(true);
	btnTake.setBorderPainted(false);
	btnTake.addActionListener(new ActionListener() {
	  @Override
	  public void actionPerformed(ActionEvent e) {
		inspectClicked = "T";
		JFrame frame = RoomInvent();
		checkAndReturnTake(frame);
		checkBattle();
	  }
	});
	btnExamine = new JButton("Examine");
	btnExamine.setBackground(new Color(13, 60, 39));
	btnExamine.setForeground(Color.WHITE);
	btnExamine.setFont(new Font("Arial", Font.BOLD, 10));
	btnExamine.setOpaque(true);
	btnExamine.setContentAreaFilled(true);
	btnExamine.setBorderPainted(false);
	btnExamine.addActionListener(new ActionListener() {
	  @Override
	  public void actionPerformed(ActionEvent e) {
		inspectClicked = "X";
		JFrame frame = RoomInvent();
		checkAndReturn(frame);
		checkBattle();
	  }
	});
	btnAnswer = new JButton("Answer");
	btnAnswer.setBackground(new Color(13, 60, 39));
	btnAnswer.setForeground(Color.WHITE);
	btnAnswer.setFont(new Font("Arial", Font.BOLD, 10));
	btnAnswer.setOpaque(true);
	btnAnswer.setContentAreaFilled(true);
	btnAnswer.setBorderPainted(false);
	btnAnswer.setActionCommand("A");
	btnAnswer.addActionListener(new ActionListener() {
	  @Override
	  public void actionPerformed(ActionEvent e) {
		AnswerInput();
		checkBattle();
	  }
	});
	ActionPanel.add(btnTake);
	ActionPanel.add(btnExamine);
	ActionPanel.add(btnAnswer);

	ControlPanel.add(DirectPanel);
	ControlPanel.add(ActionPanel);



	JPanel test = new JPanel(new GridLayout(2,2, 5,5));
	test.add(PicPanel);
	test.add(ContentPanel);
	test.add(ControlPanel);
	test.add(InventPanel);

	setContentPane(test);
	this.setJMenuBar(this.buildMenu());


  }

  public JMenuBar buildMenu() {
    JMenuBar menuBar = new JMenuBar();
    JMenu menu = new JMenu("Menu");
    save = new JMenuItem("Save");
    save.setActionCommand("V");
    about = new JMenuItem("About");
    about.addActionListener((event) -> {
			AboutPage();
		});

    restore = new JMenuItem("Restore");
    restore.setActionCommand("R");
    quit = new JMenuItem("Quit");
    quit.addActionListener((event) -> {
            JOptionPane
                    .showMessageDialog(null,
                            "<html><div style='width:300px;'>" +
                                    "Game Quit \n" + "Your current score is: " +
                                    String.valueOf(this.controller.getAvatar().getScore()));
            exit(0);
    });

    menu.add(save);
    menu.add(restore);
    menu.add(about);
    menu.add(quit);
    menuBar.add(menu);
    return menuBar;

  }

  public void display() {
	this.setVisible(true);
  }

  public void updateRoomContent(String content) {
	this.RoomContent.setText(content);
  }

  public void updateCurrentLoc(String content) {
	this.CurrentLoc.setText(content);
  }

  public void updateActionResult(String content) {
	this.ActionResult.setText(content);
  }


  public void setEventHandler(VisualAvatarController controller) {
	this.controller = controller;
	this.setActionListener((ActionListener)controller);
  }

  public void setActionListener(ActionListener controller) {
	save.addActionListener(controller);
	restore.addActionListener(controller);
  }


  private boolean checkAndReturn(JFrame popupFrame) {
	if (this.selectedItem != null && this.inspectClicked.equalsIgnoreCase("X")) {
	  this.controller.Control("X", selectedItem);
	  inspectClicked = null;
	  selectedItem = null;
	  popupFrame.dispose();
	  return true;
	}
	return false;
  }

  private boolean checkAndReturnInspect() {
	if (this.selectedItem != null &&
					this.inspectClicked != null &&
					this.inspectClicked.equalsIgnoreCase("X")) {
	  this.controller.Control("X", selectedItem);
	  inspectClicked = null;
	  selectedItem = null;
	  return true;
	}
	return false;
  }

  private boolean checkAndReturnDrop() {
	if (selectedItem != null && inspectClicked == "D") {
	  this.controller.Control("D", selectedItem);
	  inspectClicked = null;
	  selectedItem = null;
	  return true;
	}
	return false;
  }

  private boolean checkAndReturnTake(JFrame frame) {
	if (selectedItem != null && inspectClicked == "T") {
	  this.controller.Control("T", selectedItem);
	  inspectClicked = null;
	  selectedItem = null;
	  frame.dispose();
	  return true;
	}
	return false;
  }

  private boolean checkAndReturnUse() {
	if (selectedItem != null && inspectClicked == "U") {
	  this.controller.Control("U", selectedItem);
	  inspectClicked = null;
	  selectedItem = null;
	  return true;
	}
	return false;
  }

  private JFrame RoomInvent() {
	JFrame popupFrame = new JFrame("Select an Item");
	popupFrame.setSize(300, 200);
	popupFrame.setLayout(new FlowLayout());

	// Ensure the existing listModel1 is used
	JList<String> itemList = new JList<>(listModel1);
	JScrollPane scrollPane = new JScrollPane(itemList);
	scrollPane.setPreferredSize(new Dimension(200, 100));

	// Add mouse listener to handle selection
	itemList.addMouseListener(new MouseAdapter() {
	  @Override
	  public void mouseClicked(MouseEvent e) {
		selectedItem = itemList.getSelectedValue();
		if (inspectClicked == "X") {
		  checkAndReturn(popupFrame);
		}
		else if (inspectClicked == "T") {
		  checkAndReturnTake(popupFrame);
		}
	  }
	});

	popupFrame.add(scrollPane);
	popupFrame.setVisible(true);
	popupFrame.setLocationRelativeTo(null);
	return popupFrame;

  }

  public void updateRoomInventory(List<IElements> list, List<IElements> list2) {

	if (listModel1 == null) {
	  listModel1 = new DefaultListModel<>();
	} else {
	  listModel1.clear();  // Clear old items before updating
	}

	for (IElements item : list) {
	  listModel1.addElement(item.getName());
	}
	for (IElements item : list2) {
		listModel1.addElement(item.getName());
	}

  }

  public void updatePlayerInventory(Bag list) {
	if (listModel == null) {
	  listModel = new DefaultListModel<>();
	}
	else {
	  listModel.clear();
	  listModel.addElement("self");// Clear old items before updating
	}

	for (IElements item : list.getItem()) {
	  listModel.addElement(item.getName());
	}
  }

  public void AnswerInput() {
	JFrame popupFrame = new JFrame("Enter answer");
	popupFrame.setSize(300, 150);
	popupFrame.setLayout(new FlowLayout());

	JTextField textField = new JTextField(20);

	JButton submitButton = new JButton("Submit");

	// Add action listener to handle button click
	submitButton.addActionListener(new ActionListener() {
	  @Override
	  public void actionPerformed(ActionEvent e) {
		String inputText = textField.getText();
		answer(inputText);
		popupFrame.dispose();
	  }
	});


    popupFrame.add(new JLabel("Please type in the answer"));
    popupFrame.add(textField);
    popupFrame.add(submitButton);
		popupFrame.setLocationRelativeTo(null);
    popupFrame.setVisible(true);
  }

	public void AboutPage() {
		JFrame popupFrame = new JFrame("About");
		popupFrame.setLayout(null);
		popupFrame.setSize(400, 400);
		popupFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel popupPanel = new JPanel();
		popupPanel.setLayout(null);
		popupPanel.setBounds(0,0,400, 400);
		popupPanel.setBackground(new Color(51, 97, 76));

		ImageIcon icon = new ImageIcon(getClass().getResource("/Assets/About.png"));
		Image image = icon.getImage();
		Image newImage = image.getScaledInstance(500, 300, Image.SCALE_SMOOTH);
		ImageIcon resizedIcon = new ImageIcon(newImage);

		JLabel label = new JLabel(resizedIcon);
		label.setBounds(0,10,400,300);

		JButton DoneButton = new JButton("Ok");
		DoneButton.setBounds(175, 330, 60, 30);
		DoneButton.setBackground(new Color(13, 60, 39));
		DoneButton.setForeground(Color.WHITE);
		DoneButton.setFont(new Font("Arial", Font.BOLD, 10));
		DoneButton.setOpaque(true);
		DoneButton.setContentAreaFilled(true);
		DoneButton.setBorderPainted(false);
		DoneButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				popupFrame.dispose();
			}
		});

		popupPanel.add(label);
		popupPanel.add(DoneButton);

		popupFrame.add(popupPanel);
		popupFrame.setLocationRelativeTo(null);
		popupFrame.setVisible(true);
	}

	public void updateRoomPic(String source) {
		ImageIcon icon = new ImageIcon("resources/resources/images/" + source);
		Image image = icon.getImage();
		Image newImage = image.getScaledInstance(450, 320, Image.SCALE_SMOOTH);
		ImageIcon resizedIcon = new ImageIcon(newImage);

		RoomPicLabel.setIcon(resizedIcon);
	}

	public void updateMonsterPic(String source) {
		ImageIcon icon = new ImageIcon("resources/resources/images/" + source);
		Image image = icon.getImage();
		Image newImage = image.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
		ImageIcon resizedIcon = new ImageIcon(newImage);

		MonsterPicLabel.setIcon(resizedIcon);
	}

  public void answer(String inputText) {
    this.controller.Control("A", inputText);
  }

  public void updateBattleResult(String content) {
    this.BattleContent.setText(content);
  }

  public void checkBattle() {
	boolean monsterActive = controller.getAvatar().getLoc().getObstacle() != null
			&& controller.getAvatar().getLoc().getObstacle().getActiveState();

	// Check if there is an active monster
	if (monsterActive) {
	  IObstacle obstacle = controller.getAvatar().getLoc().getObstacle();
		updateMonsterPic(controller.getAvatar().getLoc().getObstacle().getImage());
	  // Decrement avatar health based on monster damage and send necessary
	  // update messages to userReader's output
		if (obstacle instanceof Enemy) {
			controller.getAvatar().setHealth(controller.getAvatar().getHealth() + obstacle.getDamage());
		}
	  this.updateBattleResult("<html><div style='width:300px;'>" +
			  obstacle.getEffects() + "<br>" +  controller.getAvatar().toString() + "</div><html>");
	}

	boolean dead = controller.getAvatar().getHealth() == 0;

	// If avatar dies, send game over message and end exit program
	if (dead) {
	  this.updateBattleResult("<html><div style='width:300px;'> Game Over, " + "Your score is: " +
			  String.valueOf(controller.getAvatar().getScore()) + "</div><html>");
	  exit(0);
	}

  }

	public void clearMonster() {
		MonsterPicLabel.setIcon(null);
	}

	public void nameEnter() {
		JFrame popupFrame = new JFrame("Enter Name");
		popupFrame.setSize(300, 150);
		popupFrame.setLayout(new FlowLayout());

		JTextField textField = new JTextField(20);

		JButton submitButton = new JButton("Submit");

		// Add action listener to handle button click
		submitButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String inputText = textField.getText();
				controller.getAvatar().setName(inputText);
				popupFrame.dispose();
			}
		});


		popupFrame.add(new JLabel("Please enter your name:"));
		popupFrame.add(textField);
		popupFrame.add(submitButton);
		popupFrame.setLocationRelativeTo(null);
		popupFrame.setVisible(true);
	}

  public static void main(String [] args) {
	GameFrame v = new GameFrame("Game Engine App");
	v.display();
  }
}
