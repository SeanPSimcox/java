package GeoShapes;
import java.text.DecimalFormat;
/**
 * Represents a circle with a specified radius, color, and fill status.
 * This class extends the GeometricObject class.
 * 
 * @author Shashoom
 */
public class Circle extends GeometricObject
{
    private double radius;
    
    /**
     * Constructs a circle with the given radius, color, and fill status.
     * 
     * @param radius The radius of the circle.
     * @param color The color of the circle.
     * @param filled Whether the circle is filled (true) or not (false).
     */
    public Circle(double radius, String color, boolean filled)
    {
        super (color, filled);
        this.radius = radius;
    }

    /**
     * Gets the radius of the circle.
     * 
     * @return The radius.
     */
    public double getRadius() 
    {
        return radius;
    }

    /**
     * Sets the radius of the circle.
     * 
     * @param radius
     */
    public void setRadius(double radius) 
    {
        this.radius = radius;
    }
    
    /**
     * Calculates the area of the circle.
     * 
     * @return The area.
     */
    public double calcArea()
    {
        return Math.PI * Math.pow(radius, 2.0);
    }
    
    /**
     * Calculates the diameter of the circle.
     * 
     * @return The diameter.
     */
    public double calcDiameter()
    {
        return 2.0 * radius;
    }
    
    /**
     * Calculates the perimeter (circumference) of the circle.
     * 
     * @return The perimeter.
     */
    public double calcPerimeter()
    {
        return 2.0 * Math.PI * radius; 
    }
    
    /**
     * Returns a formatted string representation of the circle.
     * 
     * @return A string containing color, radius, area, diameter, and perimeter 
     * information.
     */

    @Override
    public String toString() 
    {
        DecimalFormat fmt = new DecimalFormat("#.00");
        return super.toString() + "\n"
                + " Radius = " + fmt.format(radius)
                + ", Area = " + fmt.format(calcArea())
                + ", Diameter = " + fmt.format(calcDiameter())
                + ", Perimeter = " + fmt.format(calcPerimeter());
    }
 
}
