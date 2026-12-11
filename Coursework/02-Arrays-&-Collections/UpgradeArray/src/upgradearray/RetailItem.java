package upgradearray;

/*
 * This class defines a Retail item. The item has an item number, description, units
 * on hand, and price.
 * 
 */

/**
 *
 * @author Shash
 */
// Retail item class definition
public class RetailItem 
{
    
    private String Description;
    private int UnitsOnHand;
    private double Price;
    
    public RetailItem( String Description, int UnitsOnHand, double Price)
    {
        
        this.Description = Description;
        this.UnitsOnHand = UnitsOnHand;
        this.Price = Price;
        
    } 
    public RetailItem()
    {
        
    }

    /**
     * Sets Item number.  
     * @return
     */
   
    /**
     * Sets descriptive name of item.
     * @return
     */
    public String getDescription() //
    {
        return Description;
    }

    public void setDescription(String Desription) 
    {
        this.Description = Desription;
    }

    /**
     * Sets how many items are in stock. 
     * @return
     */
    public int getUnitsOnHand() //
    {
        return UnitsOnHand;
    }

    public void setUnitsOnHand(int UnitsOnHand) 
    {
        this.UnitsOnHand = UnitsOnHand;
    }

    /**
     * Sets price of item.
     * @return
     */
    public double getPrice() //
    {
        return Price;
    }

    public void setPrice(double Price) 
    {
        this.Price = Price;
    }
    
    /**
     *Columns for printed retail item class.
     */
    public void DisplayItem() 
    {
        System.out.printf("%5s %-20d %-8.2f\n",getDescription(), getUnitsOnHand(), getPrice());
    }

}