package View;

import Model.Player;
import javax.swing.*;
import java.awt.*;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Table extends JLayeredPane {
	private Image background;                // The background image
	private MovingImage[][] pawns;           // The pawns
	private boolean[][] pawnID;							 // If the pawn is a theseus or an archeologist
	private int[][] pawnPalaceID;						 // The palaceID of each pawn
	private int availableCards;
	private int checkPoints;
	private String Turn;

	/**
	 * Constructor
	 */ // TODO changes done
	public Table(String initTurn) {
		this.availableCards = 84;
		this.checkPoints = 0;
		this.Turn = initTurn;
		pawns = new MovingImage[2][4];
		pawnID = new boolean[2][4];
		pawnPalaceID = new int[2][4];

		// Adding the background image
		background = new ImageIcon("project_assets/images/background.jpg").getImage(); // this won't work

		// Adding static images
		addStaticImages();

		// Adding static text
		addStaticText();

		setLayout(null);
		setSize(1500, 600);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		// Draw the background image
		if (background != null) {
			g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
		}

		g.setColor(Color.BLACK);
		g.fillRect(47, 417, 206, 66);
		g.setColor(Color.WHITE);
		g.fillRect(50, 420, 200, 60);

		// Draw the text inside the cube
		g.setColor(Color.BLACK);
		g.setFont(new Font("Serif", Font.BOLD, 20));
		String text1 = "Available Cards: " + Integer.toString(availableCards);
		g.drawString(text1, 55, 435);
		String text2 = "Check Points: " + Integer.toString(checkPoints);
		g.drawString(text2, 55, 455);
		String text3 = "Turn: " + Turn;
		g.drawString(text3, 55, 475);  // Centering the text inside the cube
	}

	/**
	 * Draws the static text
	 */
	private void addStaticText() {
		final int[] score = new int[] {-20,-15,-10,5,10,15,30,35,50};
		StaticText pointsPerPath;

		for (int i = 0; i < 9; i++) {
			String text = Integer.toString(score[i]) + " points";
			if (i == 6) {
				StaticText tmp = new StaticText(40, 1100, "Check Point!");
				add(tmp, JLayeredPane.DEFAULT_LAYER);
			}

			pointsPerPath = new StaticText(20, 500 + (100 * i), text);
			pointsPerPath.setSize(200, 50);
			add(pointsPerPath, JLayeredPane.DEFAULT_LAYER);
		}
	}

	/**
	 * Draws all the static images
	 */
	private void addStaticImages() {
		StaticImage cardStack = new StaticImage(75, 250, 100, 150, "project_assets/images/cards/backCard.jpg");
		add(cardStack, JLayeredPane.DEFAULT_LAYER);

		StaticImage paths;
		// The Knossos Paths
		for (int i = 0; i < 8; i++) {
			paths = new StaticImage(500 + (100 * i), 80, 90, 80, "project_assets/images/paths/" + ((i % 2) == 0 ? "knossos.jpg" : "knossos2.jpg"));
			add(paths, JLayeredPane.DEFAULT_LAYER);
		}
		paths = new StaticImage(1300, 70, 140, 100, "project_assets/images/paths/knossosPalace.jpg");
		add(paths, JLayeredPane.DEFAULT_LAYER);

		// The Malia Paths
		for (int i = 0; i < 8; i++) {
			paths = new StaticImage(500 + (100 * i), 190, 90, 80, "project_assets/images/paths/" + ((i % 2) == 0 ? "malia.jpg" : "malia2.jpg"));
			add(paths, JLayeredPane.DEFAULT_LAYER);
		}
		paths = new StaticImage(1300, 180, 140, 100, "project_assets/images/paths/maliaPalace.jpg");
		add(paths, JLayeredPane.DEFAULT_LAYER);

		// The Phaistos Paths
		for (int i = 0; i < 8; i++) {
			paths = new StaticImage(500 + (100 * i), 300, 90, 80, "project_assets/images/paths/" + ((i % 2) == 0 ? "phaistos.jpg" : "phaistos2.jpg"));
			add(paths, JLayeredPane.DEFAULT_LAYER);
		}
		paths = new StaticImage(1300, 290, 140, 100, "project_assets/images/paths/phaistosPalace.jpg");
		add(paths, JLayeredPane.DEFAULT_LAYER);

		// The Zakros Paths
		for (int i = 0; i < 8; i++) {
			paths = new StaticImage(500 + (100 * i), 410, 90, 80, "project_assets/images/paths/" + ((i % 2) == 0 ? "zakros.jpg" : "zakros2.jpg"));
			add(paths, JLayeredPane.DEFAULT_LAYER);
		}
		paths = new StaticImage(1300, 400, 140, 100, "project_assets/images/paths/zakrosPalace.jpg");
		add(paths, JLayeredPane.DEFAULT_LAYER);
	}

	/**
	 * Returns the available cards, so the ones currently at the stack
 	 * @return the available cards, so the ones currently at the stack
	 */
	public int getAvailableCards() { // TODO news
		return availableCards;
	}
	/**
	 * Change the player playing
	 * @param player the new player
	 */
	public void changePlayer(Player player) {
		this.Turn = player.getPlayerName();
		repaint();
	}

	/**
	 * Decreases the number of cards by one <br>
	 * Makes sure the
	 */
	public void changeNumOfCards() {
		availableCards--;
		repaint();
	}

	/**
	 * makes the pawn given visible
	 * @param playerID the player whom the pawn belongs to
	 * @param palaceID the ID of the palace we want to place the pawn
	 */ // TODO new
	public void makePawnVisible(boolean playerID, int palaceID) {
		// finding the pawn
		int pawnPos = 0;
		while (pawnPos < 4 && pawnPalaceID[((playerID) ? 1 : 0)][pawnPos] != palaceID)
			pawnPos++;
		if (pawnPos == 4)
			throw new RuntimeException("Could not find pawn requested");

		pawns[(playerID) ? 1 : 0][pawnPos].changeImage("project_assets/images/pionia/" + (pawnID[(playerID) ? 1 : 0][pawnPos] ? "theseus" : "arch") + ".jpg");
		repaint();
	}

	/**
	 * Places the pawn on the Path
	 * @param pawnID if the pawn is a Theseus (true) or an Archeologist (false)
	 * @param playerID the player whom the pawn belongs to
	 * @param palaceID the ID of the palace we want to place the pawn
	 */
	public void placePawn(boolean pawnID, boolean playerID, int palaceID) {
		// finding the next unused pawn in the array
		int pawnPos = 0;
		while (pawnPos < 4 && pawns[((playerID) ? 1 : 0)][pawnPos] != null)
			pawnPos++;
		if (pawnPos == 4)
			throw new RuntimeException("Could not find pawn requested");

		this.pawnID[((playerID) ? 1 : 0)][pawnPos] = pawnID;
		this.pawnPalaceID[((playerID) ? 1 : 0)][pawnPos] = palaceID;

		ImageIcon icon = new ImageIcon("project_assets/images/pionia/question.jpg");
		pawns[(playerID) ? 1 : 0][pawnPos] = new MovingImage(508 + (((playerID) ? 1 : 0) * 38), 94 + (palaceID * 110),35,50, "project_assets/images/pionia/question.jpg");
		add(pawns[(playerID) ? 1 : 0][pawnPos], JLayeredPane.PALETTE_LAYER);

		revalidate();
		repaint();
	}


	/**
	 * Moves the pawn one position to the right <br>
	 * If it has reached the end it throws an according message
	 * @param playerID the played ID whose pawn it belongs to
	 * @param palaceID the palace ID where the pawn is placed
	 */ // TODO changes done
	public void movePawnOne(boolean playerID, int palaceID) {
		// finding the pawn
		int pawnPos = 0;
		while (pawnPos < 4 && pawnPalaceID[((playerID) ? 1 : 0)][pawnPos] != palaceID)
			pawnPos++;
		if (pawnPos == 4)
			throw new RuntimeException("Could not find pawn requested");

		pawns[((playerID) ? 1 : 0)][pawnPos].setPosition(pawns[((playerID) ? 1 : 0)][pawnPos].getPosX() + 100,pawns[((playerID) ? 1 : 0)][pawnPos].getPosY());
		if (pawns[((playerID) ? 1 : 0)][pawnPos].getX() > 900 && !(pawns[((playerID) ? 1 : 0)][pawnPos].getX() - 100 < 900)) {
			checkPoints++;
			repaint();
		}
	}

	// TODO changes done

	/**
	 * Moves the pawn two positions to the left <br>
	 * If it has reached the end it throws an according message
	 * @param playerID the played ID whose pawn it belongs to
	 * @param palaceID the palace ID where the pawn is placed
	 */
	public void movePawnBack(boolean playerID, int palaceID) {
		// finding the pawn
		int pawnPos = 0;
		while (pawnPos < 4 && pawnPalaceID[((playerID) ? 1 : 0)][pawnPos] != palaceID)
			pawnPos++;
		if (pawnPos == 4)
			throw new RuntimeException("Could not find pawn requested");

		pawns[((playerID) ? 1 : 0)][pawnPos].setPosition(pawns[((playerID) ? 1 : 0)][pawnPos].getPosX() - 100,pawns[((playerID) ? 1 : 0)][pawnPos].getPosY());
		if (pawns[((playerID) ? 1 : 0)][pawnPos].getX() > 900 && !(pawns[((playerID) ? 1 : 0)][pawnPos].getX() - 100 > 900)) {
			checkPoints++;
			repaint();
		}
	}
}
