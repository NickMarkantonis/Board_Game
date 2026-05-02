package Model;

/**
 * Interface for all possible Cards
 *
 * @author Nick Markantonis
 * @version 1.0
 */
public abstract class Card {
	private String imagePath;	// Η θέση μνήμης της εικόνας της κάρτας
	protected int palaceID;	// Το ανάκτορο στο οποίο ανήκει η κάρτα
								// 0 -> Κνωσός
								// 1 -> Μάλια
								// 2 -> Φαιστός
								// 3 -> Ζάκρος
	protected int cardID;	// ο κωδικός της κάρτας
								// -1-> Μινώταυρος
								// 0 -> Μίτου Αριάδνης
								// 1-10 -> αριθμητικές κάρτες

	/* **************************************************************** */
	/*    ALL THE RETURN STATEMENTS FROM NOW ON ARE ONLY SO THAT THE    */
	/*            PROGRAM CAN COMPILE, THEY ARE NOT FINAL!!!            */
	/* **************************************************************** */

	/**
	 * Constructs the Card object and initializes all variables as needed.
	 *
	 * <p>The CardID is as follows:</p>
	 * <ul>
	 *   <li>1-10: numerical Card value</li>
	 *   <li>0: Ariadne</li>
	 *   <li>-1: Minotaur</li>
	 * </ul>
	 *
	 * <p>The PalaceID is as follows:</p>
	 * <ul>
	 *   <li>0: Knossos</li>
	 *   <li>1: Malta</li>
	 *   <li>2: Faistos</li>
	 *   <li>3: Zakros</li>
	 * </ul>
	 *
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>0 &lt;= palaceID &lt;= 3</li>
	 *   <li>-1 &lt;= cardID &lt;= 10</li>
	 * </ul>
	 *
	 * @param palaceID the ID of the palace the card belongs to
	 * @param cardID the ID of the card type
	 */
	public Card(int palaceID, int cardID) {
		this.cardID = cardID;
		this.palaceID = palaceID;
		this.imagePath = this.FindImagePath();
	}

	// Getters ==========================================================================================================================================================

	/**
	 * Returns the ID of the palace the card belongs too
	 * @return the ID of the palace the card belongs too
	 */
	public int getPalaceID() {
		return palaceID;
	}

	/**
	 * Returns the ID of the card
	 * @return the ID of the card
	 */
	public int getCardID() {
		return cardID;
	}

	/**
	 * Returns the Image Path of the Card
	 * @return the Image Path of the Card
	 */
	public String getImagePath() {
		return imagePath;
	}

	// Methods ==========================================================================================================================================================

	/**
	 * Finds the location of the image needed inside the disk and returns it
	 * @return the Path of the image we need
	 */
	private String FindImagePath() {
		return ("project_assets/images/cards/" + Integer.toString(palaceID) + Integer.toString(cardID) + ".jpg");
	}
}
