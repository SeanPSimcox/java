package warehousedistributor;

/**
 *
 * @author Shash
 */
public class WarehouseDistributor 
{

    /**
     * @param args create an object of class retail items.
     */
    public static void main(String[] args) 
    {
        RetailItem item1 = new RetailItem ("1","Hammer",12,25.99);
        RetailItem item2 = new RetailItem ("2","Circular Saw",40,89.99);
        RetailItem item3 = new RetailItem ("3","Drill",25,75.99);
        
        // Print out initialized retail item data. 
        System.out.printf("%5s %-15s %-20s %-11s\n", "Item","Description", "Units on Hand", "Price");
        item1.displayItem();
        item2.displayItem();
        item3.displayItem();
    }
    
    
    
}
