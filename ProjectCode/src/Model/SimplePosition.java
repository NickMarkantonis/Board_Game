package Model;

/**
 * Interface for the Normal positions leading to a path
 *
 * @author Nick Markantonis
 * @version 1.0
 * @see Position
 */
public class SimplePosition extends Position {
	// TODO changes done

	/* **************************************************************** */
	/*    ALL THE RETURN STATEMENTS FROM NOW ON ARE ONLY SO THAT THE    */
	/*            PROGRAM CAN COMPILE, THEY ARE NOT FINAL!!!            */
	/* **************************************************************** */

	/**
	 * Constructs the Simple Position object and initializes all variables as needed <br>
	 * All it does is call the super class with the parameter score set to what is given
	 *
	 * <p>Preconditions: </p>
	 * <ul>
	 *   <li>0 &lt;= pos &lt; 9</li>
	 *   <li>the position given actually translates to a simple position</li>
	 * </ul>
	 *
	 * @param pos The position of the block
	 */
	public SimplePosition(int pos) {
		super(pos);
	}
}
