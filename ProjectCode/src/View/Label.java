package View;

import javax.swing.*;

public abstract class Label extends JLabel {
	private int posX;	// the X position of the label
	private int posY; // the Y position of the label

	/**
	 * @param posX the X position of the label
	 * @param posY the Y position of the label
	 */
	public Label(int posX, int posY) {
		this.posX = posX;
		this.posY = posY;
	}

	/**
	 * Returns the position X
	 * @return the position X
	 */
	public int getPosX() {
		return posX;
	}

	/**
	 * Returns the position Y
	 * @return the position Y
	 */
	public int getPosY() {
		return posY;
	}

	/**
	 * Updates the position of the label
	 * only for the Moving Image class, all the other will throw an error
	 * @param newPosX
	 * @param newPosY
	 */
	public void changePos(int newPosX, int newPosY) {
		posX = newPosX;
		posY = newPosY;
	}
}
