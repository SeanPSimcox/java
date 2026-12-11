package Ship.Exception;

import java.util.Scanner;

/**
 *
 * @author Shashoom
 */
public class InputDataException extends Exception
{
    private String error;
    
    public InputDataException(String error)
    {
        super(error);
    }
}