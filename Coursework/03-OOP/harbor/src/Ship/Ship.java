package Ship;

import iFace.CompareYear;
/**
 *
 * @author Shashoom
 */
abstract public class Ship implements CompareYear 
{
    protected int year;
    protected String name;
    protected String description;
    
    public Ship(int year, String name, String description)
    {
        this.year = year;
        this.name = name;
        this.description = description;
    }
    
    public boolean isOlder(Object other)
    {
        Ship o = (Ship)other;
        boolean older = false;
        
        if(year < o.year)
            older = true;
        
        return older;       
    }
    
    public abstract String description();
    
    @Override
    public String toString()
    {
        return "year: " + year + "name: " + name;
    }

    /**@Override
    public String toString() {
        return "Ship{" + "year=" + year + ", name=" + name + ", description=" + description + '}';
    }*/
    
}
