package bankaccount;

import java.text.NumberFormat;

/**
 * Account class to calculate the amount deposited, withdrawn, and apply interest
 * as well as keep track of interest.
 * @author Shashoom
 */
public class Account 
{
    private double balance;
    private double annInt;
    private double totalInt;
    private double totalWit;
    private double totalDep;
    /**
     * Constructor holding variables of an account
     * @param balance 
     */
    public Account(double balance)
    {
        totalInt = 0;
        totalWit = 0;
        totalDep = 0;
        this.balance = balance;
    }
    //method to return the balance
    public double getBalance()
    {
        return balance;
    }
    //method to return annual interest
    public void setAnnInt(double annInt)
    {
        this.annInt = annInt;
    }
    //method to return the amount deposited from the balance
    public void deposit(double deposit)
    {
        balance = balance + deposit;
        totalDep  += deposit;
    }
    //method to return the total deposited
    public double totalDep()
    {
        return totalDep;
    }
    //method to return the amount withdrawn from the balance
    public void withdrawl(double withdrawl)
    {
        balance = balance - withdrawl;
        totalWit += withdrawl;
    }
    //method to return the total amount withdrawn
    public double totalWit()
    {
        return totalWit;
    }
    //method that holds variables to calculate the monthly interest rate
    public void MonthIntRate()
    {
        double monthIntRate;
        double interest;
        interest = 0;
        
        monthIntRate = (annInt/100) / 12;
        interest = (monthIntRate * balance);
        balance += interest; 
        totalInt += interest;
    }    
    //method to return the total interest    
    public double totalInt()
    {
        return totalInt;
    }
    
    @Override//added tostring for print option
    public String toString()
    {
        NumberFormat fmtCurrency = NumberFormat.getCurrencyInstance ();
        String info;
        info = "Your total amount of deposits are " + fmtCurrency.format(totalDep) +
                "\nYour total amount of withdrawls are" + fmtCurrency.format(totalWit)
                + "\nYour total amount of interest is" + fmtCurrency.format(totalInt)
                + "\nYour final balance is" + fmtCurrency.format(balance);
        return info;
    }
    
        
}
    

