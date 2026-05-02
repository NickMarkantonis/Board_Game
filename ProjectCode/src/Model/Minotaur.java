package Model;

/**
 * Interface for the Minotaur Special Card
 *
 * @author Nick Markantonis
 * @version 1.0
 * @see SpecialCard
 */
public class Minotaur extends SpecialCard{

	/* **************************************************************** */
	/*    ALL THE RETURN STATEMENTS FROM NOW ON ARE ONLY SO THAT THE    */
	/*            PROGRAM CAN COMPILE, THEY ARE NOT FINAL!!!            */
	/* **************************************************************** */

	/**
	 *	Constructs the Minotaur Special Card object by calling the constructor of the super class (Special Card)
	 * <br>
	 * the cardValue parameter will hold the stable value -1 which is the ID for the minotaur card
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
	 * </ul>
	 *
	 * @param palaceID the ID of the palace the card belongs too
	 * @see SpecialCard
	 */
	public Minotaur(int palaceID) {
		super(palaceID,-1);
	}
}
