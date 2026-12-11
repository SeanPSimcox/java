package electronicstore;

import electronics.Electronics;
import exception.InvalidDataException;
import inventory.Inventory;
import java.util.LinkedList;

/**
 * Represents a Cash Register for an electronic store.
 * Manages inventory, purchase, and pricing.
 * 
 * @author Shashoom
 */
public class CashRegister
{
    private LinkedList<Electronics> purchaseList = new LinkedList();
    private Inventory inventory;
    
    /**
     * Checks if the specified item is available in the inventory.
     * 
     * @param item The electronics item to check.
     * @param quantity The desired quantity of the item.
     * 
     * @throws InvalidDataException If the item is not available in sufficient 
     * quantity.
     */
    private void checkInventory(Electronics item, int quantity) 
            throws InvalidDataException
    {
        if ( quantity > inventory.getQuanity(item))
            throw new InvalidDataException(" Invalid");
    }
    
    /**
     * Sets the inventory for the cash register.
     * 
     * @param inv The inventory to set.
     */
    public void setInventory(Inventory inv)
    {
        this.inventory = inv;
    }
    
    /**
     * Adds an electronics item to the inventory.
     * 
     * @param item The item to add.
     */
    public void addItemToInventory(Electronics item)
    {
        inventory.addItem(item);
    }
    
    /**
     * Adds an electronics item to the purchase list.
     * 
     * @param item The item to add.
     * 
     * @param quantity the quantity to purchase.
     */
    public void addItemToPurchase(Electronics item, int quantity)
    {
        boolean itemFound = false;
        for(Electronics purchaseItem : purchaseList)
        {
            if(purchaseItem.isEqual(item))
            {
                itemFound = true;
                purchaseItem.setQuantity(quantity + purchaseItem.getQuantity());
            }
        }
        if(!itemFound)
        {
            Electronics clone = item.clone();
            clone.setQuantity(quantity);
            purchaseList.add(clone);
        }
        item.setQuantity(item.getQuantity() - quantity);
        if(item.getQuantity() == 0)
            inventory.deleteItem(item);
    }
    
    /**
     * Prints all available items in the inventory.
     */
    public void availableItems()
    {
        inventory.printAllItems();
    }
    
    /**
     * Retrieves an item from the inventory by index.
     * 
     * @param index The index of the item.
     * 
     * @return The retrieved item.
     */
    public Electronics getItem(int index)
    {
        return inventory.getItem(index);
    }
    
    /**
     * Prints the selected purchase list.
     */
    public void printSelectedList()
    {
        if(purchaseList.isEmpty())
        {
            System.out.println("Empty");
        }
        for(Electronics item : purchaseList)
        {
            System.out.println(item.toString());
        }
    }
    
    /**
     * Calculate the total price of all purchased items.
     * 
     * @return The total price.
     */
    public double computePrice()
    {
        double total = 0;
        for(Electronics item : purchaseList)
        {
            total += item.getPrice() * item.getQuantity();
        }
        
        return total;
    }
    
    /**
     * Calculates the tax based on the total price.
     * The tax rate is .08%.
     * 
     * @return The computed tax amount.
     */
    public double computeTax()
    {
        double total = computePrice();
        return Math.ceil(total * 8) / 100;
    }
    
    /**
     * Compute the total cost, including both the price and tax.
     * 
     * @return The total cost.
     */
    public double computeTotal()
    {
        return computePrice() + computeTax();
    }
    
    /**
     * Clears the purchase list.
     * This method removes all items from the purchase list.
     */
    public void clearPurchaseList()
    {
        purchaseList.clear();
    }
}
