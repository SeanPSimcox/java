package MyExceptions;

/**
 *
 * @author Shashoom
 */
public class EvenNumberException extends Exception
{
    private String msg;

    public EvenNumberException() 
    {
        msg = "Input must be an even integer value, please try again!";
    }

    public EvenNumberException(String string) 
    {
         msg = string;
    }

    public String getMsg() 
    {
        return msg;
    }
    
}
