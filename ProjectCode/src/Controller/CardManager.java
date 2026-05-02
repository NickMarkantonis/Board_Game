package Controller;

import Model.*;
import View.*;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;

/**
 * This class only consists of static function used to manage and the cards
 *
 * @author Nick Markantonis
 * @version 1.0
 */
public class CardManager {

	/**
	 * If a numbered card is played
	 * @param card the card
	 * @param AffectedPlayer the player affected by the play (the one who threw it)
	 * @param mainWindow the mainWindow, is used to make changes needed in the view
	 * @param path the path of the adequate card, is used to make read the findings etc
	 */ // TODO changes done
	public static void PlayNumberCard(NumberCard card, Player AffectedPlayer, MainWindow mainWindow, Path path) {
		// in case it is his first time playing in the specific path
		if (!AffectedPlayer.hasPawnAt(card.getPalaceID()))
			addPawn(card, AffectedPlayer, mainWindow);
		else
			moveOne(card,AffectedPlayer,mainWindow,path); // moving the player one position
		updatePlayerScore(AffectedPlayer,mainWindow);
	}

	/**
	 * If the special card "Minotaur" is played
	 * @param card the card
	 * @param AffectedPlayer the player affected by the play (the one who threw it)
	 * @param mainWindow the mainWindow, is used to make changes needed in the view
	 * @param path the path of the adequate card, is used to make read the findings etc
	 */
	public static void PlayMinotaurCard(Minotaur card, Player AffectedPlayer, MainWindow mainWindow, Path path) {
		// making sure the affected player actually has a pawn in the path given
		if (!AffectedPlayer.hasPawnAt(card.getPalaceID()))
			return;
		else {
			AffectedPlayer.getPawnAt(card.getPalaceID()).movePawnBack();
			mainWindow.getTable().movePawnBack(AffectedPlayer.getPlayerNum(),card.getPalaceID());
		}
		updatePlayerScore(AffectedPlayer,mainWindow);
	}

	/**
	 * If the special card "Ariande" is played
	 * @param card the card
	 * @param AffectedPlayer the player affected by the play (the one who threw it)
	 * @param mainWindow the mainWindow, is used to make changes needed in the view
	 * @param path the path of the adequate card, is used to make read the findings etc
	 */
	public static void PlayAriande(Ariande card, Player AffectedPlayer, MainWindow mainWindow, Path path) {
	// in case it is his first time playing in the specific path
		if (!AffectedPlayer.hasPawnAt(card.getPalaceID())) {
			addPawn(card,AffectedPlayer,mainWindow);
			moveOne(card,AffectedPlayer,mainWindow,path);
		}
		else {
			// moving the player two positions
			moveOne(card,AffectedPlayer,mainWindow,path);
			moveOne(card,AffectedPlayer,mainWindow,path);
		}
		updatePlayerScore(AffectedPlayer,mainWindow);
	}

	private static void updatePlayerScore(Player AffectedPlayer, MainWindow mainWindow) {
		if (!AffectedPlayer.getPlayerNum()) {
			mainWindow.getPlayerArea1().changeScore();
			mainWindow.getPlayerArea1().repaint();
			mainWindow.getPlayerArea1().revalidate();
		} else {
			mainWindow.getPlayerArea2().changeScore();
			mainWindow.getPlayerArea2().repaint();
			mainWindow.getPlayerArea2().revalidate();
		}
		mainWindow.revalidate();
		mainWindow.repaint();
	}

	/**
	 * Adds a pawn to the field
	 * @param card the card
	 * @param AffectedPlayer the player affected by the play (the one who threw it)
	 * @param mainWindow the mainWindow, is used to make changes needed in the view
	 */
	private static void addPawn(Card card, Player AffectedPlayer, MainWindow mainWindow) {
		// make him choose if he wants to deploy a theseus or an archeologist
		boolean choose = false;
		while (!choose) {
			String message = "What pawn would you like to deploy?";
			String[] options = {"Archeologist", "Theseus"};

			// Show the option dialog
			int choice = JOptionPane.showOptionDialog(
							null,                  // Parent component (null means it will be centered)
							message,               // Message to display
							"Choose an Option",    // Title of the pop-up window
							JOptionPane.YES_NO_OPTION, // Option type (Yes/No buttons)
							JOptionPane.QUESTION_MESSAGE, // Message type
							null,                  // Icon (null uses the default icon)
							options,               // The options to display
							options[0]             // Default option (index 0 is "Yes")
			);

			// Handle the choice made by the user
			if (choice == JOptionPane.YES_OPTION) { // archeologist
				if (AffectedPlayer.getNumOfArcheologists() <= 0) {
					JOptionPane.showMessageDialog(
									null,
									"No more Archeologist's left please choose someone else",
									"Invalid choice",
									JOptionPane.ERROR_MESSAGE
					);
				}
				else {
					choose = true;
					AffectedPlayer.removeArcheologist();
					AffectedPlayer.placePawnAt(false,card.getPalaceID());
					if (AffectedPlayer.getPlayerNum()){
						mainWindow.getPlayerArea2().changePlayerData();
						mainWindow.repaint();
					} else {
						mainWindow.getPlayerArea1().changePlayerData();
						mainWindow.repaint();
					}
					mainWindow.getTable().placePawn(false,AffectedPlayer.getPlayerNum(),card.getPalaceID());
				}
			} else if (choice == JOptionPane.NO_OPTION) { // theseus
				if (AffectedPlayer.getNumOfTheseus() <= 0) {
					JOptionPane.showMessageDialog(
									null,
									"No more Theseus's left please choose someone else",
									"Invalid choice",
									JOptionPane.ERROR_MESSAGE
					);
				}
				else {
					choose = true;
					AffectedPlayer.removeTheseus();
					AffectedPlayer.placePawnAt(true,card.getPalaceID());
					if (AffectedPlayer.getPlayerNum()){
						mainWindow.getPlayerArea1().changePlayerData();
						mainWindow.repaint();
					} else {
						mainWindow.getPlayerArea2().changePlayerData();
						mainWindow.repaint();
					}
					mainWindow.getTable().placePawn(true,AffectedPlayer.getPlayerNum(),card.getPalaceID());
				}
			}
		}
	}

	/**
	 * Moves the pawn one position
	 * @param card the card
	 * @param AffectedPlayer the player affected by the play (the one who threw it)
	 * @param mainWindow the mainWindow, is used to make changes needed in the view
	 * @param path the path of the adequate card, is used to make read the findings etc
	 */
	private static void moveOne(Card card ,Player AffectedPlayer, MainWindow mainWindow, Path path) {
		mainWindow.getTable().movePawnOne(AffectedPlayer.getPlayerNum(),card.getPalaceID());
		// in case we are at a finding position
		boolean isFindPos = AffectedPlayer.getPawnAt(card.getPalaceID()).movePawnOne();
		if(isFindPos) {
			/*
			 If the pawn of the player is not already uncovered we ask the player if he wants to do so
			 that he can adequately destroy or uncover the finding
			 */
			if (!AffectedPlayer.getPawnAt(card.getPalaceID()).getIsUncovered()) {
				String message = "Do you want to uncover the pawn at the position?";
				String[] options = {"Yes, Uncover", "No, keep hidden"};

				// Show the option dialog
				int choice = JOptionPane.showOptionDialog(
								null,                  // Parent component (null means it will be centered)
								message,               // Message to display
								"Choose an Option",    // Title of the pop-up window
								JOptionPane.YES_NO_OPTION, // Option type (Yes/No buttons)
								JOptionPane.QUESTION_MESSAGE, // Message type
								null,                  // Icon (null uses the default icon)
								options,               // The options to display
								options[0]             // Default option (index 0 is "Yes")
				);

				if (choice == JOptionPane.YES_OPTION) {// uncover
					// making the pawn visible in the table
					mainWindow.getTable().makePawnVisible(AffectedPlayer.getPlayerNum(), card.getPalaceID());
					AffectedPlayer.getPawnAt(card.getPalaceID()).uncoverPawn();
				}
			}




			// checking now to see if the pawn is uncovered so we can act accordingly
			if (AffectedPlayer.getPawnAt(card.getPalaceID()).getIsUncovered()) {
				Finding finding = path.getFindingAt(AffectedPlayer.getPawnAt(card.getPalaceID()).getPos());

				if (AffectedPlayer.getPawnAt(card.getPalaceID()) instanceof Theseus) { // destroying the finding
					path.getFindingAt(AffectedPlayer.getPawnAt(card.getPalaceID()).getPos()).destroy();
					Image image = new ImageIcon(finding.getPathToImage()).getImage();
					JLabel imageLabel = new JLabel(new ImageIcon(image));

					String message = "<html><p>" + finding.getFindingInfo() + "</p></html>";
					JLabel textLabel = new JLabel(message);

					JPanel panel = new JPanel();
					panel.setLayout(new BorderLayout(10, 10));
					panel.add(imageLabel, BorderLayout.WEST);
					panel.add(textLabel, BorderLayout.CENTER);

					JOptionPane.showMessageDialog(
									null,
									panel,
									"Καταστρέψατε το εξής εύρημα:",
									JOptionPane.INFORMATION_MESSAGE
					);
				} else {	// uncovering the finding
					boolean canBeUncovered = isFoundDestroyed(finding,AffectedPlayer);

					if (canBeUncovered) { // the finding has not been destroyed nor found yet and the pawn is a archeologist so the player may claim the finding
						// updating the data showing the player finding
						AffectedPlayer.addFinding(finding);
						if (finding instanceof Fresco) {
							if (AffectedPlayer.getPlayerNum()){
								mainWindow.getPlayerArea2().addFresco(finding.getVariation());
								mainWindow.repaint();
							} else {
								mainWindow.getPlayerArea1().addFresco(finding.getVariation());
								mainWindow.repaint();
							}
						} else if (finding instanceof RareFinding) {
							if (AffectedPlayer.getPlayerNum()) {
								mainWindow.getPlayerArea2().addRareFinding(finding);
								mainWindow.repaint();
							} else {
								mainWindow.getPlayerArea1().addRareFinding(finding);
								mainWindow.repaint();
							}
						} else if (finding instanceof SnakeGoddess) {
							if (AffectedPlayer.getPlayerNum()){
								mainWindow.getPlayerArea2().changeNumOfGoddess();
								mainWindow.repaint();
							} else {
								mainWindow.getPlayerArea1().changeNumOfGoddess();
								mainWindow.repaint();
							}
						}

						// the window with the finding information
						Image image = new ImageIcon(finding.getPathToImage()).getImage();
						JLabel imageLabel = new JLabel(new ImageIcon(image));
						String message = "<html><p>" + finding.getFindingInfo() + "</p></html>";
						JLabel textLabel = new JLabel(message);
						JPanel panel = new JPanel();
						panel.setLayout(new BorderLayout(10, 10));
						panel.add(imageLabel, BorderLayout.WEST);
						panel.add(textLabel, BorderLayout.CENTER);
						JOptionPane.showMessageDialog(
										null,
										panel,
										finding.getFindingTittle(),
										JOptionPane.INFORMATION_MESSAGE
						);

						// declaring the finding as found
						path.getFindingAt(AffectedPlayer.getPawnAt(card.getPalaceID()).getPos()).declareFound();
						if (finding instanceof Fresco) {
							if (AffectedPlayer.getPlayerNum())
								((Fresco) path.getFindingAt(AffectedPlayer.getPawnAt(card.getPalaceID()).getPos())).declareFoundPlayerA();
							else
								((Fresco) path.getFindingAt(AffectedPlayer.getPawnAt(card.getPalaceID()).getPos())).declareFoundPlayerB();
						}
					}
				}
			}
		}
	}

	/**
	 * Checks if a finding is destroyed or already found and prints the adequate message
	 * @param finding the findings itself
	 * @param AffectedPlayer the player for whom we want to check
	 * @return if the player can actually uncover the finding
	 */
	private static boolean isFoundDestroyed(Finding finding, Player AffectedPlayer) {
		// making sure the finding has not been found yet
		// also making sure that if it's a fresco the current player has not found it yet
		if (finding.hasBeenFound() && !(finding instanceof Fresco) || ((finding instanceof Fresco) && (AffectedPlayer.getPlayerNum() ? ((Fresco)finding).FoundByPlayerA() : ((Fresco)finding).FoundByPlayerB()))) {
			JOptionPane.showMessageDialog(
							null,
							"Finding has already been found",
							"Has been found",
							JOptionPane.PLAIN_MESSAGE
			);
			return false;
		}
		else if (finding.hasBennDestroyed()) {
			JOptionPane.showMessageDialog(
							null,
							"Finding has been destroyed",
							"Has been destroyed",
							JOptionPane.PLAIN_MESSAGE
			);
			return false;
		}
		else
			return true;
	}

	/**
	 * Shuffles all the cards, so that they can be assigned as starting cards
	 * to the player but also be used to initialize the Stack
	 * @return the cards shuffled
	 */
	public static Card[] shuffleCards() {
		Card[] cards = new Card[100];
		int j = 0;
		for (int palaceID = 0; palaceID < 4; palaceID++) {
			// creating the numbered cards
			for (int cardID = 1; cardID <= 10; cardID++) {
				cards[j] = new NumberCard(palaceID,cardID);	j++;
				cards[j] = new NumberCard(palaceID,cardID);	j++;
			}

			// creating the Special Cards
			cards[j] = new Ariande(palaceID); 	j++;
			cards[j] = new Ariande(palaceID); 	j++;
			cards[j] = new Ariande(palaceID); 	j++;
			cards[j] = new Minotaur(palaceID);	j++;
			cards[j] = new Minotaur(palaceID); 	j++;
		}

		Collections.shuffle(Arrays.asList(cards));
		return cards;
	}
}
