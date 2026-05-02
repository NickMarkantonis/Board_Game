package Model;

/**
 * Interface for the Finding positions leading to a path
 *
 * @author Nick Markantonis
 * @version 1.0
 * @see Position
 */
public class FindingPosition extends Position {
	private Finding finding; // το έυρημα στη συγκεκριμένη θέση
	private final static int[] possiblePos = new int[] {1,3,5,7,8};

	/* **************************************************************** */
	/*    ALL THE RETURN STATEMENTS FROM NOW ON ARE ONLY SO THAT THE    */
	/*            PROGRAM CAN COMPILE, THEY ARE NOT FINAL!!!            */
	/* **************************************************************** */

	/**
	 * Constructs the Finding Position object and initializes all variables as needed
	 *
	 * <p>Preconditions: </p>
	 * <ul>
	 *   <li>0 &lt;= pos &lt; 9</li>
	 *   <li>the position given actually translates to a finding position</li>
	 * </ul>
	 *
	 * @param finding the finding for the current position
	 * @param pos the position of the block
	 */
	public FindingPosition(Finding finding, int pos) {
		super(pos);
		this.finding = finding;
	}

	// Getters ==========================================================================================================================================================

	/**
	 * Returns the finding of the current position
	 * @return the finding of the current position
	 */
	public Finding getFinding() {
		return finding;
	}
}
