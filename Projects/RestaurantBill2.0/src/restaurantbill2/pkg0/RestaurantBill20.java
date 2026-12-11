package restaurantbill2.pkg0;

import java.util.Scanner;

/**
 *
 * @author Shash
 */
public class RestaurantBill20 
{
    /**
      * Declare decimal TaxRate at 7.5 percent
      * Declare decimal TaxAmount of BillAmount
      * Declare decimal TipRate at .18
      * Declare decimal TipAmount of BillAmount
      * Declare decimal TotalBillAmount
      * 
      * Get amount of bill 
      *     Display "Enter amount of bill (ex 10.50) : "; 
      *      Input BillAmount
      * 
      * Calculate the TaxAmount
      *     TaxAmount = BillAmount * TaxRate
      * Calculate the TipAmount
      *     TipAmount = BillAmount * TipRate
      * Calculate TotalBillAmount
      *     TotalBillAmount = BillAmount + TaxAmount + TipAmount
      * 
      * Display BillAmount
      *     Display "The BillAmount is the amount paid for the bill before taxes and tip." EOL
      * Display TaxAmount
      *     Display "The TaxAmount of the bill is ," TaxAmount; EOL
      * Display TipAmount 
      *     Display "The TipAmount of the bill is ," TipAmount; EOL
      * Display TotalBillAmount
      *     Display "The TotalBillAmount is ," TotalBillAmount; EOL
      */ 
    public static void main(String[] args) 
    
    {
      //Decalared Variables
        final double TAXRATE = .075;
        final double TIPRATE = .18;
        
        double BillAmount;
        
        double TaxAmount;
        double TipAmount;
        double TotalBillAmount;
        Scanner keyboard = new Scanner(System.in);
        
      //User Input  
        System.out.print("Enter the amount of the bill (ex. $20.50)." + " $");
        BillAmount = keyboard.nextDouble();
        
      //Calculations
        TaxAmount = BillAmount * TAXRATE;
        TipAmount = BillAmount * TIPRATE;
        TotalBillAmount = BillAmount + TaxAmount + TipAmount;
        
      //Print Calculations
        System.out.printf("The bill amount = $%.2f \n", BillAmount);
        System.out.printf("The tax amount at 7.5%% = $%.2f \n", TaxAmount);
        System.out.printf("The gratuity at 18%% = $%.2f \n", TipAmount);
        System.out.printf("The total bill amount = $%.2f \n", TotalBillAmount);
    }
    
}
