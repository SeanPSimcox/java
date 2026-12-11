package bankaccount;

import java.util.Scanner;

/**
 * The driver to get user inputs for how many months to calculate values for an 
 * amount at an interest rate.
 * User inputs will be taken for withdraws and deposits for the amount of months 
 * specified and print amount deposited withdrawn, interest and total balance
 * This will happen until user ends the transactions.
 * 
 * @author Shashoom
 */
public class BankAccount 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    /**scanners for 2 inputs, variables needed to collect user input, variables 
     */ 
    {    
        Scanner keyInt = new Scanner(System.in);
        Scanner keyNext = new Scanner(System.in);
        byte months;
        double balance;
        double annInt;
        double dep;
        double wit;
        String again = "yes";
        Account b1;
        //while loop to end program
        while(again.equalsIgnoreCase("yes"))
        {
        
        System.out.println("How many months would you like to know your " 
                            + "balance for? ");
        months = keyInt.nextByte();
        
        System.out.println("What is the current balance of the account? ");
        balance = keyInt.nextDouble();
        b1 = new Account(balance);

        System.out.println("What is the annual interest rate as a whole number? Ex: for 5% rate, enter 5");
        annInt = keyInt.nextDouble();
        b1.setAnnInt(annInt);
        //for loop to take inputs
        for(int counter = 0; months > counter; counter++)
        {
            System.out.println("How much did you want to deposit this month?");
            dep = keyInt.nextDouble();
            b1.deposit(dep);
            
            System.out.println("How much did you want to withdraw this month?");
            wit = keyInt.nextDouble();
            b1.withdrawl(wit);
            b1.MonthIntRate();

        }
            System.out.println(b1);//print out tostring
        //print statements to display information
        /*System.out.printf("Your total amount of deposits are %.2f\n ", b1.totalDep());
        System.out.printf("Your total amount of withdrawls are %.2f\n ", b1.totalWit());
        System.out.printf("Your total amount of interest is %.2f\n ",  b1.totalInt());
        System.out.printf("Your final balance is %.2f\n ",  b1.getBalance());*/
        System.out.println("Do you have anymore transaction? Enter: Yes if "
                    + "you would like to continue");
            again = keyNext.nextLine();
        
            
        }
    }
    
}
