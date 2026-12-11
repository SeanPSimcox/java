package GeoShapes;
import java.text.DecimalFormat;
/**
 * Represents a rectangle with specified width, length, color, and fill status.
 * This class extends the GeometricObject class.
 * 
 * @author Shashoom
 */
public class Rectangle extends GeometricObject
{
    private double width;
    private double length;
    
    /**
     * Constructs a rectangle with the given width, length, color, and fill status.
     * 
     * @param width The width of the rectangle.
     * @param length The length of the rectangle.
     * @param color The color of the rectangle.
     * @param filled Whether the rectangle is filled (true) or not (false).
     */
    public Rectangle(double width, double length, String color, boolean filled)
    {
        super (color, filled);
        this.width = width;
        this.length = length;
    }

    /**
     * Gets the width of the rectangle.
     * 
     * @return
     */
    public double getWidth() 
    {
        return width;
    }

    /**
     * Sets the width of the rectangle.
     * 
     * @param width
     */
    public void setWidth(double width) 
    {
        this.width = width;
    }

    /**
     * Gets the length of the rectangle.
     * 
     * @return
     */
    public double getLength() 
    {
        return length;
    }

    /**
     * Sets the length of the rectangle.
     * 
     * @param length The new length.
     */
    public void setLength(double length) 
    {
        this.length = length;
    }
    
    /**
     * Calculates the area of the rectangle.
     * 
     * @return
     */
    public double calcArea()
    {
        return length * width;
    }
    
    /**
     * Calculates the perimeter of the rectangle.
     * 
     * @return
     */
    public double calcPerimeter()
    {
        return 2 * (length + width);
    }
    
    /**
     * Returns a formatted string representation of the rectangle.
     * 
     * @return A string containing color, width, length, area and perimeter info.
     */

    @Override
    public String toString() 
    {
        DecimalFormat fmt = new DecimalFormat("#.00");
        return super.toString() + "\n" + "Width = " + width + 
                ", Length = " + fmt.format(length) 
                + ", Area = " + fmt.format(calcArea())
                + ", Perimeter = " + fmt.format(calcPerimeter()) 
                + '}';
    }
    
    
}
