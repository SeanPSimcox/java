package electronics;

/**
 * Represents a mobile device.
 * Inherits from the Electronic class.
 * Provides additional information about mobile plans.
 * 
 * @author Shashoom
 */
public class Mobile extends Electronics
{
    private String plan;
    
    /**
     * Constructs a Mobile object with the specified parameters.
     * 
     * @param made The manufacturer of the mobile device. 
     * @param name The name of the mobile device.
     * @param price The price of the mobile device.
     * @param quantity The quantity available.
     * @param plan The mobile plan associated with the device.
     */
    public Mobile(String made, String name, double price, int quantity, String plan)
    {
        super(made, name, price, quantity);
        this.plan = plan;
    }
    
    /**
     * Constructs a copy of the given Mobile object.
     * 
     * @param other The Mobile object to copy.
     */
    public Mobile(Mobile other)
    {
        super(other.made, other.name, other.price, other.quantity);
        this.plan = other.plan;
    }
    
    /**
     * Sets the mobile plan associated with the device.
     * 
     * @param plan The mobile to set.
     */
    public void setPlan(String plan)
    {
        this.plan = plan;
    }
            
    /**
     * Retrieves the mobile plan associated with the device.
     * 
     * @return The mobile plan.
     */
    public String getPlan()
    {
        return plan;
    }
    
    /**
     * Creates a clone of the Mobile object.
     * 
     * @return A new Mobile object with the same properties.
     */
    @Override
    public Electronics clone() 
    {
        return new Mobile(this);
    }
    
    /**
     * Provides a description of the mobile device.
     * 
     * @return The description (always "Mobile".
     */
    @Override
    public String description()
    {
        return "Mobile";
    }

    /**
     * Generates a string representation of the Mobile object.
     * 
     * @return A  formatted string containing relevant information.
     */
    @Override
    public String toString() 
    {
        return description() + '{' + super.toString() + "Plan: " + plan + '}';
    }
    
}
