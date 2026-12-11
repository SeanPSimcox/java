package classarray;

import java.util.Scanner;

/**
 *
 * @author Shashoom
 */
public class ArrayExample 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        final int SIZE = 10;
        String [] color = new String [SIZE];
        int howMany;
        int index = 0;
        String total;
        Scanner keyNum = new Scanner(System.in);
        Scanner keySent = new Scanner(System.in);
        
        
        System.out.print("How many colors would you like to enter: ");
        howMany = keyNum.nextInt();
        
        if (howMany <= SIZE)
        {
            while (index < howMany)
            {    
                System.out.print("Please enter color # " + (index+1) + ": ");
                color[index] = keySent.nextLine();
                index++;
            }
                
            for(index = 0; index < howMany  ; index++)
            {
                System.out.println("Color choice #" + (index + 1) + ": " + color[index] );
            }
            
        }    
        else
        {
            System.out.println("You cannot exceed 10 inputs. ");    
        }    
            
    }
}
    
