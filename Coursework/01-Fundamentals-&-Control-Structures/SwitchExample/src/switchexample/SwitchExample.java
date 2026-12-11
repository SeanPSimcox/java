package switchexample;

import java.util.Scanner;

/**
 *
 * @author Shash
 */
public class SwitchExample 
{
    private static Scanner keyboard = new Scanner(System.in);
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        
        int choice;
        double area;
        double radius;
        int counter = 0;
        int numberLoops = 0;
        
        System.out.print("How many calculations do you wanna do: " );
        numberLoops = keyboard.nextInt();
        
        while(counter < numberLoops)
        {
            
            System.out.println("1 - Area Circle");
            System.out.println("2 - Area Rectangle");
            System.out.println("3 -Area of Square");
        
            System.out.println("Enter your choice: ");
            choice = keyboard.nextInt();
        
            switch(choice)
            {
         
                case 1:
                    System.out.print("Enter the radius: ");
                    radius = keyboard.nextDouble();
                    area = Math.PI * (radius *radius);
                    System.out.println("Area of the circle is " + area);
                    break;
                    //calculate are of circle
                
                case 2: 
                    area = CalculateRectangleArea();
                    System.out.println("Area of the rectangle is " + area);
                    //calculare are of rectangle
                    break;
                case 3:
                    //calculare are of square
                    break;
                default:
                    System.out.println("In valid menu choice");
                
            }//end of the switch
            counter++;
        }//end of while loop
     
    }//end of main
    
public static double CalculateRectangleArea()
{
    double length, width;
    double area;
    
        System.out.print("Enter the length: ");
        length = keyboard.nextDouble();
        System.out.print("Enter the width: ");
        width = keyboard.nextDouble();
    
        area = length * width;
                
        return area;

    }
    
}
