package Model;

import javax.swing.*;
import Controller.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

public class Board {
	private Player[] players;
	private boolean turn;
	private Stack stack;
	private Path[] paths;

	/**
	 * Constructor, Initializes everything
	 */
	public Board() {
		initPlayers();
		initPaths();
	}

	/**
	 * Returns booth players
	 * @return booth players
	 */
	public Player[] getPlayers() {
		return players;
	}

	/**
	 * Returns one of the players
	 * @param player the player we want to return
	 * @return one of the players
	 */
	public Player getPlayer(boolean player) {
		return this.players[player ? 1 : 0];
	}

	/**
	 * Returns which player has turn
	 * @return which player has turn
	 */
	public boolean getTurn() {
		return turn;
	}

	/**
	 * Switches the turn of the players
	 */
	public void switchTurn() {
		turn = !turn;
		if (!turn) {
			players[0].setPlayerTurn(true);
			players[1].setPlayerTurn(false);
		} else {
			players[0].setPlayerTurn(false);
			players[1].setPlayerTurn(true);
		}
	}

	/**
	 * Returns the stack
	 * @return the stack
	 */
	public Stack getStack() {
		return stack;
	}

	public Path[] getPaths() {
		return paths;
	}

	/**
	 * Returns the path of a specific palace
	 * @param palaceID the palace we want the path of
	 * @return the path of a specific palace
	 */
	public Path getPath(int palaceID) {
		if (palaceID > 4 || palaceID < 0)
			throw new IllegalArgumentException("PLease make sure the palace ID is between 0 and 3");
		return paths[palaceID];
	}

	/**
	 * Randomly initializes the cards and returns the shuffled array
	 * @return a shuffled array with cards
	 */
	private Card[] initCards() {
		Card[] cards = Controller.CardManager.shuffleCards();

		Card[] stackCards = new Card[84];
		System.arraycopy(cards, 0, stackCards, 0, 84);
		this.stack = new Stack(stackCards);

		Card[] PlayerCards = new Card[16];
		for (int i = 84; i < 100; i++)
			PlayerCards[i - 84] = cards[i];
		return PlayerCards;
	}

	/**
	 * Initializes the two players
	 */
	private void initPlayers() {
		Card[] cards = initCards();

		Card[] player1Cards = new Card[8];
		Card[] player2Cards = new Card[8];

		for (int i = 0; i < 8; i++) {
			player1Cards[i] = cards[i];
			player2Cards[i] = cards[i + 8];
		}

		String playerName1 = JOptionPane.showInputDialog(null,
						"Enter Player Name 1:",
						"Input Dialog",
						JOptionPane.PLAIN_MESSAGE);
		if (playerName1 == null) {
			// User canceled the input
			JOptionPane.showMessageDialog(null,
							"You canceled the input.",
							"Message",
							JOptionPane.WARNING_MESSAGE);
		}

		String playerName2 = JOptionPane.showInputDialog(null,
						"Enter Player Name 2:",
						"Input Dialog",
						JOptionPane.PLAIN_MESSAGE);
		if (playerName2 == null) {
			// User canceled the input
			JOptionPane.showMessageDialog(null,
							"You canceled the input.",
							"Message",
							JOptionPane.WARNING_MESSAGE);
		}

		this.players = new Player[2];
		this.players[0] = new Player(playerName1, player1Cards, false);
		this.players[1] = new Player(playerName2, player2Cards, true);

		// setting the turn to a random player
		Random random = new Random();
		turn = random.nextBoolean();
		players[turn ? 1:0].setPlayerTurn(true);
	}

	// TODO new
	/**
	 * Shuffles and initializes all the findings in an array
	 * @return the shuffled array
	 */
	private Finding[] shuffleFindings() {
		Finding[] findings = new Finding[16];
		int j = 0;
		for (int i = 0; i < 10; i++) {
			findings[j] = new SnakeGoddess(); j++;
		}
		for (int i = 0; i < 6; i++) {
			findings[j] = new Fresco(i); j++;
		}
		Collections.shuffle(Arrays.asList(findings));
		return findings;
	}

	// TODO new

	/**
	 * Initializes the paths
	 */
	private void initPaths() {
		paths = new Path[4];

		Finding[] findings = shuffleFindings();

		for (int i = 0; i < 4; i++) {
			Finding[] temp = new Finding[5];
			for (int j = 0; j < 4; j++)
				temp[j] = findings[j + 4*i];
			paths[i] = new Path(i, temp);
		}
	}
}
