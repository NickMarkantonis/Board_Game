package View;

import Controller.GameController;
import Model.*;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.awt.image.BufferedImage;

/**
 * The area where the data for each player is displayed
 *
 * @author Nick Markantonis
 * @version 1.0
 */
public class PlayerArea extends JLayeredPane {
	private Player player;										// Ο παίκτης για τον οποίο είναι το πεδίο
	private PlayerCardButtons[] cardButtons;	// Τα κουμπιά με τις διαθέσιμες κάρτες του παίχτη
	private StaticImage[] LastCards;					// Οι εικόνες απο τις τελευταίες κάρτες του παίχτη
	private StaticText[] LastCardsPalace;			// Το παλάτι στο οποίο ανήκουν οι τελευταίες κάρτες TODO new
	private ImageIcon[] RareFinding;					// Ποιά απο τα σπάνια ευρήματα έχει βρει μέχρι τώρα ο πάιχτης
	private boolean[] frescoesFound;					// Ποιές τοιχογραφίες έχει βρεί TODO new
	private boolean[] findigsFound;						// Ποιά σπάνια ευρήματα έχει βρεί TODO new
	private JButton ShowFresco;								// Το κουμπί για να δείξει τις τοιχογραφίες του παίχτη
	private StaticText numOfGoddess;					// Το πεδίο που λέει πόσα αγάλματα έχει ο παίχτης
	private StaticText Score;									// Το πεδίο που λέει το σκορ του παίχτη
	private StaticText PlayerData;						// Το πεδίο που λέει γενικά δεδομένα για τον παίχτη

	/**
	 * Constructs the Player Area object and initializes all variables as needed.
	 *
	 * @param player The player for which the area is for
	 */
	public PlayerArea(Player player, GameController.CardClickListener listener) {
		frescoesFound = new boolean[] {false,false,false,false,false,false};
		findigsFound = new boolean[] {false,false,false,false};
		this.player = player;

		// Set background color
		setBackground(Color.WHITE);
		setOpaque(true);
		setBorder(new LineBorder(player.getPlayerNum() ? Color.GREEN : Color.RED, 4));

		// initialize the buttons and the static text
		this.initializePlayerButtonCards(listener);
		this.initStaticText();

		// initialize the button to show the frescoes
		ShowFresco = new JButton("Show My Frescoes");
		ShowFresco.setBounds(1310,75,150,40);
		ShowFresco.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				openImageGroup();
			}
		});

		// initialize the last buttons field
		LastCards = new StaticImage[4];
		LastCardsPalace = new StaticText[4];
		for (int i = 0; i < 4; i++) {
			LastCards[i] = new StaticImage(910 + (i*100),15,80,120,"");
			LastCards[i].setBorder(new LineBorder((i==0) ? Color.RED : ((i == 1) ? Color.yellow : ((i == 2) ? Color.green : Color.blue)),2));
			add(LastCards[i]);
			LastCardsPalace[i] = new StaticText(50,912 + (i*100), (i==0) ? "Κνωσσός" : ((i == 1) ? "Μάλια" : ((i == 2) ? "Φαιστός" : "Ζάκρος")));
			add(LastCardsPalace[i]);
		}

		addImageLabels();

		add(ShowFresco);

		setLayout(null);
		setSize(1500,200);
	}

	// Override paintComponent to set the background color to white
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);  // Calls the super method to handle the painting of children

		// Instead of filling the entire component, only fill the area excluding the buttons
		g.setColor(Color.WHITE); // Set color to white
		g.fillRect(0, 0, getWidth(), getHeight()); // Only fill the whole area
		// Optionally, you can also draw custom shapes or decorations here
	}

	/**
	 * To properly make the aspect ratio/dimensions of the images before pronting them to the screen
	 * @param icon the original image icon
	 * @param width the width we want
	 * @param height the height we want
	 * @return the changes image icon
	 */ // TODO new
	private ImageIcon resizeImageIcon(ImageIcon icon, int width, int height) {
		// Get the original image from the icon
		Image img = icon.getImage();

		// Resize the image to fit the specified width and height
		Image resizedImage = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);

		// Return a new ImageIcon with the resized image
		return new ImageIcon(resizedImage);
	}

	/**
	 * Adds the images of the rare finding to the screen
	 */ // TODO new
	private void addImageLabels() {
		RareFinding = new ImageIcon[4];
		boolean[] FindingsFound = getRareFindings();
		for (int i = 0; i < 4; i++) {
			// Load the image
			RareFinding[i] = new ImageIcon("project_assets/images/findings/r" + i + ".jpg");

			// Convert to grayscale if the condition is met
			if (!FindingsFound[i])
				RareFinding[i] = convertToGrayscale(RareFinding[i]);

			// Resize the image to the fixed width and height, disregarding aspect ratio
			int targetWidth = 50;
			int targetHeight = 50; // Set the height as well
			RareFinding[i] = resizeImageIcon(RareFinding[i], targetWidth, targetHeight);

			// Create the label and set its position
			JLabel label = new JLabel(RareFinding[i]);
			label.setBounds(920 + (i * 100), 140, targetWidth, targetHeight);

			// Add the label to the container
			add(label, JLayeredPane.PALETTE_LAYER);
		}
	}

	/**
	 * The window that open's revealing the frescoes the
	 * Player has found up to this moment
	 */
	private void openImageGroup() {
		// Create a JDialog for the pop-up window
		JDialog imageDialog = new JDialog();
		imageDialog.setTitle("Image Grid");
		imageDialog.setSize(600, 600);
		imageDialog.setLocationRelativeTo(null);  // Center the dialog on screen

		// Create a JPanel with a GridLayout to hold the images
		JPanel imagePanel = new JPanel();
		imagePanel.setLayout(new GridLayout(3, 2, 0, 0));

		boolean[] FrescoesFound = this.getFrescoesFound();

		for (int i = 0; i < 6; i++) {
			ImageIcon icon = new ImageIcon("project_assets/images/findings/f" + i + ".jpg");
			if (!FrescoesFound[i])
				icon = convertToGrayscale(icon);
			JButton imageButton = new JButton(icon);
			imagePanel.add(imageButton);
		}

		imageDialog.add(new JScrollPane(imagePanel));
		imageDialog.setVisible(true);
	}

	/**
	 * Creating/initialing the card Buttons of the player
	 */
	private void initializePlayerButtonCards(GameController.CardClickListener listener) {
		// Initialize the card buttons array
		cardButtons = new PlayerCardButtons[8];

		// Initialize the PlayerCardButtons for each card and position them
		for (int i = 0; i < 8; i++) {
			cardButtons[i] = new PlayerCardButtons(player.getCardAt(i),i,player.getPlayerNum(),listener);
			int xPos = 15 + (i * 110);
			int yPos = 15;

			// Set bounds and add button
			cardButtons[i].setBounds(xPos, yPos, 100, 150);

			add(cardButtons[i]);
		}
	}

	/**
	 * Initializes the static text of the player area
	 */ // TODO new
	private void initStaticText() {
		String text;
		text = "Name: " + player.getPlayerName() + " - Archeologists: " + player.getNumOfArcheologists() + " | Theseus: " + player.getNumOfTheseus();
		PlayerData = new StaticText(160,15,text);
		add(PlayerData);

		text = "My score: " + this.player.getTotalScore() + " Points";
		Score = new StaticText(5,1310,text);
		add(Score);

		text = "My Statues: " + this.player.getNumOfStatues();
		numOfGoddess = new StaticText(150,1310,text);
		add(numOfGoddess);
	}

	// TODO new

	/**
	 * Turns a image to the adequate grayscale version of it
	 * @param icon the image to be turned to grayscale
	 * @return the original image int grayscale
	 */
	private static ImageIcon convertToGrayscale(ImageIcon icon) {
		// Get the Image from ImageIcon
		Image img = icon.getImage();

		// Convert Image to BufferedImage
		BufferedImage bufferedImage = new BufferedImage(img.getWidth(null), img.getHeight(null), BufferedImage.TYPE_INT_ARGB);
		Graphics g = bufferedImage.createGraphics();
		g.drawImage(img, 0, 0, null);
		g.dispose();

		// Apply grayscale filter to the image
		for (int y = 0; y < bufferedImage.getHeight(); y++) {
			for (int x = 0; x < bufferedImage.getWidth(); x++) {
				// Get RGB value of each pixel
				int pixel = bufferedImage.getRGB(x, y);

				// Extract red, green, and blue components
				int red = (pixel >> 16) & 0xff;
				int green = (pixel >> 8) & 0xff;
				int blue = pixel & 0xff;

				// Convert to grayscale by averaging the RGB values
				int gray = (int) (0.3 * red + 0.59 * green + 0.11 * blue);

				// Set the new grayscale value back to the pixel
				pixel = (pixel & 0xff000000) | (gray << 16) | (gray << 8) | gray;

				// Set the new pixel value in the image
				bufferedImage.setRGB(x, y, pixel);
			}
		}

		// Return the new ImageIcon
		return new ImageIcon(bufferedImage);
	}

	/**
	 * Changes the image of the last played card, there is no need to add
	 * the position of it as it is defined by the palace the card is for
	 *
	 * @param newCard the new card
	 */
	public void changeLastCard(Card newCard) {
		LastCards[newCard.getPalaceID()].changeImage(newCard.getImagePath());
		repaint();
	}

	/**
	 * change the Cards the player has available
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>0 &lt;= pos &lt;= 7</li>
	 * </ul>
	 *
	 * @param pos the position of the card to change
	 * @param newCard which card to replace it with
	 */
	public void changeCard(int pos, Card newCard) {
		if (pos > 7 || pos < 0) {
			System.out.println("pos is out of range");
			System.exit(1);
		}
		cardButtons[pos].changeCard(newCard);
		repaint();
	}

	/**
	 * Sets a new rare finding as found
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>he does not already have the rare finding</li>
	 * </ul>
	 *
	 * @param finding the rare finding
	 */
	public void addRareFinding(Finding finding) {
		this.findigsFound[finding.getVariation()]	= true;
		RareFinding[finding.getVariation()].setImage(new ImageIcon(finding.getPathToImage()).getImage());
		RareFinding[finding.getVariation()] = resizeImageIcon(RareFinding[finding.getVariation()],50,50);
		JLabel label = new JLabel(RareFinding[finding.getVariation()]);
		label.setBounds(920 + (finding.getVariation() * 100), 140, 50, 50);
		add(label, JLayeredPane.PALETTE_LAYER);
		repaint();
	}

	private boolean[] getRareFindings() {
		return this.findigsFound;
	}

	/**
	 * Declaring that we found one of the frescoes
	 * @param variation the variation of the fresco
	 */ // TODO new
	public void addFresco(int variation) {
		this.frescoesFound[variation]	= true;
		repaint();
	}

	/**
	 * returns the array that holds the frescoes that have been found yet
	 * @return the array that holds the frescoes that have been found yet
	 */
	private boolean[] getFrescoesFound() {
		return this.frescoesFound;
	}

	/**
	 * Updates the number of goddess the player has
	 */ // TODO changes done
	public void changeNumOfGoddess() {
		String text = "My statues: " + this.player.getNumOfStatues();
		this.numOfGoddess.changeText(text);
		repaint();
	}

	/**
	 * Updates the score of the player
	 */ // TODO changes done
	public void changeScore() {
		this.player.calcScore();
		String text = "My score: " + this.player.getTotalScore() + " Points";
		this.Score.changeText(text);
		revalidate();
		repaint();
	}

	/**
	 * Updates how many Pawns the player still has left
	 */ // TODO changes done
	public void changePlayerData() {
		String text = "Name: " + player.getPlayerName() + " - Archeologists: " + player.getNumOfArcheologists() + " | Theseus: " + player.getNumOfTheseus();
		PlayerData.changeText(text);
		revalidate();
		repaint();
	}
}
