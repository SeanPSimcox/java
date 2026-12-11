package shapes;

/**
 *
 * @author Shashoom
 */
public class Circle 
{
    private int radius;
    
    public Circle()
    {
        radius = 0;
    }
    
    public void setRadius(int radius)
    {
        this.radius = radius;
    }
    
    public int CalcArea()
    {
        return (int)(Math.PI * radius *radius);
    }
    
    public int CalcPerimeter()
    {
        return (int)(2 * Math.PI * radius);
    }
}
