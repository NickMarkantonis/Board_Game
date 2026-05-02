package Model;

public class Stack {
	private Card[] cards;
	private int top;

	/**
	 * Constructs the Stack object and initializes it's variables as it should
	 *
	 * <p>Preconditions:</p>
	 * <ul>
	 *   <li>The size of the parameter cards is 56</li>
	 * </ul>
	 *
	 * @param cards the cards to initialize the sack with
	 */
	public Stack(Card[] cards) {
		this.cards = cards;
		this.top = 83;
	}

	/**
	 * Returns the top card from the array
	 * @return the top card from the array
	 */
	public Card drawCard() {
		return this.cards[this.top--];
	}
}
