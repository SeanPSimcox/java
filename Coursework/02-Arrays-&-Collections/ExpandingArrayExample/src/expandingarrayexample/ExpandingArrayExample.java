package expandingarrayexample;

/**
 *
 * @author Shashoom
 */
public class ExpandingArrayExample 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        TestAvg quizzes = new TestAvg();
        
        quizzes.addGrade(100);
        quizzes.addGrade(95);
        quizzes.addGrade(95);
        quizzes.addGrade(90);
        quizzes.addGrade(100);
        quizzes.printGrades();
    }
    
}
