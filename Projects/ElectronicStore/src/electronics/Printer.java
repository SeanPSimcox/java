package electronics;

/**
 * Represents a printer device.
 * Inherits from the Electronics class.
 * Provides additional information about color printing capability.
 * 
 * @author Shashoom
 */
public class Printer extends Electronics
{
    private boolean colored;
    
    /**
     * Constructs a Printer object with the specified parameters.
     * 
     * @param made The manufacturer of the printer.
     * @param name The name of the printer.
     * @param price The price of the printer.
     * @param quantity The quantity  available.
     * @param color Whether the printer supports color printing(true for color,
     * false for monochrome).
     */
    public Printer(String made, String name, double price, int quantity,
            boolean color)
    {
        super(made, name, price, quantity);
        colored = color;
    }
    
    /**
     * Constructs a copy of the given Printer object.
     * 
     * @param other The Printer object to copy. 
     */
    public Printer(Printer other)
    {
        super(other.made, other.name, other.price, other.quantity);
        this.colored = other.colored;
    }
    
    /**
     * Sets whether the printer supports color printing.
     * 
     * @param color Whether the printer supports color printing (true for color,
     * false for monochrome).
     */
    public void setColor(boolean color)
    {
        colored = color;
    }

    /**
     * Retrieves whether the printer supports color printing.
     * 
     * @return true if the printer supports color printing, false otherwise.
     */
    public boolean getColor()
    {
        return colored;
    }

    /**
     * Creates a clone of the Printer object.
     * 
     * @return A new Printer object with the same properties.
     */
    @Override
    public Electronics clone() 
    {
        return new Printer(this);
    }
    
    /**
     * Provides a description of the printer
     * 
     * @return The description (always "Printer").
     */
    @Override
    public String description()
    {
        return "Printer";
    }

    /**
     * Generates a string representation of the Printer object.
     * 
     * @return A formatted string containing relevant information.
     */
    @Override
    public String toString() 
    {
        return description() + '{' + super.toString() + "Color: " + colored + '}';
    }

}
