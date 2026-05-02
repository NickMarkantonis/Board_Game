package View;

import javax.swing.*;
import java.awt.*;

/**
 * An image that has the ability to move around
 *
 * @author Nick Markantonis
 * @version 1.0
 */
public class MovingImage extends Label {
	private Image image;

	/**
	 * Constructor
	 * @param startPosX the starting position X of the image
	 * @param startPosY the starting position Y of the image
	 * @param imagePath the path to the image
	 */ // TODO changes done
	public MovingImage(int startPosX, int startPosY, int width, int height, String imagePath) {
		super(startPosX, startPosY);
		// Set the position using setLocation() if needed
		setBounds(startPosX, startPosY, width, height); // Set size explicitly (adjust as necessary)
		image = new ImageIcon(imagePath).getImage();
		setVisible(true);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);  // Ensure the background is painted
		if (image != null) {
			// Draw the image at the component's position, using component's width and height
			g.drawImage(image, 0, 0, getWidth(), getHeight(), this); // Adjust coordinates as needed
		}
	}

	/**
	 * Changes the position of the image to the one given
	 * @param x the X position
	 * @param y the Y position
	 */
	public void setPosition(int x, int y) {
		super.changePos(x, y);
		setBounds(x, y, getWidth(), getHeight());
		revalidate();
		repaint();
	}

	/**
	 * Updates the image to the one given
	 * @param newImagePath the path to the new image
	 */
	public void changeImage(String newImagePath) {
		image = new ImageIcon(newImagePath).getImage();
		revalidate();
		repaint();
	}

}
