package stockcommisions;

import java.util.Scanner;
import java.text.NumberFormat;
import java.text.DecimalFormat;

/**
 *
 * @author Shash
 */
public class StockCommisions 
{
    /*
    Declare an integer NumberShares
    Declare decimal PriceShares
    Declare decimal CommRate
    Declare decimal StockTotal
    Declare decimal CommAmount
    Declare decimal TotalAmount
    
    Get amount of shares
        Display "Enter the number of shares purchased ";
        Input NumberShares
    Get price per share
        Display "Enter the price per share ";
        Input PriceShares
    Get commission amount
        Display "Enter the commission rate (ex 0.02): "
        Input CommRate
    
    Calculate StockTotal
        StockTotal = PriceShare * NumberShares
     Calculate CommAmount
        CommAmount = StockTotal * CommRate
    Calculate TotalAmount
        TotalAmount = CommAmount + StockTotal
        
    
    Display StockTotal
        Display "The TotalAmount paid for the stocks is ",StockTotal,EOL
    Display CommAmount
        Display "The amount of commission paid is ", CommAount,EOL
    Display TotalAmount
        Display "The total amount of the transition is ",TotalAmount, EOL
    */
    
    /**
     This program will calculate the total cost of stocks transaction.
     Provides the amount for the stocks, the commission amount paid.  
     */
    public static void main(String[] args) 
    { 
        int NumberShares;
        double PriceShares;
        double CommRate;
        double StockTotal;
        double CommAmount;
        double TotalAmount;
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter the number of shares purchased " );
        NumberShares = keyboard.nextInt();
        System.out.print("Enter the Price per share " );
        PriceShares = keyboard.nextDouble();
        System.out.print("Enter the commssion rate (ex 0.02): ");
        CommRate = keyboard.nextDouble();
        
        StockTotal = PriceShares * NumberShares;
        CommAmount = StockTotal * CommRate;
        TotalAmount = CommAmount + StockTotal;
        
        System.out.printf("The total amount paid for the stocks is $%.2f\n " , StockTotal);
        System.out.printf("The amount of commission paid is $%.2f\n " , CommAmount);
        System.out.printf("The total amount of the transition is $%.2f\n " , TotalAmount);
        
        NumberFormat fmtCurrency = NumberFormat.getCurrencyInstance();
        
        System.out.println("the total amount of transaction is " + fmtCurrency.format (TotalAmount));
        
        NumberFormat fmtPercent = NumberFormat.getPercentInstance( );
        System.out.println("The Percent is " + fmtPercent.format(CommRate));
        
    }
    
}
