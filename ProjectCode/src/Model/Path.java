package Model;

import java.util.Arrays;
import java.util.Collections;

/**
 * Interface for the path's leading the temples
 *
 * @author Nick Markantonis
 * @version 1.0
 */
public class Path {
	private int palaceID;
	private Position[] Blocks;
	private Card lastPlayedCard;
	private static final int[] findingPos = new int[] {1,3,5,7,8};

	/* **************************************************************** */
	/*    ALL THE RETURN STATEMENTS FROM NOW ON ARE ONLY SO THAT THE    */
	/*            PROGRAM CAN COMPILE, THEY ARE NOT FINAL!!!            */
	/* **************************************************************** */

	/**
	 * Constructs the Path object and initializes all variables as needed <br>
	 * Initializes the array with all the positions, in the finder positions it
	 * gives it the adequate Finding from the parameter array
	 *
	 * @param posFinds the findings we should add in the Finding positions
	 */
	public Path(int palaceID, Finding[] posFinds) {
		this.palaceID = palaceID;
		// creating the rare finding for the path and putting it in a random block
		posFinds[4] = new RareFinding(palaceID);
		Collections.shuffle(Arrays.asList(posFinds));

		Blocks = new Position[] {
			new SimplePosition(0),
			new FindingPosition(posFinds[0],1),
			new SimplePosition(2),
			new FindingPosition(posFinds[1],3),
			new SimplePosition(4),
			new FindingPosition(posFinds[2],5),
			new SimplePosition(6),
			new FindingPosition(posFinds[3],7),
			new FindingPosition(posFinds[4],8)
		};
		this.lastPlayedCard = null;
	}

	// Getters ==========================================================================================================================================================

	/**
	 * Returns the ID of the palace the Path is from
	 * @return the ID of the palace the Path is from
	 */
	public int getPalaceID() {
		return this.palaceID;
	}

	/**
	 * Returns the finding of a specific position
	 *
	 * <p>Preconditions: </p>
	 * <ul>
	 *   <li>0 &lt;= pos &lt; 9</li>
	 *   <li>The position specified is a finding position</li>
	 * </ul>
	 *
	 * @param pos the position we want the finding from
	 * @return the finding of a specific position
	 */
	public Finding getFindingAt(int pos){
		if (!(Blocks[pos] instanceof FindingPosition))
			throw new IllegalArgumentException("Please give a valid Findings position");
		return (((FindingPosition) Blocks[pos]).getFinding());
	}

	/**
	 * Returns the last played card
	 * @return the last played card
	 */
	public Card getLastPlayedCard() {
		return this.lastPlayedCard;
	}

	/**
	 * Changes the last played card
	 * @param lastPlayedCard the new last played card
	 */ // TODO new
	public void changeLastPlayedCard(Card lastPlayedCard) {
		this.lastPlayedCard = lastPlayedCard;
	}

	/**
	 * Returns if a position given is a finding position based on if we have it saved in
	 * the adequate array above
	 * @param pos the position to check
	 * @return if the position is a finding position
	 */
	public static boolean isFindingPos(int pos) {
		if (pos > 8 || pos < 0)
			throw new IllegalArgumentException("Invalid finding position");

		// searching through the array to look if we find the adequate position
		boolean isFindPos = false;
		for (int i = 0; i < findingPos.length; i++) {
			if (pos == findingPos[i]) {
				isFindPos = true;
				break;
			}
		}

		return isFindPos;
	}
}
