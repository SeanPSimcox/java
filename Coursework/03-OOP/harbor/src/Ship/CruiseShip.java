package Ship;

/**
 *
 * @author Shashoom
 */
public class CruiseShip extends Ship
{
    private int numberOfPassengers;
    
    public CruiseShip(int year, String name, int numPassengers, String description)
    {
        super(year, name, description);
        
        this.numberOfPassengers = numPassengers;
    }
    
    @Override
    public String description()
    {   
        return description;
    }

    @Override
    public String toString() 
    {
        return "CruiseShip{" + "numberOfPassengers=" + numberOfPassengers + "Name=" + name +'}';
    }

    
}
