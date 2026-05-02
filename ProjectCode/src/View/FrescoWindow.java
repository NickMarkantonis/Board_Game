package View;

import javax.swing.*;
import java.awt.*;

/**
 * The Window that pops up when the player want's to view his fresco's
 *
 * @author Nick Markantonis
 * @version 1.0
 */
public class FrescoWindow extends JFrame {
	private boolean[] isFound;	// Αν ο παίκτης έχει βρέι τις τοιχογραφίες
	private boolean setVisible;	// Αν το θέλουμε να φανεί το παράθυρο
	private Image[] images;			// Οι φωτογραφίες

	/**
	 * Initializes all the frescoes as not found
	 */
	public FrescoWindow() {

	}

	/**
	 * Set a specific fresco as found <br>
	 * Precondition: <ul>
	 *   <li>0 &lt;= frescoID &lt;= 5</li>
	 *   <li>The fresco has not already been found</li>
	 * </ul>
	 * @param frescoID the ID of the fresco
	 */
	public void setAsFound(int frescoID) {
		// Logic Here
	}
}
