package electronics;

/**
 * Represents a computer device.
 * Inherits from the Electronics class.
 * Provides additional information about the number of CPU cores.
 * 
 * @author Shashoom
 */
public class Computer extends Electronics 
{
    private int numOfCores;
    
    /**
     * Constructs a Computer object with the specified parameters.
     * 
     * @param made The manufacturer of the computer.
     * @param name The name of the computer.
     * @param price The price of the computer.
     * @param quantity The quantity available.
     * @param numOfCores The number of CPU cores in the computer.
     */
    public Computer(String made, String name, double price, int quantity,
            int numOfCores)
    {
        super(made, name, price, quantity);
        this.numOfCores = numOfCores;

    }
    
    /**
     * Constructs a copy of the given Computer object.
     * 
     * @param other The Computer object to copy.
     */
    public Computer(Computer other)
    {
        super(other.made, other.name, other.price, other.quantity);
        this.numOfCores = other.numOfCores;
    }

    /**
     * Retrieves the number of CPU cores in the computer.
     * 
     * @return The number of CPU cores.
     */
    public int getNumOfCores() 
    {
        return numOfCores;
    }

    /**
     * Sets the number of CPU cores in the computer.
     * 
     * @param numOfCores The number of CPU cores to set.
     */
    public void setNumOfCores(int numOfCores) 
    {
        this.numOfCores = numOfCores;
    }
    
    /**
     * Creates a clone of the Computer object.
     * 
     * @return A new Computer object with the same properties.
     */
    @Override
    public Electronics clone() 
    {
        return new Computer(this);
    }
    
    /**
     * Provides a description of the computer.
     * 
     * @return The description (always "Computer").
     */
    @Override
    public String description()
    {
        return "Computer";
    }

    /**
     * Generates a string representation of the Computer object.
     * 
     * @return A formatted string containing relevant information.
     */
    @Override
    public String toString() 
    {
        return description() + '{' + super.toString() + "Number of cores: " + numOfCores + '}';
    }
      
}
