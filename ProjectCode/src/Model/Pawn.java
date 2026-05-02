package Model;

/**
 * Interface for the two pawns
 *
 * @author Nick Markantonis
 * @version 1.0
 */
public abstract class Pawn {
	protected int palaceID;  // Το ανάκτορο στο οποίο είναι
	protected int position;  // Η θέση του πάνω στο μονοπάτι
	protected boolean isUncovered;

	/* **************************************************************** */
	/*    ALL THE RETURN STATEMENTS FROM NOW ON ARE ONLY SO THAT THE    */
	/*            PROGRAM CAN COMPILE, THEY ARE NOT FINAL!!!            */
	/* **************************************************************** */

	/**
	 * Constructs the Pawn object and initializes all variables as needed <br>
	 * It initializes the palaceID and position to -1 to  show that the pawn has not
	 * been deployed yet.
	 */
	public Pawn() {
		this.palaceID = -1;
		this.position = -1;
		isUncovered = false;
	}

	// Getters ==========================================================================================================================================================

	/**
	 * Returns the position of the pawn
	 * @return the position of the pawn
	 */
	public int getPos() {
		return position;
	}

	/**
	 * Returns the Palace of the Pawn
	 * @return the Palace of the Pawn
	 */
	public int getPalaceID() {
		return palaceID;
	}

	public boolean getIsUncovered() {
		return isUncovered;
	}

	// Methods ==========================================================================================================================================================

	/**
	 * Starts the pawn at the beginning of the Palace with palaceID given
	 *
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>0 &lt;= palaceID &lt;= 3</li>
	 *   <li>The player does not already have a pawn of his on the same palace</li>
	 *   <li>The pawn has not already been placed</li>
	 * </ul>
	 *
	 * @param palaceID the palace the pawn should start
	 */
	public void placePawn(int palaceID) {
		if (palaceID < 0 || palaceID > 3) {
			System.out.println("Invalid palace ID");
			return;
		}
		this.palaceID = palaceID;
		this.position = 0;
	}

	/**
	 * Moves the pawn one position, also checks if the new position has a finding and if it does acts
	 * accordingly
	 *
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>The Pawn has already been placed</li>
	 * </ul>
	 *
	 * @return if the position the pawn is at is a finding position
	 */ // TODO changes done
	public boolean movePawnOne() {
		if (position == -1) {
			System.out.println("Pawn has not been placed yet");
			return false;
		}
		if (position < 8)
			position++;
		return Path.isFindingPos(position);
	}

	/**
	 * Move the pawn back in case a minotaur card was thrown
	 *
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>The Pawn has already been placed</li>
	 *   <li>The Pawn has not passed the Check Point</li>
	 * </ul>
	 */
	public void movePawnBack() {
		if (position == -1) {
			System.out.println("Pawn has not been placed yet");
			return;
		}
		if (position != 0 && position < 6)
			position--;
	}

	public void uncoverPawn() {
		if (isUncovered)
			throw new IllegalStateException("Pawn has already been uncovered");
		isUncovered = true;
	}
}
