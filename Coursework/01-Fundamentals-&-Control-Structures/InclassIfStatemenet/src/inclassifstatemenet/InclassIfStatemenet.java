package inclassifstatemenet;

import java.util.Scanner;

/**
 *
 * @author Shash
 */
public class InclassIfStatemenet {

    /**
     * Declare 3 variables
     * Call compareTo on the Utility object with value
     *
     * @param args
     */ 
     
    public static void main(String[] args) 
    {
        utility temp = new utility();
        int value = 10;
        int result;
        
        result = temp.compareTo(value);
        if (result ==0)
            System.out.println("The value is ZERO");
        else if (result < 0)// result == -1
            System.out.println("The value is negative");
        else //this is when result is 1
            System.out.println("The value is a positive");
        
        temp.DetermineVote(14);
        temp.DetermineVote(21);
        temp.DetermineVote(18);
        
        result = temp.EvenOrOdd(100);
        if(result == 0)
            System.out.println("The value is even");
        else
            System.out.println("The value is odd");
        
        temp.Largest(1,1);
        temp.Largest(-5,20);
        temp.Largest(5,-2);
        
        boolean areEqual;
        String word1, word2;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter word one ");
        word1 = input.nextLine();
        System.out.println("Enter word two ");
        word2 = input.nextLine();
        areEqual = temp.StringEqual(word1, word2);
        /*areEqual = temp.StringEqual("apple", "Apple");
        */
        if (areEqual)
            System.out.println("The words are the same");
        else
            System.out.println("The words are not the same");
        
    }
    
}
