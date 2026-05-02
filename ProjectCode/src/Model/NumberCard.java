package Model;

/**
 * Interface for all the Numbered Cards
 *
 * @author Nick Markantonis
 * @version 1.0
 * @see Card
 */
public class NumberCard extends Card{

	/* **************************************************************** */
	/*    ALL THE RETURN STATEMENTS FROM NOW ON ARE ONLY SO THAT THE    */
	/*          PROGRAM CAN COMPILE, THEY ARE NOT FINAL!!!!             */
	/* **************************************************************** */

	/**
	 * Constructs the Card object and initializes all variables as needed.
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
	 *   <li>1 &lt;= cardID &lt;= 10</li>
	 * </ul>
	 *
	 * @param palaceID the ID of the palace the card belongs to
	 * @param cardID the numerical Card value
	 * @see Card
	 */
	public NumberCard(int palaceID,int cardID) {
		// Logic Here
		super(palaceID,cardID);
	}
}
