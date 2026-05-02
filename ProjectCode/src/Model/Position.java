package Model;

/**
 * Interface for the positions towards a path
 *
 * @author Nick Markantonis
 * @version 1.0
 */
public abstract class Position {
	private int pos;	// Η θέση του τετράγωνου
	private final static int[] Score = new int[] {-20,-15,-10,5,10,15,30,35,50};

	/* **************************************************************** */
	/*    ALL THE RETURN STATEMENTS FROM NOW ON ARE ONLY SO THAT THE    */
	/*            PROGRAM CAN COMPILE, THEY ARE NOT FINAL!!!            */
	/* **************************************************************** */

	/**
	 * Constructs the Path object and initializes all variables as needed
	 * @param pos the number of the position
	 */
	public Position(int pos) {
		this.pos = pos;
	}

	// Getters ==========================================================================================================================================================

	/**
	 * Returns how much score the current position given
	 * @return how much score the current position given
	 */
	public static int getScoreOfPos(int pos) {
		return Score[pos];
	}

	/**
	 * Returns the position of the positions
	 * @return the position of the positions
	 */
	public int getPos() {
		return pos;
	}

	/**
	 * Returns the finding of the current position
	 * @return the finding of the current position
	 */
	public Finding getFinding() {
		return null;
	}
}
