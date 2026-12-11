
package ifexample;

import java.util.Scanner;

/**
 *
 * @author Shash
 */
public class IFexample {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        int value;
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter a value ");
        value = keyboard.nextInt();
        
        if(value == 10)
        {
            
            System.out.println("Hello World");
            System.out.print("Enter a value ");
            value = keyboard.nextInt();
            if(value ==(9));
                    
            
            
        }
        else
        {
            System.out.println("Goddbye World");
        }
        
        System.out.println("End of Program");
    }
    
}
