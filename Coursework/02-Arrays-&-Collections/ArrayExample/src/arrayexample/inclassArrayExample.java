package arrayexample;

import java.util.Scanner;

/**
 *
 * @author Shashoom
 */
public class inclassArrayExample {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        final int SIZE = 10;                          //size of the array
        int howMany;                                   //number of quiz grades User wants to enter
     // int [ ] quizGrades = new int [SIZE];         //Reserve memory locations to store quiz grades
        int index = 0;
        Scanner scan = new Scanner(System.in);
 
        System.out.print ( "How many quiz grades will you be entering:  ");
        howMany = scan.nextInt();
        int [ ] quizGrades = new int [howMany];
        
        System.out.println("Length is " + quizGrades.length);
        /*if (howMany <= SIZE)
        {
        Get quiz grades from User
            /*while (index < howMany)
            {
                System.out.print( "Please Enter Quiz # " + (index + 1) + " grade:  ");
                quizGrades [index] = scan.nextInt ( );
                index++;// controls the index counter in order
            }//end while*/
            
            int total = 0;
            for(index = 0; index < quizGrades.length; index++)//quiGrades.length = howMany
            {
                System.out.println("Quiz #1" + (index + 1) + " : " + quizGrades[index]);
                total += quizGrades[index];
            }
                System.out.println("Total is " + total);
        }//end if
            /*else
            {
                System.out.print ( "You can not exceed 10 quiz grades.");
            }//end else*/
    }
    
//}
