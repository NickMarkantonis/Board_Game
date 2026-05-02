package View;

import javax.swing.*;
import java.awt.*;

public class StaticImage extends StaticLabel {
	Image image;

	StaticImage(int posX, int posY, int width, int height, String imagePath) {
		// Logic Here
		super(posX,posY);
		image = new ImageIcon(imagePath).getImage();
		setBounds(posX, posY, width, height);
	}

	public void changeImage(String newImagePath) {
		image = new ImageIcon(newImagePath).getImage();
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		if (image != null) {
			g.drawImage(image, 0, 0, getWidth(), getHeight(), this); // Draw the image
		}
	}
}
