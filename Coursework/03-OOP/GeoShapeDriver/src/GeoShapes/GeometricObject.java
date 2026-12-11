package GeoShapes;

/**
 * Represents a geometric object with color and fill properties.
 * This class serves as a base class for other geometric shapes.
 * 
 * @author Shashoom
 */
public class GeometricObject 
{
    protected String color;
    protected boolean filled;
    /**
     * Constructs a geometric object with the specified color and fill status.
     * 
     * @param color
     * @param filled 
     */
    public GeometricObject(String color, boolean filled)
    {
        this.color = color;
        this.filled = filled;
    }
    
    /**
     * Gets the color of the geometric object.
     * 
     * @return The color.
     */
    public String getColor() 
    {
        return color;
    }
    
    /**
     * Sets the color of the geometric object.
     *
     * @param color The new color.
     */
    public void setColor(String color) 
    {
        this.color = color;
    }

    /**
     * Checks if the geometric object is filled.
     * 
     * @return True if filled, false otherwise.
     */
    public boolean isFilled()
    {
        return filled;
    }
        
    /**
     * Sets the fill status of the geometric object.
     * 
     * @param filled Whether the geometric object should be filled (true) or not (false).
     */
    public void setFilled(boolean filled) 
    {
        this.filled = filled;
    }

    /**
     * Checks if the geometric object is filled.
     * 
     * @return True if filled, false otherwise.
     */
    public String getFilled()
    {
        if(filled)
        { 
            return "filled";
        }
        else
        {
            return "not filled";
        }
    }
            
    /**
     * Returns a string representation of the geometric object.
     * 
     * @return A formatted string containing color and fill information.
     */
    @Override
    public String toString() 
    {
        return "\t{" + "Color = " + color + ", Filled = " + getFilled () + '}';
    }
    

}
