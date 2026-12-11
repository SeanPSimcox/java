package electronics;

import iface.Comparing;

/**
 * Represents an electronic device.
 * This is an abstract class that provides common properties and methods for 
 * electronic devices.
 * Subclasses should extend this class to represent specified types of
 * electronic devices.
 * 
 * @author Shashoom
 */
public abstract class Electronics implements Comparing<Electronics>
{
    protected String made;
    protected String name;
    protected double price;
    protected int quantity;
    
    /**
     * Constructs an Electronics object with the specified parameters.
     * 
     * @param made The manufacturer of the electronic device.
     * @param name The name of the electronic device.
     * @param price The price of the electronic device.
     * @param quantity The quantity available in stock.
     */
    public Electronics(String made, String name, double price, int quantity)
    {
        this.made = made;
        this.name = name;
        this.price = price;
        this.quantity = quantity; 
    }

    /**
     * Retrieves the quantity of the electronic device available in stock.
     * 
     * @return The quantity.
     */
    public int getQuantity() 
    {
        return quantity;
    }

    /**
     * Sets the quantity of the electronic device available in stock.
     * 
     * @param quantity The quantity to set.
     */
    public void setQuantity(int quantity) 
    {
        this.quantity = quantity;
    }
    
    /**
     * Retrieves the manufacturer of the electronic device.
     * 
     * @return The manufacturer.
     */
    public String getMade() 
    {
        return made;
    }

    /**
     * Sets the manufacturer of the electronic device.
     * 
     * @param made The manufacturer to set.
     */
    public void setMade(String made) 
    {
        this.made = made;
    }

    /**
     * Retrieves the name of the electronic device.
     * 
     * @return The name.
     */
    public String getName() 
    {
        return name;
    }

    /**
     * Sets the name of the electronic device.
     * 
     * @param name The name to set.
     */
    public void setName(String name) 
    {
        this.name = name;
    }

    /**
     * Retrieves the price of the electronic device.
     * 
     * @return The price.
     */
    public double getPrice() 
    {
        return price;
    }

    /**
     * Sets the Price of the electronic device.
     * 
     * @param price The price to set.
     */
    public void setPrice(double price) 
    {
        this.price = price;
    }

    /**
     * Provides a description of the electronic device.
     * Subclasses should override this method to provide specific descriptions.
     * 
     * @return The description. 
     */
    public abstract String description();

    /**
     * Generates a string representation of the electronic device.
     * 
     * @return A formatted string containing relevant information.
     */
    @Override
    public String toString() {
        return made + ", " + name + ", $" + price + ", In stock: " + quantity + ", ";
    }
    
    /**
     * Checks whether this electronic device is equal to another electronic device
     * Two electronic devices are considered equal if the have the same class,
     * manufacturer, and name.
     * 
     * @param other The other electronic device to compare with.
     * 
     * @return true if the devices are equal, false otherwise. 
     */
    @Override
    public boolean isEqual(Electronics other) 
    {
        return this.getClass() == other.getClass()&&
                this.made.equals(other.made)&&
                this.name.equals(other.name);
    }
    
    /**
     * Creates a clone of the electronic device.
     * Subclasses should override this method to provide specific cloning behavior.
     * 
     * @return A new electronic device object with the same properties.
     */
    @Override
    public abstract Electronics clone();
}
