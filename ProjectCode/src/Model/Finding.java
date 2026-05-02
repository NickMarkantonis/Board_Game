package Model;

/**
 * Interface for all possible Findings
 *
 * @author Nick Markantonis
 * @version 1.0
 */
public abstract class Finding {
	protected int score;										// το σκόρ που δίνει το έυρημα
	protected int Variation;                // Πια απαλλαγή είναι
	protected int numOfVariations;          // Πόσες απαλλαγές έχει το έυρημα
	protected boolean hasBeenFound;					// αν έχει ανακαλυφτεί το έυρημα
	protected boolean isDestroyed;          // αν το έυρημα έχει καταστραφεί
	protected String pathToImage;           // Η θέση μνήμης της φωτογραφίας
	protected final int[] scoreValues = new int[] {35,25,15,20,0};
																					// Τα αποδεκτά σκορ

	/* **************************************************************** */
	/*    ALL THE RETURN STATEMENTS FROM NOW ON ARE ONLY SO THAT THE    */
	/*            PROGRAM CAN COMPILE, THEY ARE NOT FINAL!!!            */
	/* **************************************************************** */

	/**
	 * Constructs the Finding object and initializes all variables as needed
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>The score parameter is amongst the acceptable values</li>
	 *   <li>0 &lt; numOfVariations</li>
	 *   <li>0 &lt; Variation &lt; numOfVariations</li>
	 * </ul>
	 *
	 * @param score	how much score the current finding gives
	 * @param numOfVariations how many different variations the finding may have
	 * @param Variation which of all variations the finding is
	 */
	public Finding(int score, int numOfVariations, int Variation) {
		boolean tmp = false;
		for (int scoreValue : scoreValues) {
			if (score == scoreValue) {
				tmp = true;
				break;
			}
		}
		if (numOfVariations <= 0 ||  Variation > numOfVariations || !tmp) {
			throw new IllegalArgumentException("An Error occurred during the initialization of Finding");
		}
		this.score = score;
		this.Variation = Variation;
		this.numOfVariations = numOfVariations;
		this.hasBeenFound = false;
		this.isDestroyed = false;
		this.pathToImage = this.FindImagePath();
	}

	// Getters ==========================================================================================================================================================

	/**
	 * Returns how many points the finding given
	 * @return how many points the finding given
	 */
	public int getScore() {
		return this.score;
	}

	/**
	 * Returns which variation it is
	 * @return which variation it is
	 */
	public int getVariation() {
		return this.Variation;
	}

	/**
	 * Returns the path the image
	 * @return the path the image
	 */
	public String getPathToImage() {
		return pathToImage;
	}

	/**
	 * Returns if the finding has been uncovered yet
	 * @return if the finding has been uncovered yet
	 */
	public boolean hasBeenFound() {
		return this.hasBeenFound;
	}

	/**
	 * Returns if the finding has been destroyed
	 * @return if the finding has been destroyed
	 */
	public boolean hasBennDestroyed() {
		return this.isDestroyed;
	}

	/**
	 * Returns the tittle of the current rare finding <br>
	 * To be overwritten by the subclasses
	 * @return the tittle of the current finding
	 */
	public String getFindingTittle() {
		return "";
	}

	/**
	 * Returns the info of the current finding <br>
	 * To be overwritten by the subclasses
	 * @return the info of the current finding
	 */
	public String getFindingInfo() {
		return "";
	}

	/**
	 * Returns the info of the finding specified <br>
	 * To be overwritten by the subclasses
	 *
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>0 &lt;= Variations &lt; 4</li>
	 * </ul>
	 *
	 * @return the info of the finding specified
	 */
	public static String getFindingTittleAt(int Variation) {
		return "";
	}

	/**
	 * Returns the info of the rare finding specified <br>
	 * To be overwritten by the subclasses
	 *
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>0 &lt;= Variations &lt; 4</li>
	 * </ul>
	 *
	 * @return the info of the rare finding specified
	 */
	public static String getFindingInfoAt(int Variation) {
		return "";
	}

	// Methods ==========================================================================================================================================================

	/**
	 * Declares that the finding has been found
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>The finding is not destroyed</li>
	 * </ul>
	 */
	public void declareFound() {
		if (this.hasBeenFound) {
			throw new IllegalArgumentException("the findings appears to already be found");
		}
		this.hasBeenFound = true;
	}

	/**
	 * Destroys the finding
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>It is not already Destroyed</li>
	 * </ul>
	 */
	public void destroy() {
		this.isDestroyed = true;
	}

	/**
	 * Locates and returns the image path for the image of the finding
	 * @return the path for image adequate to the finding
	 */
	private String FindImagePath() {
		String findingName = "";
		if (numOfVariations == 1) findingName = "s";
		else if (numOfVariations == 4) findingName = "r" + Variation;
		else if (numOfVariations == 6) findingName = "f" + Variation;
		else System.out.println("Huh");
		return "project_assets/images/findings/" + findingName + ".jpg";
	}
}
