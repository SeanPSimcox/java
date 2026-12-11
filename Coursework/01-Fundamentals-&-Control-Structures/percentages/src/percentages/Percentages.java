package percentages;

import java.util.Scanner;
/**
 *
 * @author Shash
 */
public class Percentages {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        int TotalMale;
        int TotalFemale;
        int TotalClassSize;
        Double percentMale;
        Double percentFemale;
        Scanner keyboard = new Scanner (System.in);
        
        System.out.print("How many Males are in the classroom? ");
        TotalMale = keyboard.nextInt();
        System.out.print("How many Females are in the classroom? ");
        TotalFemale = keyboard.nextInt ();
        
        TotalClassSize = TotalMale + TotalFemale;
        percentMale = (double) TotalMale / TotalClassSize;
        percentFemale = (double) TotalFemale / TotalClassSize;
        
        System.out.println(" Male Percentage in the class is " + percentMale*100 + "%");
        System.out.println(" Female Percentage in the class is " + percentFemale*100 + "%");
    }
    
}
