package MyExceptions;

/**
 *
 * @author Shashoom
 */
public class TitleDuplicate extends RuntimeException
{
    private String msg;
    
    public TitleDuplicate(String msg)
    {
        this.msg = msg;
    }
    
    public String getMessage()
    {
        return msg;
    }
}
