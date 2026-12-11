package dealer;

import java.util.Random;
import java.util.Stack;

/**
 * Represents a deck of playing cards. In this deck, the cards are stored in a
 * stack. The deck can be shuffled and displayed.
 * 
 * @author Shashoom
 */
public class DeckOfCards
{
    /**
     * Stack to hold the Card objects.
     */
    private final Stack<Card> stackOfCards;
    /**
     * Random number generator for the shuffling the deck.
     */
    private Random rand = new Random();
    
    /**
     * Constructs a new deck of cards. The deck is initially filled with cards 
     * in a sorted order.
     */
    public DeckOfCards() 
    {
        stackOfCards = new Stack<Card>();
        
        //Initializr the deck with Card Objects.
        for(int suit = 1; suit <= Card.NUM_SUITS; suit++)
        {
            for(int faceValue = 1; faceValue <= Card.NUM_FACES; faceValue++)
            {
                stackOfCards.push(new Card(faceValue,suit));
            }
            
        }
    }

    /**
     * Shuffles the deck of cards by performing a series of random splits and 
     * merges.
     */
    public void shuffle()
    {
        int numberOfShuffles = 20;
        for(int n = 0; n < numberOfShuffles; n++)
        {
            // Temporary stacks to hold the split halves of the deck.
            Stack<Card> lHalf = new Stack<>();
            Stack<Card> rHalf = new Stack<>();
            Stack<Card> shuffD = new Stack<>();
            
            //Find the middle of the stack and split the deck approximately in half.
            int middle = stackOfCards.size()/2;
            for (int i = 0; i < middle; i++)
            {
                lHalf.push(stackOfCards.get(i));
            }
            for (int i = middle; i < stackOfCards.size(); i++)
            {
                rHalf.push(stackOfCards.get(i));
            }
            
            //Merge the halves back into a single stack in a random order.
            while(!lHalf.isEmpty() || !rHalf.isEmpty())
            {
                if(!lHalf.isEmpty() && (rHalf.isEmpty() || rand.nextBoolean()))
                {
                    shuffD.push(lHalf.pop());
                }
                if(!rHalf.isEmpty() && (lHalf.isEmpty() || rand.nextBoolean()))
                {
                    shuffD.push(rHalf.pop());
                }
            }
            
            // Clear the original stack and refill it with the shuffled cards.
            stackOfCards.clear();
            while(!shuffD.isEmpty())
            {
                stackOfCards.push(shuffD.pop());
            }
        }
    }
        
    /**
     * Displays all the cards in the deck to the console.
     */
    public void displayDeck()
    {
       if(stackOfCards.isEmpty())
       {
           System.out.println("The deck is empty.");
       }
       else
       {
            for(Card card : stackOfCards)
            {
                System.out.println(card.toString());
            }
       } 
    }
        
    /**
     * Deals the top card form the deck.
     * 
     * @return The card that was dealt from the deck.
     * @throws IllegalStateException if there are no more cards to deal.
     */
    public Card deal()
    {
        if(!stackOfCards.isEmpty())
        {
            // Remove the top card from the stack and return it.
            Card dealtCard = stackOfCards.pop();
            System.out.println(dealtCard);
            return dealtCard;
        }
        else
        {
            // If the deck is empty, throw and exception
            throw new IllegalStateException("No more cards in the deck.");
        }
  
    }

}