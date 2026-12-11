package Ship;

/**
 *
 * @author Shashoom
 */
public class CargoShip extends Ship
{
    private double weight;
    
    public CargoShip(int year, String name, double weight, String description)
    {
        super(year, name, description);
        this.weight = weight; 
    }
    
    @Override
    public String description()
    {
        return description;
    }

    @Override
    public String toString() 
    {
        return "CargoShip{" + "weight=" + weight + '}';
    }
}