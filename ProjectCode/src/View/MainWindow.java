package View;

import Model.*;
import Controller.*;

import javax.swing.*;
import java.awt.*;

/**
 * The window, holds all the labels etc
 */
public class MainWindow extends JFrame {
	PlayerArea PArea1;	// Η περιοχή του παίχτη 1
	PlayerArea PArea2;	// Η περιοχή του παίχτη 2
	Table table;				// Τι κύριος πεδίο
	Menu menu;					// Το μενού

	/**
	 * Creates the Window main window, it takes as input
	 *
	 * @param cardStack the card stack in the middle of the game
	 * @param p1 Player 1
	 * @param p2 player 2
	 */
	public MainWindow(Stack cardStack, Player p1, Player p2, GameController.CardClickListener listener) {
		// Δημιουργούμε το Παράθυρο
		super("Αναζητώντας τα χαμένα Μινωικά Ανάκτορα");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		// Δημιουργούμε τα κομμάτια του παράθυρου
		PArea1 = new PlayerArea(p1,listener);
		PArea2 = new PlayerArea(p2,listener);
		table = new Table(p1.isPlayerTurn() ? p1.getPlayerName() : p2.getPlayerName());
		menu = new Menu();

		// Προσθέτουμε το Μενού
		setJMenuBar(menu);

		PArea1.setPreferredSize(new Dimension(1500, 200)); // Player 1 area height = 150
		PArea2.setPreferredSize(new Dimension(1500, 200)); // Player 2 area height = 150
		table.setPreferredSize(new Dimension(1500, 600));  // Table height = 600

		add(PArea1, BorderLayout.NORTH);
		add(PArea2, BorderLayout.SOUTH);
		add(table, BorderLayout.CENTER);

		setSize(1500,1000);
		setVisible(true);
	}

	/**
	 * Returns the player area 1 so that the changes needed can be done to it
	 * @return the player area 1
	 */
	public PlayerArea getPlayerArea1() {
		return PArea1;
	}

	/**
	 * Returns the player area 2 so that the changes needed can be done to it
	 * @return the player area 2
	 */
	public PlayerArea getPlayerArea2() {
		return PArea2;
	}

	/**
	 * Returns the table so that the changes needed can be done to it
	 * @return the table
	 */
	public Table getTable() {
		return table;
	}
}
