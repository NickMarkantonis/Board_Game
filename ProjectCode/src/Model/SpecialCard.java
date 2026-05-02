package Model;

/**
 * Interface for the two Special Cards
 *
 * @author Nick Markantonis
 * @version 1.0
 * @see Card
 */
public abstract class SpecialCard extends Card {

	/* **************************************************************** */
	/*    ALL THE RETURN STATEMENTS FROM NOW ON ARE ONLY SO THAT THE    */
	/*            PROGRAM CAN COMPILE, THEY ARE NOT FINAL!!!            */
	/* **************************************************************** */

	/**
	 *	Constructs the Special Card object by calling the constructor of the super class
	 *
	 * @param palaceID the ID of the palace the card belongs too
	 * @param cardID the ID of the card type
	 * @see Card
	 */
	public SpecialCard(int palaceID, int cardID) {
		// Logic here
		super(palaceID,cardID);
	}
}
