package Model;

/**
 * Interface for the Snake Goddess finding
 *
 * @author Nick Markantonis
 * @version 1.0
 * @see Finding
 */
public class SnakeGoddess extends Finding {
								// Πόσο σκορ αντιστοιχεί για κάθε αριθμό απο αγάλματα που έχει ένας παίχτης
	private static final int[] scoreForGoddess = new int[] {0,-20,-15,10,15,30,50};

	private final String[] HistoricalTittle = new String[] {
		"Βρήκες ένα άγαλμα της Θεάς των Φιδιών!!!"
	};		// Ο τίτλος του αγάλματος


	private final String[] HistoricalInfo = new String[]{ // Οι ιστορικές πληροφορίες του αγάλματος
		"Ως η θεά με τα φίδια ονομάζεται ο τύπος αγαλματίδιου που βρέθηκε σε ανασκαφές <br>" +
			"στους Μινωικούς αρχαιολογικούς τόπους που παρουσιάζει γυναίκα να κρατάει φίδια. <br>" +
			"Τα αγαλματίδα χρονολογούνται στον 16ο αιώνα π.Χ.. Λίγες πληροφορίες έχουμε για <br>" +
			"την ερμηνεία των αγαλματιδίων. Ο Έβανς συνδέει την θεά των όφεων με την <br>" +
			"Αιγυπτιακή θεά Ουατζέτ. Είναι προπομπός της κρητικής Ρέας και παρουσιάζει <br>" +
			"μεγάλη ομοιότητα με την φρυγική Κυβέλη και την εφεσία Αρτέμιδα."
	};


	/* **************************************************************** */
	/*    ALL THE RETURN STATEMENTS FROM NOW ON ARE ONLY SO THAT THE    */
	/*            PROGRAM CAN COMPILE, THEY ARE NOT FINAL!!!            */
	/* **************************************************************** */

	/**
	 * Constructs the SnakeGoddess
	 * We call the super class with parameters:
	 * <ul>
	 *   <li>score: 0 (As we calculate it with another way)</li>
	 * 	 <li>numOfVariations: 1</li>
	 * 	 <li>Variation: 0</li>
	 * </ul>
	 *
	 * @see Finding
	 */
	public SnakeGoddess() {
		// Logic Here
		super(0,1,0);
	}

	// Getters ==========================================================================================================================================================

	/**
	 * Returns the tittle of the Snake Goddess <br>
	 * Overwrites the previous function from the superClass
	 * @return the tittle of the Snake Goddess
	 */
	public String getFindingTittle() {
		return HistoricalTittle[0];
	}

	/**
	 * Returns the info of the Snake Goddess <br>
	 * Overwrites the previous function from the superClass
	 * @return the info of the Snake Goddess
	 */
	public String getFindingInfo() {
		return HistoricalInfo[0];
	}

	// Methods ==========================================================================================================================================================

	/**
	 * Calculates how much score the number of goddesses the player has translate to
	 *
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>0 &lt;= numOfGoddess &lt; 7</li>
	 * </ul>
	 *
	 * @param numOfGoddess how many goddesses the player has
	 * @return the score adequate to the number of goddesses
	 */
	public static int calcScore(int numOfGoddess) {
		final int[] score = new int[] {0,-20,-15,10,15,30,50};
		if (numOfGoddess > 6)
			return score[6];
		return score[numOfGoddess];
	}

}
