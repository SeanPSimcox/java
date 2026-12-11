/**
 * boolean method for bulb class
 * bulb class constructor is set to off
 * bulb uses boolean to decide if it is on/off
 * status is a return method for user input 
 * @author Shashoom
 */
// class data member
public class Bulb 
{
    private boolean status;//variable
    
    public Bulb()//constructor
    {
        status = false;
    }
    
    public void on()//method
    {
        status = true;
    }
    
    public void off()//method
    {
        status = false;
    }
    
    public boolean status()//method
    {
        return status;
    }
}
