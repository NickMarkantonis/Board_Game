package Model;

import Controller.CardManager;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Interface for the two players
 *
 * @author Nick Markantonis
 * @version 1.0
 */
public class Player {
	private String PlayerName;						// Το όνομα του παίχτη
	private int numOfArcheologists;				// Πόσους αρχαιολόγους έχει διαθέσιμους TODO new
	private int numOfTheseus;							// Πόσους θησέους έχει διαθέσιμους TODO new
	private int NumOfStatues;							// Πόσα αγάλματα έχει
	private int numOfRareFindings;				// Πόσα σπάνια ευρήματα έχει βρεί TODO new
	private int numOfFrescoes;						// Πόσες τοιχογραφίες έχει φωτογραφήσει
	private int TotalScore;								// Το σκόρ του παίχτη
	private ArrayList<Finding> Findings;	// Τα εύρημα τα που έχει μαζέψει
	private Pawn[] Pawns;									// Τα πιόνια του
	private Card[] Cards;									// Οι κάρτες του
	private boolean IsMyTurn;							// Αν έχει σειρά
	private boolean playerNum;						// Ποίος παο τους δύο παίκτες είναι
																				// false -> Player1
																				// true  -> Player2

	/* **************************************************************** */
	/*    ALL THE RETURN STATEMENTS FROM NOW ON ARE ONLY SO THAT THE    */
	/*          PROGRAM CAN COMPILE, THEY ARE NOT FINAL!!!!             */
	/* **************************************************************** */

	/**
	 * Constructs a Player object and initializes all variables as needed
	 * @param PlayerName the name of the player
	 * @param cards the cards the player gets
	 * @param playerNum who of the two players he is
	 */
	public Player(String PlayerName, Card[] cards, boolean playerNum) {
		this.PlayerName = PlayerName;
		this.numOfArcheologists = 3;
		this.numOfTheseus = 1;
		this.Cards = cards;
		this.playerNum = playerNum;
		this.IsMyTurn = false;
		this.NumOfStatues	= 0;
		this.numOfRareFindings = 0;
		this.numOfFrescoes = 0;
		this.TotalScore = 0;
		this.Findings = new ArrayList<Finding>();
		this.Pawns = new Pawn[] {
			new Archeologist(),
			new Archeologist(),
			new Archeologist(),
			new Theseus()
		};
	}

	// Getters ==========================================================================================================================================================

	/**
	 * Returns the Name of the Player
	 * @return the Name of the Player
	 */
	public String getPlayerName() {
		return this.PlayerName;
	}

	/**
	 * Returns the number of Archeologists of the player
	 * @return the number of Archeologists of the player
	 */
	public int getNumOfArcheologists() {
		return this.numOfArcheologists;
	}

	/**
	 * Returns the number of Theseus of the player
 	 * @return the number of Theseus of the player
	 */
	public int getNumOfTheseus() {
		return this.numOfTheseus;
	}

	/**
	 * Returns the number of statues the player has found
	 * @return the number of statues the player has found
	 */
	public int getNumOfStatues() {
		return this.NumOfStatues;
	}

	/**
	 * Returns the Score of the Player
	 * @return the Score of the Player
	 */
	public int getTotalScore() {
		return this.TotalScore;
	}


	/**
	 * Returns the ArrayList with all the finding the Player has found yet
 	 * @return the ArrayList with all the finding the Player has found yet
	 */
	public ArrayList<Finding> getFindings() {
		return this.Findings;
	}

	/**
	 * Returns a specific Finding from the ArrayList
	 * <p><b>Preconditions:</b></p> <ul>
	 *  <li>the position Findings[pos] is not empty</li>
	 *  </ul>
	 * @param pos the position where the finding is withing the ArrayList
	 * @return a specific Finding from the ArrayList
	 */
	public Finding getFindingAt(int pos) {
		if (pos > this.Findings.size()) {
			throw new IllegalArgumentException("have not found that many findings yet!");
		}
		return this.Findings.get(pos);
	}

	/**
	 * Returns the Array with all the Pawns
	 * @return the Array with all the Pawns
	 */
	public Pawn[] getPawns() {
		return this.Pawns;
	}

	/**
	 * Returns a specific Pawn
	 * <p><b>Preconditions:</b></p> <ul>
	 *  <li>0 &lt;= pos &lt;= 3</li>
	 *  </ul>
	 * @param palaceID the palaceID where the pawn is at
	 * @return a specific Pawn
	 */
	public Pawn getPawnAt(int palaceID) {
		if (palaceID < 0 || palaceID > 4) {
			throw new IllegalArgumentException("Each player has 4 pawns");
		}
		int i = 0;
		for (; i < 4; i++)
			if (Pawns[i].getPalaceID() == palaceID)
				break;
		return Pawns[i];
	}


	/**
	 * Returns the array with all the cards
	 * @return the array with all the cards
	 */
	public Card[] getCards() {
		return Cards;
	}

	/**
	 * Returns a specific Card
	 * <p><b>Preconditions:</b></p> <ul>
	 *  <li>0 &lt;= pos &lt;= 7</li>
	 *  </ul>
	 * @param pos the position of the specific card
	 * @return a specific Card
	 */
	public Card getCardAt(int pos) {
		if (pos < 0 || pos > 8) {
			throw new IllegalArgumentException("Each player has 8 cards!");
		}
		return this.Cards[pos];
	}

	/**
	 * Returns if it's the turn of the player to play
	 * @return if it's the turn of the player to play
	 */
	public boolean isPlayerTurn() {
		return this.IsMyTurn;
	}

	/**
	 * Returns the number of the player
	 * @return the number of the player
	 */
	public boolean getPlayerNum() {
		return this.playerNum;
	}

	/**
	 * Returns the number of rare findings the player has
	 * @return the number of rare findings the player has
	 */ // TODO new
	public int getNumOfRareFindings() {
		return this.numOfRareFindings;
	}

	/**
	 * Returns the number of frescoes the player has photographed
	 * @return the number of frescoes the player has photographed
	 */ // TODO new
	public int getNumOfFrescoes() {
		return this.numOfFrescoes;
	}

	// Methods ==========================================================================================================================================================

	/**
	 * Sets the player turn as given
	 * <p><b>Preconditions:</b></p> <ul>
	 *  <li>makings sure the boolean given is not already the case</li>
	 *  </ul>
	 * @param playerTurn what we want to set the player position to
	 */
	public void setPlayerTurn(boolean playerTurn) {
		if (this.IsMyTurn == playerTurn) {
			throw new IllegalArgumentException("player turn already set!");
		}
		this.IsMyTurn = playerTurn;
	}

	/**
	 * Adds the finding given to the findings Array
	 * @param finding the finding we want to add
	 */
	public void addFinding(Finding finding) {
		if (finding instanceof SnakeGoddess)
			NumOfStatues++;
		else if (finding instanceof RareFinding) {
			numOfRareFindings++;
			this.Findings.add(finding);
		} else if (finding instanceof Fresco) {
			numOfFrescoes++;
			this.Findings.add(finding);
		}
	}

	/**
	 * Returns if the player has a pawn at the palace with the given palaceID
	 *
	 * <p><b>Preconditions:</b></p> <ul>
	 *   <li>0 &lt;= palaceID &lt; 4</li>
	 * </ul>
	 *
	 * @param palaceID the palaceID we want to check
	 * @return if the player has a pawn at the palace with the given palaceID
	 */
	public boolean hasPawnAt(int palaceID) {
		for (int i = 0; i < 4; i++) {
			if (Pawns[i].getPalaceID() == palaceID) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Places a pawn at the palaceID given
	 *
	 * @param pawnID what pawn we want: false -> Archeologist, true -> Theseus
	 * @param palaceID where we want to place the pawn
	 */
	public void placePawnAt(boolean pawnID, int palaceID) {
		if (!pawnID) {
			int i = 0;
			while (Pawns[i].getPalaceID() != -1) i++;
			if (i > 3) {
				System.out.println("Could not find archeologist");
				return;
			}
			Pawns[i].placePawn(palaceID);
		}
		else {
			if (Pawns[3].getPalaceID() != -1) {
				System.out.println("Could not find Theseus");
				return;
			}
			Pawns[3].placePawn(palaceID);
		}
	}

	/**
	 * Calculates the Score of the player at the current time and updates the variables
	 * holding how much he has
	 */
	public void calcScore() {
		int score = 0;

		// score from findings
		for (Finding f : this.Findings)
			score += f.getScore();
		score += SnakeGoddess.calcScore(this.NumOfStatues);

		// score from positions
		for (Pawn p : Pawns) {
			if (p.getPos() != -1)
				score += Position.getScoreOfPos(p.getPos());
		}

		this.TotalScore = score;
	}

	/**
	 * Removes one archeologist from the inventory of the player
	 */ // TODO new
	public void removeArcheologist() {
		if (numOfArcheologists <= 0) {
			System.out.println("There are no archeologists!");
			return;
		}
		numOfArcheologists--;
	}

	/**
	 * Removes one Theseus from the inventory of the player
	 */ // TODO new
	public void removeTheseus() {
		if (numOfTheseus <= 0) {
			System.out.println("There are no Theseus!");
			return;
		}
		numOfTheseus--;
	}
}
