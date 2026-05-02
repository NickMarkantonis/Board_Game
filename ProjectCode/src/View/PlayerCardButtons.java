package View;

import Controller.GameController;
import Model.Card;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * The Cards of each player represented as buttons
 *
 * @author Nick Markantonis
 * @version 1.0
 */
public class PlayerCardButtons extends JButton {
	private Card card;
	private int cardPos;			// TODO new
	private boolean playerID;	// TODO new

	/**
	 * Constructor
	 *
	 * @param card the card itself
	 */
	public PlayerCardButtons(Card card, int cardPos, boolean playerID, GameController.CardClickListener listener) {
		this.card = card;
		this.cardPos = cardPos;
		this.playerID = playerID;

		// Load the image using the card's image path
		ImageIcon icon = new ImageIcon(card.getImagePath());
		Image img = icon.getImage();

		// Resize the image to fit the button
		Image resizedImage = img.getScaledInstance(100, 150, Image.SCALE_SMOOTH);
		setIcon(new ImageIcon(resizedImage));

		// Set the button's size to fit the resized image
		setPreferredSize(new Dimension(100, 150));
		setContentAreaFilled(false);  // Make the button background transparent
		setBorder(BorderFactory.createEmptyBorder());  // Remove the default border

		// Add the action listener to handle button click
		addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// When the button is clicked, notify the listener
				if (listener != null) {
					listener.onCardClicked(getCard(),cardPos,playerID);  // Notify listener with the card
				}
			}
		});
	}

	/**
	 * Changing the card at the position given with the card given
	 *
	 * @param newCard the new card
	 */
	public void changeCard(Card newCard) {
		//System.out.println("Card pos: " + cardPos + "\nPlayerID: " + playerID);
		this.card = newCard;

		// Load the image using the card's image path
		ImageIcon icon = new ImageIcon(card.getImagePath());
		Image img = icon.getImage();

		// Resize the image to fit the button
		Image resizedImage = img.getScaledInstance(100, 150, Image.SCALE_SMOOTH);
		setIcon(new ImageIcon(resizedImage));

		// Set the button's size to fit the resized image
		setPreferredSize(new Dimension(100, 150));
		setContentAreaFilled(false);
		setBorder(BorderFactory.createEmptyBorder());

		repaint();
	}

	// TODO: new
	public Card getCard() {
		return card;
	}
}
