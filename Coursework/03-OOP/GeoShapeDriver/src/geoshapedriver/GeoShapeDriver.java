package geoshapedriver;
import GeoShapes.*;
/**
 * A driver class to demonstrate the usage of geometric shapes.
 * Creates instances of Circle and Rectangle and prints their details.
 * 
 * @author Shashoom
 */
public class GeoShapeDriver 
{
     /**
     * The main method where execution begins.
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        // Create a Circle instance
        Circle circle = new Circle(3.0, "red", true);
        System.out.println("My circle:\n" + circle);
        
        // Create a Rectangle instance
        Rectangle rectangle = new Rectangle(4.0, 7.0, "blue",
                false );
        System.out.println("My rectangle:\n" + rectangle);
        
        // Modify circle properties
        circle.setRadius(7);
        circle.setColor("orange"); 
        circle.setFilled(true);
        System.out.println("My circle:\n" + circle);
        
        // Modify rectangle properties
        rectangle.setWidth(5.0);
        rectangle.setLength(8.0);
        rectangle.setColor("purple");
        rectangle.setFilled(true);
        System.out.println("My rectangle:\n" + rectangle);
    }
    
}
