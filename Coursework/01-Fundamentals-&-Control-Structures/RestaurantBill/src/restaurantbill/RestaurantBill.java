package restaurantbill;

import java.util.Scanner;

/**
 *
 * @author Shash
 */
public class RestaurantBill 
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
      *     Input BillAmount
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
        final double TaxRate = .075;
        final double TipRate = .18;
        
        double BillAmount;
        
        double TaxAmount;
        double TipAmount;
        double TotalBillAmount;
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter the amount of the bill (ex. 20.50)." + " $");
        BillAmount = keyboard.nextDouble();
        
        TaxAmount = BillAmount * TaxRate;
        TipAmount = BillAmount * TipRate;
        TotalBillAmount = BillAmount + TaxAmount + TipAmount;
        
        System.out.println("The Bill Amount = $" + BillAmount);
        System.out.println("The tax amount at 7.5% = $" + TaxAmount);
        System.out.println("The Gratuity at 18% = %" + TipAmount);
        System.out.println("The total bill amount = $" + TotalBillAmount);
        System.out.println("Thank-you for dining with us. Please come again!");
    }
    
}
