package inheritanceexample;

import Animals.*;//* means all of it.
/**
 *
 * @author Shashoom
 */
public class Zoo 
{
    Owl hooty;
    Tiger tigger;
    
    public Zoo(Owl o, Tiger t)
    {
        hooty = o;
        tigger = t;
    }
    
    public String toString()
    {
        String info;
        info = "This zoo has the following animals:\n" + hooty.toString() + "\n"
                + tigger.toString();
        
        return info;
    }
}
