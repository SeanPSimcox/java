package expandingarrayexample;

/**
 *
 * @author Shashoom
 */
public class TestAvg 
{
    private double[]testScores;
    private int numGrades;
    private int size;
    
    public TestAvg()
    {
        testScores = new double[5];
        size = 5;
        numGrades = 0;
    }
    
    public void addGrade(double grade)
    {
        System.out.println("Inputting grade postion " + numGrades);
        testScores[numGrades] = grade;
        numGrades++;
        
        if (numGrades == size)
            expandArray();
    }
    
    private void expandArray()
    {
        int newSize = size * 2;
        double [] newScores = new double [newSize];
        
        System.out.println("Expanding array");
        
        for (int index = 0; index < numGrades; index++)
        {
            newScores[index] = testScores[index];
        }
        
        testScores = newScores;
        size = newSize;
        
    }
    
    public void printGrades()
    {
        for(int index = 0; index < numGrades; index++)
        {
            System.out.print(testScores[index] + " ");
        }
        System.out.println();
    }
}
// build a method to avg all the grades.