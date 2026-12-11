package wolfgang;

import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author Shashoom
 */
public class Wolfgang 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        /*
            highest
        double
        float
        long
        int
        short
        byte
            Lowest
        */
        
        
        Scanner keyboard = new Scanner(System.in);
        
        /*
        Can also us \ to print or \b for backspace \r for return cursor
        */
        System.out.print("The works of Wolfgang:\n\tinclude ");
        System.out.println("the following: ");
        System.out.print("\n\t\tThe Turkish March ");
        System.out.print("and Symphony No. 40 ");
        System.out.println("in G minor.");
        
        // print the letter r
        char letter;
        String name = "Herman";
        letter = name.charAt(2);
        System.out.println("The third letter in Herman is " + letter);
                
        byte x;
        /*
        Can also be used with double, Float, int, String, long, short
        */
        /*System.out.print("Enter a byte value: ");
        x = keyboard.nextByte();
        System.out.println("\tYour byte is: " + x);
        
        String value;
        System.out.println("\nenter a value: ");
        value = keyboard.next();
        System.out.println("\t" + value);
        */
        
        double result;
        result = Math.pow(4.0, 2.0);// can also use sqrt
        System.out.println("4 raised the 2nd power = " + result);
        System.out.println(Math.pow(5.0, 2.0));
                
        double y;
        int z = 10;
        y = z;   //performs a widening. int becomes a double.
        System.out.println(y);
        
        int pies = 10, people = 4; // works with int, byte, short
        double piesPerPerson;
        piesPerPerson = (double)(pies) / (people);
        System.out.println(piesPerPerson);
        
        JOptionPane.showMessageDialog(null, "Hello World");
        
        /*String firstname, lastname;
        firstname = JOptionPane.showInputDialog("Enter your name.");
        lastname = JOptionPane.showInputDialog("What is your last name.");
        JOptionPane.showMessageDialog(null,"Hello " + firstname + " " + lastname);
        
        System.exit(0);*/
        
        /*
        inputString = JOptionPane.showInputDialog("How many hours " +
                                                   "did you work this week?");
        hours = Integer.parseInt(inputString); turns int to string pg. 100
        */
        
        double number = 10.0 / 6.0;
        System.out.println(number);
        System.out.printf("This is the way %.4f\n ", number);
    }
    
}
