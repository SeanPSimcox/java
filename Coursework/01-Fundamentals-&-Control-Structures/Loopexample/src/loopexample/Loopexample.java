package loopexample;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Shash
 */
public class Loopexample {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        Random generator = new Random();
        Scanner keyboard = new Scanner(System.in);
        int value;
        int counter =0;//counter =100
        
        while(counter < 100)//counter > 0
        {
        value = generator.nextInt(6)+1;
        
        System.out.println("Value is " + value);
        counter++;//counter--
        
        }
        value = generator.nextInt(Integer.MAX_VALUE)-Integer.MIN_VALUE;
        System.out.println("Value is " + value);
        double dValue = generator.nextDouble();
        System.out.println("dValue is " + dValue);
        
        counter = 0;
        while(counter < 3)
        {
            System.out.println("Value is " + value);
            value = keyboard.nextInt();
            System.out.println("Value is " + value);
            counter++;
        }
    }
    
}
