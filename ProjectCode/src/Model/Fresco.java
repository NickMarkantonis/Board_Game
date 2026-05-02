package Model;

/**
 * Interface for all Fresco's
 *
 * @author Nick Markantonis
 * @version 1.0
 * @see Finding
 */
public class Fresco extends Finding{
	private boolean FoundByPlayerA; // Αν Το έχει βρεί ο παίχτης Α
	private boolean FoundByPlayerB; // Αν το έχει βρεί ο παίχτης Β

	private static final int[] scorePerVariation = new int[] {20,20,15,20,15,15};
	// Η αξία από κάθε τοιχογραφία

	private static final String[] HistoricalTittle = new String[] {
		"Φωτογράφισες την Τοιχογραφία: Οι γαλάζιες κυρίες!!!",
		"Φωτογράφισες την Τοιχογραφία: Τα ταυροκαθάψια!!!",
		"Φωτογράφισες την Τοιχογραφία: Τα δελφίνια!!!",
		"Φωτογράφισες την Τοιχογραφία: Ο πρίγκιπας με τα κρίνα",
		"Φωτογράφισες την Τοιχογραφία: Πομπή νέων!!!",
		"Φωτογράφισες την Τοιχογραφία: Η παριζιάνα!!!"
	};

	private static final String[] HistoricalInfo = new String[] {
		"Όμορφες Μινωίτισσες που κουβεντιάζουν. Έχουν ωραία φορέματα, σύμφωνα με τη <br>" +
			"μόδα της εποχής, όμορφα χτενισμένα μαλλιά και πολύτιμα κοσμήματα.",
		"Τα ταυροκαθάψια ήταν ένα αγώνισμα που συνηθιζόταν πολύ στα μινωικά χρόνια. <br>" +
			"Περιλάμβανε το πιάσιμο του ταύρου από τα κέρατα, το επικίνδυνο άλμα στη ράχη <br>" +
			"του ζώου και τέλος το πήδημα στο έδαφος πίσω του.",
		"Η τοιχογραφία αυτή προέρχεται από τo μέγαρο της βασίλισσας. Δελφίνια κολυμπούν <br>" +
			"ανάμεσα σε ψάρια, μέσα στα κύματα.",
		"Εικονίζεται επιβλητική ανδρική μορφή, που βαδίζει προς τα αριστερά σε <br>" +
			"απροσδιόριστο ερυθρό φόντο. Φοράει το τυπικό μινωικό περίζωμα με φαρδιά ζώνη, <br>" +
			"περιδέραιο στο λαιμό και πλούσιο κάλυμμα κεφαλής διακοσμημένο με κρίνα και <br>" +
			"φτερά παγωνιού. Η στάση των χεριών του δείχνει ότι ίσως έσερνε με το αριστερό <br>" +
			"του χέρι ένα ζώο ή κάποιο μυθικό τέρας, γρύπα ή σφίγγα. Ο νέος ονομάσθηκε από <br>" +
			"τους ερευνητές «πρίγκηπας», γιατί θεωρήθηκε ότι αποδίδει το βασιλιά-ιερέα, που <br>" +
			"ζούσε στο ανάκτορο της Κνωσού.!!!",
		"Νέοι λαμβάνουν μέρος σε θρησκευτική πομπή και φέρουν αγγεία με δώρα για τη <br>" +
			"θεότητα ή για το βασιλιά. Η τοιχογραφία αυτή κοσμούσε τον λεγόμενο «διάδρομο <br>" +
			"της πομπής» του ανακτόρου της Κνωσού.",
		"Εικονίζεται μια γυναίκα αριστοκρατικής καταγωγής σε θέση προφίλ.  Ονομάστηκε <br>" +
			"«Παριζιάνα» από τον Άρθουρ Έβανς, γιατί το 1903 (έτος που ανακαλύφθηκε) τα <br>" +
			"μεγάλα μάτια, τα κατσαρά μαλλιά, τα έντονα κόκκινα χείλη και η ανασηκωμένη μύτη <br>" +
			"θεωρούνταν τα ιδεώδη της γυναικείας ομορφιάς, τα οποία μόνο μια όμορφη γυναίκα <br>" +
			"από … το Παρίσι μπορούσε να τα ενσαρκώσει.",
	};

	/* **************************************************************** */
	/*    ALL THE RETURN STATEMENTS FROM NOW ON ARE ONLY SO THAT THE    */
	/*            PROGRAM CAN COMPILE, THEY ARE NOT FINAL!!!            */
	/* **************************************************************** */

	/**
	 * Constructs the Fresco object and initializes all variables as needed
	 * We call the super class with parameters:
	 * <ul>
	 *   <li>score: the score of the finding according to the table</li>
	 * 	 <li>numOfVariations: 6</li>
	 * 	 <li>Variation: which ever variation it is</li>
	 * </ul>
	 *
	 * <p>The different variations correspond as follows:</p>
	 * <ul>
	 *   <li>0: The Blue Ladies</li>
	 *   <li>1: Tayrokathapsia</li>
	 *   <li>2: Dolphins</li>
	 *   <li>3: The Prince with the Lily</li>
	 *   <li>4: Youth Parade</li>
	 *   <li>5: The Parisian</li>
	 * </ul>
	 *
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>0 &lt;= Variations &lt; 6</li>
	 * </ul>
	 *
	 * @param Variation Which of the possible 6 variations it is
	 * @see Finding
	 */
	public Fresco(int Variation) {
		super(scorePerVariation[Variation], 6,Variation);
		FoundByPlayerA = false;
		FoundByPlayerB = false;
	}

	// Getters ==========================================================================================================================================================

	/**
	 * Returns the tittle of the current fresco <br>
	 * Overwrites the previous function from the superClass
	 * @return the tittle of the current fresco
	 */
	public String getFindingTittle() {
		return HistoricalTittle[super.Variation];
	}

	/**
	 * Returns the info of the current fresco <br>
	 * Overwrites the previous function from the superClass
	 * @return the info of the current fresco
	 */
	public String getFindingInfo() {
		return HistoricalInfo[super.Variation];
	}

	/**
	 * Returns if the fresco has been found by the player A
	 * @return if the fresco has been found by the player A
	 */
	public boolean FoundByPlayerA() {
		return FoundByPlayerA;
	}

	/**
	 * Returns if the fresco has been found by the player B
	 * @return if the fresco has been found by the player B
	 */
	public boolean FoundByPlayerB() {
		return FoundByPlayerB;
	}


	/**
	 * Returns the info of the fresco specified <br>
	 * Overwrites the previous function from the superClass
	 *
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>0 &lt;= Variations &lt; 6</li>
	 * </ul>
	 *
	 * @return the info of the fresco specified
	 */
	public static String getFindingTittleAt(int Variation) {
		if (Variation < 0 || Variation > 6) {
			throw new IllegalArgumentException();
		}
		return HistoricalTittle[Variation];
	}

	/**
	 * Returns the info of the fresco specified <br>
	 * Overwrites the previous function from the superClass
	 *
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>0 &lt;= Variations &lt; 6</li>
	 * </ul>
	 *
	 * @return the info of the fresco specified
	 */
	public static String getFindingInfoAt(int Variation) {
		if (Variation < 0 || Variation > 6) {
			throw new IllegalArgumentException();
		}
		return HistoricalInfo[Variation];
	}

	/**
	 * declares that the finding has been found by the player A
	 */ // TODO new
	public void declareFoundPlayerA(){
		if (FoundByPlayerA)
			throw new IllegalArgumentException("PlayerA has already found it");
		FoundByPlayerA = true;
	}

	/**
	 * declares that the finding has been found by the player A
	 */ // TODO new
	public void declareFoundPlayerB(){
		if (FoundByPlayerB)
			throw new IllegalArgumentException("PlayerB has already found it");
		FoundByPlayerB = true;
	}
}
