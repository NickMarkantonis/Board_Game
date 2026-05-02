package View;

/**
 * A Label that stays static throughout the duration of the game
 *
 * @author Nick Markantonis
 * @version 1.0
 */
public abstract class StaticLabel extends Label {
	/**
	 * Constructs the StaticLabel object
	 *
	 * @param posX the position X of the label
	 * @param posY the position Y of the label
	 */
	StaticLabel(int posX, int posY) {
		// Logic Here
		super(0, 0);
	}
}
