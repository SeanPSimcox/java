package palindrome;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

/**
 * The 'Palindorme class checks whether a given string is a palindrome.
 * A palindrome is a word, phrase, or sequence of characters that reads the same
 * backward as forward.
 * This class uses a stack and a queue to determine if the input string is a 
 * palindrome.
 * 
 * @author Shashoom
 */
public class Palindrome 
{  
    private static void Palindrome()
    {
        /**
         * Checks if the given string is a palindrome.
         * The method reads strings from a file named "palindromes.txt' and 
         * processes each line to determine if it is a palindrome.
         * 
         * @throws FileNotFoundException if the file "palindromes.txt" is not 
         * found.
         */
        Stack<Character> stack = new Stack<Character>();
        Queue<Character> queue = new LinkedList<Character>();
        char c;
        boolean isPal;
        
        File inFile = new File("palindromes.txt");
        try
        {
            Scanner input = new Scanner(inFile);
            String pal;
            while(input.hasNext())
            {
                pal = input.nextLine();
                isPal = true;
                System.out.println(pal);
                for(int p = 0; p < pal.length(); p++)
                {
                    c = pal.charAt(p);
                    if(c != ' ')
                    {
                        stack.push(c);
                        queue.add(c);
                    }
                }
                
                while(isPal && !stack.isEmpty())
                {
                    if(Character.toLowerCase(stack.pop()) != 
                            Character.toLowerCase(queue.remove()))
                    
                        isPal = false;
                }
                stack.clear();
                queue.clear();

                if(isPal)
                    System.out.println("This is a palindrome! ");
                else
                    System.out.println("This is not a palindrome! ");
            }
        }
        catch(FileNotFoundException ex)
        {
            //Handle or not handle the exception 9e.g., print an error message.
        }
    }
    

    /**
     * Entry point for running the Palindrome class.
     * Calls the Palindrome() method to check palindromes.
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        Palindrome();
    }
    
}
