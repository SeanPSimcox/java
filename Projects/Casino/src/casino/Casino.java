package casino;

import dealer.Card;
import dealer.DeckOfCards;

/**
 * The Casino class is the entry point to the card game simulation.
 * It demonstrates the creation, shuffling, and dealing of a deck of cards.
 * 
 * @author Shashoom
 */
public class Casino 
{

    /**
     * The main method that runs the card game simulation.
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        // Create a new deck of cards.
        DeckOfCards deck = new DeckOfCards();
        
        // Displat the original, unshuffled deck.
        System.out.println("Original deck:");
        deck.displayDeck();
        
        // Shuffle the deck.
        deck.shuffle();
        
        // Display the shuffled deck.
        System.out.println("\nShuffled deck:");
        deck.displayDeck();
        
        // Deal all the cards from the deck.
        System.out.println("Deal");
        for(int x=0; x < 52; x++)
            deck.deal();
        
        // Attempt to diplay the deck, which should be empty after dealing all 
        // the cards.
        deck.displayDeck();
    }
    
}
