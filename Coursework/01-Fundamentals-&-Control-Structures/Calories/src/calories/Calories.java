package calories;

import java. util.Scanner;

/**
 *
 * @author Shash
 */
public class Calories {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        final int TOTAL_COOKIES = 40;
        final int TOTAL_SERVINGS = 10;
        final int CAL_PER_SER = 300;
        
        double CalPerCookie;
        double TotalCalories;
        int amountCookies;
        int CookiesPerServing;
        Scanner keyboard = new Scanner(System.in);
        
        CookiesPerServing = TOTAL_COOKIES/TOTAL_SERVINGS;
        CalPerCookie = CAL_PER_SER/(double)CookiesPerServing;
        
        System.out.print("How many cookies did you eat? ");
        amountCookies = keyboard.nextInt();
        
        TotalCalories = CalPerCookie * amountCookies;
        
        System.out.print("Your total calories are " +
                TotalCalories + " for " + amountCookies +
                " cookies ya fatty!.");
    }
    
}
