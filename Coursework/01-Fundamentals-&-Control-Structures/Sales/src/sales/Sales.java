package sales;

import java.util.Scanner;

/**
 *
 * @author Shash
 */
public class Sales {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        double percentageEast = 0.65;
        double TotalSales = 8300000;
        double salesEast;
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter percentage of east coast (ex 0.65 for 65%) ");
        percentageEast = keyboard.nextDouble();
        
        System.out.print("Enter the total sales of the company ");
        TotalSales = keyboard.nextDouble();
        
        salesEast = TotalSales * percentageEast;
        
        System.out.println("East coast sales out of the total sales of "
            + TotalSales + " is " + salesEast);
    }
    
}
