package Model;

/**
 * Interface for all Rare Findings
 *
 * @author Nick Markantonis
 * @version 1.0
 * @see Finding
 */
public class RareFinding extends Finding{
	private static final int[] scorePerVariation = new int[] {25,25,35,25};
													// Η αξία από κάθε σπάνιο έυρημα
	private static final String[] HistoricalTittle = new String[] {
		"Ανακάλυψες το Δαχτυλίδι του Μίνωα !!!",
		"Ανακάλυψες το Κόσμημα των Μαλίων!!!",
		"Ανακάλυψες το Δίσκο της Φαιστού!!!",
		"Ανακάλυψες το Ρυτό της Ζάκρου!!!"
	};                    	// Ο τίτλος από κάθε έυρημα

	private static final String[] HistoricalInfo = new String[] {
		"Το «Δαχτυλίδι του Μίνωα», ένα από τα μεγαλύτερα και σπανιότερα χρυσά <br>" +
			"σφραγιδικά στον κόσμο, θεωρείται από τα καλύτερα δείγματα της <br>" +
			"κρητομυκηναϊκής σφραγιδικής. Φέρει σύνθετη θρησκευτική παράσταση, <br>" +
			"που απεικονίζει μορφές οι οποίες εντάσσονται στην κρητομυκηναϊκή <br>" +
			"θεματολογία, δεντρολατρία με καθιστή θεά, ουρανό, γη και θάλασσα, με <br>" +
			"ιερό πλοίο που έχει μορφή ιππόκαμπου.",
		"Το χρυσό κόσμημα των μελισσών που φιλοξενείται στο Αρχαιολογικό Μουσείο <br>" +
			"Ηρακλείου, είναι διάσημο αρχαιολογικό εύρημα από τον Χρυσόλακκο, τον <br>" +
			"ταφικό περίβολο της νεκρόπολης των Μαλίων.",
		"Ο Δίσκος της Φαιστού είναι ένα αρχαιολογικό εύρημα από τη Μινωική πόλη της <br>" +
			"Φαιστού στη νότια Κρήτη και χρονολογείται πιθανώς στον 17ο αιώνα π.Χ.. <br>" +
			"Αποτελεί ένα από τα γνωστότερα μυστήρια της αρχαιολογίας, αφού ο σκοπός της <br>" +
			"κατασκευής του και το νόημα των όσων αναγράφονται σε αυτόν παραμένουν <br>" +
			"άγνωστα. Ο δίσκος ανακαλύφθηκε στις 3 Ιουλίου 1908 από τον Ιταλό αρχαιολόγο <br>" +
			"Λουίτζι Περνιέ (Luigi Pernier) και φυλάσσεται σήμερα στο Αρχαιολογικό <br>" +
			"Μουσείο Ηρακλείου.",
		"Το αγγείο βρέθηκε στο θησαυροφυλάκιο του ανακτόρου της Ζάκρου μαζί με άλλα <br>" +
			"μοναδικά στο είδος τους τελετουργικά σκεύη της νεοανακτορικής εποχής και <br>" +
			"αποτελεί χαρακτηριστικό παράδειγμα της εφευρετικότητας και καλαισθησίας των <br>" +
			"Μινωιτών τεχνιτών."
	};                   // Οι ιστορικές πληροφορίες για κάθε έυρημα

	/* **************************************************************** */
	/*    ALL THE RETURN STATEMENTS FROM NOW ON ARE ONLY SO THAT THE    */
	/*            PROGRAM CAN COMPILE, THEY ARE NOT FINAL!!!            */
	/* **************************************************************** */

	/**
	 * Constructs the RareFinding object and initializes all variables as needed
 	 * We call the super class with parameters:
	 * <ul>
	 *   <li>score: the score of the finding according to the table</li>
	 * 	 <li>numOfVariations: 4</li>
	 * 	 <li>Variation: which ever variation it is</li>
	 * </ul>
	 *
	 * <p>The different variations correspond as follows:</p>
	 * <ul>
	 *   <li>0: Ring of Minos</li>
	 *   <li>1: Jewelry of Malia</li>
	 *   <li>2: Phaistos Disc</li>
	 *   <li>3: Ryto Zakrou</li>
	 * </ul>
	 *
	 <p>Preconditions:</p>
	 * <ul>
	 *   <li>0 &lt;= Variations &lt; 6</li>
	 * </ul>
	 *
	 * @param Variation Which of the possible 4 variations it is
	 * @see Finding
	 */
	public RareFinding(int Variation) {
		super(scorePerVariation[Variation],4,Variation);
	}

	// Getters ==========================================================================================================================================================

	/**
	 * Returns the tittle of the current rare finding <br>
	 * Overwrites the previous function from the superClass
	 * @return the tittle of the current rare finding
	 */
	public String getFindingTittle() {
		return HistoricalTittle[super.Variation];
	}

	/**
	 * Returns the info of the current rare finding <br>
	 * Overwrites the previous function from the superClass
	 * @return the info of the current rare finding
	 */
	public String getFindingInfo() {
		return HistoricalInfo[super.Variation];
	}

	/**
	 * Returns the info of the rare finding specified <br>
	 * Overwrites the previous function from the superClass
	 *
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>0 &lt;= Variations &lt; 4</li>
	 * </ul>
	 *
	 * @return the info of the rare finding specified
	 */
	public static String getFindingTittleAt(int Variation) {
		if (Variation < 0 || Variation > 4) {
			throw new IllegalArgumentException();
		}
		return HistoricalTittle[Variation];
	}

	/**
	 * Returns the info of the rare finding specified <br>
	 * Overwrites the previous function from the superClass
	 *
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>0 &lt;= Variations &lt; 4</li>
	 * </ul>
	 *
	 * @return the info of the rare finding specified
	 */
	public static String getFindingInfoAt(int Variation) {
		if (Variation < 0 || Variation > 4) {
			throw new IllegalArgumentException();
		}
		return HistoricalInfo[Variation];
	}

}
