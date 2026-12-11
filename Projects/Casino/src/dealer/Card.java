package dealer;

/**
 * Represents a playing card with a face value and suit. This class provides the
 * constants for the face values (Ace through King) 
 * and the suits (Clubs, Diamonds, Hearts, Spades).
 * It also includes methods to retrieve the card's face value and suit in string
 * format.
 * 
 * @author Shashoom
 */
public class Card 
{
    // Constants for the face values.
    public final static int ACE = 1;
    public final static int TWO = 2;
    public final static int THREE = 3;
    public final static int FOUR = 4;
    public final static int FIVE = 5;
    public final static int SIX = 6;
    public final static int SEVEN =7;
    public final static int EIGHT = 8;
    public final static int NINE = 9;
    public final static int TEN = 10;
    public final static int JACK = 11;
    public final static int QUEEN = 12;
    public final static int KING = 13;
    
    // Constants for the suits.
    public final static int CLUBS = 1;
    public final static int DIAMONDS = 2;
    public final static int HEARTS = 3;
    public final static int SPADES = 4;
    
    // Constants for the number of faces and suits.
    protected final static int NUM_FACES = 13;
    protected final static int NUM_SUITS = 4;
    
    // Fields for the face calue and suit of the card.
    private final int faceValue;
    private final int suit;
    
    /**
     * Constructs a card with the specified face value and suit.
     * 
     * @param faceValue The face value of the card.
     * @param suit The suit of the card.
     */
    public Card(int faceValue , int suit)
    {
        this.faceValue = faceValue;
        this.suit = suit;
    }
    
    /**
     * Returns a string representation of the card, which includes the face value
     * and suit.
     * 
     * @return
     */
    @Override
    public String toString()
    {
        String [] faces = {"Ace", "Two", "Three", "Four", "Five", "Six", 
                  "Seven", "Eight", "Nine", "Ten", "Jack", "Queen", "King"};
        String [] suits = {"Clubs", "Diamonds", "Hearts", "Spades"};
        
        return faces[this.faceValue - 1] + " of " + suits[this.suit - 1] ;
    }
    
}
