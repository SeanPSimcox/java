package Animals;

/**
 *
 * @author Shashoom
 */
public class Owl extends Animal
{
    private float flightSpeed;
    
    public Owl(float flightSpeed,String name, int age)
    {
        super(name,age);
        
        this.flightSpeed = flightSpeed;
        System.out.println("Owl Constructor");
    }

    public float getFlightSpeed() 
    {
        return flightSpeed;
    }

    public void setFlightSpeed(float flightSpeed) 
    {
        this.flightSpeed = flightSpeed;

    }
    
    public String toString()
    {
        String info;
        info = "This owl's name is " + name + ". They are " + age + 
                " years old and their flight speed is " + flightSpeed;
        
        return info;
    }
}
