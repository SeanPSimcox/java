package finalexam;
import Publications.*;
/**
 *Imports from Publications to create an array using Textbook class as textBookShelf 
 * and an array using Novel class as novelBookShelf as private variables.
 * A method to populate the array.
 * Two for loops to print out the contents of the array using the toString.
 * @author Shashoom
 */
public class FinalExam 
{
        private static Textbook textBookShelf [] = new Textbook[3];
        private static Novel novelBookShelf [] = new Novel[3];
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        Textbook[] textBookShelf = {new Textbook(12,"Calculus",743),
                                    new Textbook(11, "Physics", 682), 
                                    new Textbook(500, "Java",3000)};
        
        Novel[] novelBookShelf = {new Novel("Fantasy", "Peter Pan", 68),
                                  new Novel("Fantasy", "Star wars",957),
                                  new Novel("Fantasy","Dragonball Z", 958)};
        
        for (Textbook textbook : textBookShelf)
        {
            System.out.println(textbook.toString());
        }
        
        for (Novel novel : novelBookShelf)
        {
            System.out.println(novel.toString());
        }

    }
    
}
