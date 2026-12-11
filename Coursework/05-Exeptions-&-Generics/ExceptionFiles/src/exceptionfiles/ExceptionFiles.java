package exceptionfiles;

import MyExceptions.EvenNumberException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

/**
 *
 * @author Shashoom
 */
public class ExceptionFiles 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) //throws FileNotFoundException
    {
        try
        {
            File file = new File("Somefile.txt");//build.xml would run. has to read a file.
            FileReader fileReader = new FileReader(file);
            //fileReader.read();
        }
        catch(FileNotFoundException ex)
        {
            System.out.println(ex.getMessage());
        }
        
        boolean valid = false;
        
        while(!valid)
        {
            try
            {
                int value = GetInput();
                valid = true;
            }
            catch(EvenNumberException ex)
            {
                System.out.println(ex.getMessage());
                valid = false;
            }
        }
        
    }
    
    public static int GetInput() throws EvenNumberException
    {
        Scanner scan = new Scanner(System.in);
        int input;
        
        System.out.println("Enter an even integer number.");
        input = scan.nextInt();
        
        if(input%2 != 0)
            throw new EvenNumberException();
        return 0;
            
    }
    
}
