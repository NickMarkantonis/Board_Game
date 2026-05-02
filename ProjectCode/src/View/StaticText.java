package View;

import java.awt.*;

/**
 * A text label that stays static throughout the duration of the game
 *
 * @author Nick Markantonis
 * @version 1.0
 */
public class StaticText extends StaticLabel {
	private String text;
	private final Font font = new Font("Arial",0, 18);
	private final Color textColor = Color.BLACK;

	/**
	 * Constructs the Static Text object and initializes the variables as needed
	 *
	 * @param posX the position X of the label
	 * @param posY the position Y of the label
	 * @param text the starting text of the label
	 */
	public StaticText(int posX, int posY, String text) {
		super(posX, posY);
		this.text = text;

		setBounds(posY, posX, 1000, 50);
	}

	/**
	 * Updates the text with the one given
	 *
	 * @param newText the new text
	 */
	public void changeText(String newText) {
		this.text = newText;
		revalidate();
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		if (this.text != null && !this.text.isEmpty()) {
			g.setFont(font);
			g.setColor(textColor);

			// Center the text
			FontMetrics fm = g.getFontMetrics();
			int y = (getHeight() + fm.getAscent()) / 2 - fm.getDescent();

			g.drawString(this.text, 0, y);
		}
	}
}
