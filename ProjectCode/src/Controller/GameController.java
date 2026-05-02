package Controller;

import View.*;
import Model.*;

import javax.swing.*;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;


class MusicPlayer {
	private static Clip clip; // To store the Clip instance

	// Method to play background music
	public static void playBackgroundMusic(Player p) {
		try {
			// Stop any currently playing music
			if (clip != null && clip.isRunning()) {
				clip.stop();
			}

			String filePath = "project_assets/music/" + (p.isPlayerTurn() ? "Player1.wav" : "Player2.wav");
			// Load the new audio file
			File audioFile = new File(filePath);
			AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
			clip = AudioSystem.getClip();
			clip.open(audioStream);
			clip.start();
		} catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
			e.printStackTrace();
		}
	}

	// Method to stop the music
	public static void stopMusic() {
		if (clip != null && clip.isRunning()) {
			clip.stop();
		}
	}
}


/**
 * The main controller, holds all the data, and updates the game accordingly <br>
 * All the methods are set as private as this is the only function that is going to be using them
 *
 * @author Nick Markantonis
 * @version 1.0
 */
public class GameController {
	private Board data;		// τα δεδομένα του παιχνιδιού
	private int numOfPawnsFinished;	// Πόσα πιόνια έχουν τελειώσει
	private MainWindow mainWindow;		// Το κύριος παράθυρο
	CardClickListener listener;	// TODO new

	/**
	 * The main class of the entire program, all the data is stored here and the main
	 * game loop is too happening in here
	 */
	public static void main(String[] args) throws IOException {
		GameController gameController = new GameController();
	}
	/**
	 * Listener interface to handle card click events
	 */
	public interface CardClickListener {
		void onCardClicked(Card clickedCard,int cardPos, boolean PlayerID);  // Method called when a card is clicked
	}

	public GameController() throws IOException {
		listener = new CardClickListener() {
			@Override
			public void onCardClicked(Card clickedCard, int cardPos, boolean PlayerID) {
				// making sure the correct player is at turn
				if (PlayerID != data.getTurn()) {
					JOptionPane.showMessageDialog(
									null,
									"Wrong Player at turn",
									"Invalid Player",
									JOptionPane.ERROR_MESSAGE
					);
				}
				// checking if the card is valid to play
				else if (clickedCard instanceof NumberCard &&
						data.getPath(clickedCard.getPalaceID()).getLastPlayedCard() != null &&
						data.getPath(clickedCard.getPalaceID()).getLastPlayedCard().getCardID() > clickedCard.getCardID()) {
					String message = "Invalid Card, please choose one with value greater or equal to: " + data.getPath(clickedCard.getPalaceID()).getLastPlayedCard().getCardID();
					JOptionPane.showMessageDialog(
									null,
									message,
									"Invalid Card",                        // Title of the dialog
									JOptionPane.ERROR_MESSAGE       // Type of message (error icon)
					);
				}
				else {
					// playing the card
					letPlayerPlay(clickedCard, cardPos, PlayerID);

					MusicPlayer.stopMusic();
					MusicPlayer.playBackgroundMusic(data.getPlayer(false));
					// checking if the game has finished
					if (isGameOver()) {
						calcWinner(data.getPlayer(false),data.getPlayer(true));
						System.exit(1);
					}

					// updating the last played card at the path
					if (clickedCard instanceof NumberCard)
						data.getPath(clickedCard.getPalaceID()).changeLastPlayedCard(clickedCard);
				}
			}
		};
		this.data = new Board();
		this.mainWindow = new MainWindow(data.getStack(), data.getPlayer(false), data.getPlayer(true),listener);
		this.numOfPawnsFinished = 0;
		MusicPlayer.playBackgroundMusic(data.getPlayer(false));
	}

	/**
	 * Lets the player given play
	 *  - Draw Cards
	 *  - Make Moves (use cards)
	 *  - Deploy Pawns
	 *  - Feedback on illegal moves
	 *  - Update game stats
	 *
	 *  This function is called from within the card Listener in the View
	 *
	 * @param cardPressed the card that was pressed
	 * @param cardPos the position of the card in the card deck of the player
	 * @param playerID  the ID of the player that pressed the card
	 */ // TODO changes done
	private void letPlayerPlay(Card cardPressed, int cardPos, boolean playerID) {
		// playing the card
		if (cardPressed instanceof NumberCard)
			CardManager.PlayNumberCard((NumberCard) cardPressed,data.getPlayer(playerID),mainWindow,data.getPath(cardPressed.getPalaceID()));
		else if (cardPressed instanceof Ariande)
			CardManager.PlayAriande((Ariande) cardPressed,data.getPlayer(playerID),mainWindow,data.getPath(cardPressed.getPalaceID()));
		else if (cardPressed instanceof Minotaur)
			CardManager.PlayMinotaurCard((Minotaur) cardPressed,data.getPlayer(!playerID),mainWindow,data.getPath(cardPressed.getPalaceID()));
		else
			System.out.println("HUH!??!!?!??!");

		// replacing the card from the player stack and updating his last played card
		if (data.getTurn()) {
			mainWindow.getPlayerArea2().changeCard(cardPos,data.getStack().drawCard());
			mainWindow.getPlayerArea2().changeLastCard(cardPressed);
		}
		else {
			mainWindow.getPlayerArea1().changeCard(cardPos,data.getStack().drawCard());
			mainWindow.getPlayerArea1().changeLastCard(cardPressed);
		}
		mainWindow.getTable().changeNumOfCards();

		switchTurn();
	}

	/**
	 * Checks and returns if the game has finished, it has done so under these conditions:
	 *  - The stack emptied
	 *  - if the total amount of pawns that have reached the end is 4
	 * @return if the game has finished
	 */
	private boolean isGameOver() {
		return (numOfPawnsFinished >= 4 || mainWindow.getTable().getAvailableCards() == 0);
	}

	/**
	 * Switches the turns of the players
	 */
	private void switchTurn() {
		data.switchTurn();
		mainWindow.getTable().changePlayer(data.getPlayer(data.getTurn()));
	}

	/**
	 * Finishes the game, calculates the winner etc
	 */
	private void calcWinner(Player p1, Player p2) {
		// Num of rare findings
		if (p1.getNumOfRareFindings() > p2.getNumOfRareFindings()) {
			JOptionPane.showMessageDialog(
							null,
							"The winner is " + p1.getPlayerName()
			);
		} else if (p1.getNumOfRareFindings() < p2.getNumOfRareFindings()) {
			JOptionPane.showMessageDialog(
							null,
							"The winner is " + p2.getPlayerName()
			);
		}

		// Num of Frescoes
		else if (p1.getNumOfFrescoes() > p2.getNumOfFrescoes()) {
			JOptionPane.showMessageDialog(
							null,
							"The winner is " + p1.getPlayerName()
			);
		} else if (p1.getNumOfFrescoes() < p2.getNumOfFrescoes()) {
			JOptionPane.showMessageDialog(
							null,
							"The winner is " + p2.getPlayerName()
			);
		}

		// Num of Statues
		else if (p1.getNumOfStatues() > p2.getNumOfStatues()) {
			JOptionPane.showMessageDialog(
							null,
							"The winner is " + p1.getPlayerName()
			);
		} else if (p1.getNumOfStatues() < p2.getNumOfStatues()) {
			JOptionPane.showMessageDialog(
							null,
							"The winner is " + p2.getPlayerName()
			);
		}

		// Tie
		else {
			JOptionPane.showMessageDialog(
							null,
							"The game is a Tie!"
			);
		}
	}
}
