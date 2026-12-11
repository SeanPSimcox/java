package inventory;

import electronics.Electronics;
import java.util.LinkedList;

/**
 * Represents an inventory management system for electronic items.
 * Allows adding, deleting, and querying items in the inventory.
 * Uses a linked list to store the items.
 * Note: the 'isEqual' method in the 'Electronics' class is used for item quality.
 * Ensure that the 'isEqual' method is correctly implemented.
 * 
 * @author Shashoom
 */
public class Inventory 
{
    private LinkedList<Electronics> inventoryList = new LinkedList();
    
    /**
     * Adds an electronic item to the inventory list if it's not already present.
     * 
     * @param item The electronic item to add.
     */
    public void addItem(Electronics item)
    {
        if(inventoryList.indexOf(item) == -1)
        {
            inventoryList.add(item);
        }        
    }
    
    /**
     * Deletes an electronic item from the inventory list based on equality.
     * 
     * @param item The electronic item to delete.
     */
    public void deleteItem(Electronics item)
    {
        
        for(Electronics inventoryItem : inventoryList)
        {
            if(inventoryItem.isEqual(item))
            {
                inventoryList.remove(inventoryItem);
            }
        }
    }
    
    /**
     * Prints a formatted list of all items in the inventory.
     */ 
    public void printAllItems()
    {
        for(int i = 0; i < inventoryList.size(); i++)
        {
            System.out.println(i + 1 + ") " + inventoryList.get(i).toString());
        }
    }

    /**
     * Retrieves the quantity of a specific electronic item.
     * 
     * @param item The electronic item to query.
     * 
     * @return The quantity of the item in stock.
     */
    public int getQuanity(Electronics item) 
    {
        for(Electronics inventory : inventoryList)
        {
            if(inventory == item)
                return inventory.getQuantity();
        }
        return 0;
    }

    /**
     * Retrieves an electronic item from the inventory list based on its index.
     * 
     * @param index The index of the item.
     * 
     * @return The electronic item at the specified index.
     */
    public Electronics getItem(int index) 
    {
        return inventoryList.get(index);
    }
}
