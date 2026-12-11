package gradesloop;

import java.util.Scanner;

/**
 *
 * @author Shashoom
 */
public class GradesLoop 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        int numGrades;
        int counter;
        int grade;
        int total = 0;
        int rangeCounter = 0;
        double avg;
        Scanner scanInt = new Scanner(System.in);
        
        System.out.println("How many grades do you want to enter? ");
        numGrades = scanInt.nextInt();
        
        for (counter = 1;counter <= numGrades;counter++ )
        {
            System.out.println("Enter a grade");
            grade = scanInt.nextInt();
            if(grade >= 65)
            {
                rangeCounter++;
                total += grade;
            }
        }
        if(rangeCounter > 0)
        {
            avg = (double)total / rangeCounter;
        }
        else
        {
            avg = 0.0;
        }
        
        System.out.println("There were " + rangeCounter + "passing grades.");
        System.out.println("And the average passing grade was " + avg);
    }
    
}
