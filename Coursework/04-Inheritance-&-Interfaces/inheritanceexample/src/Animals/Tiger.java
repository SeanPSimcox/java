package Animals;

/**
 *
 * @author Shashoom
 */
public class Tiger extends Animal
{
    String stripePattern;
    double clawLength;

    public Tiger(String name, int age,String stripePattern, double clawLength) 
    {
        super(name, age);
        this.stripePattern = stripePattern;
        this.clawLength = clawLength;
        System.out.println("Tiger Constructor called");
    }

    public String getStripePattern() 
    {
        return stripePattern;
    }

    public void setStripePattern(String stripePattern) 
    {
        this.stripePattern = stripePattern;
    }

    public double getClawLength() 
    {
        return clawLength;
    }

    public void setClawLength(double clawLength) 
    {
        this.clawLength = clawLength;
    }
    
    public String toString()
    {
        String info;
        info = "This tiger's name is " + name + " and they are " + age + 
                " years old. Their stripes pattern is " + stripePattern +
                " and its claws are " + clawLength + "inches long.";
        
        return info;
    }
}
