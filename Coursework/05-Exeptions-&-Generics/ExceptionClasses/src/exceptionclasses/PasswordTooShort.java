package exceptionclasses;

/**
 * 'PasswordTooShort' class represents a custom exception that is thrown when a 
 * string does not contain any digits.
 * 
 * @author Shashoom
 */
public class PasswordTooShort extends Exception 
{
    /**
     * Constructs a new 'PasswordTooShort' exception with the specified error 
     * message.
     * 
     * @param msg The error message associated with the specified error message.
     */
    public PasswordTooShort(String msg)
    {
        super(msg);
    }
}
