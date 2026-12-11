package shapes;

/**
 *
 * @author Shashoom
 */
public class Rectangle 
{
    private int length;
    private int width;
    
    public Rectangle()
    {
        length = width = 0;
    }
    
    public void setLength(int length)
    {
        this.length = length;
    }
    
    public void setWidth(int width)
    {
        this.width = width;
    }
    
    public int CalcArea()
    {
        return length * width;
    }
    
    public int CalcPerimiter()
    {
        return 2 * length + 2 * width;
    }
}
