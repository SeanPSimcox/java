package electronicstore;

import electronics.Computer;
import electronics.Electronics;
import electronics.Mobile;
import electronics.Printer;
import inventory.Inventory;
import java.util.Scanner;

/**
 * Represents an electronics store.
 * Manages inventory, purchases, and checkout process.
 * Allow users to add items to their purchase list and calculate total cost.
 * 
 * @author Shashoom
 */
public class ElectronicStore 
{
    static Scanner input = new Scanner(System.in);
    
    private static Inventory inventory = new Inventory();
    private static CashRegister cashRegister = new CashRegister();
    
    /**
     * Main method to run the electronics store application.
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        cashRegister.setInventory(inventory);
        populateInventory();
        String userInput = "";
        String yes = "";
        
        while(true)   
        {
            do
            {
                System.out.println("\nItems in cart:");
                cashRegister.printSelectedList();
                System.out.println("\nAvailable Items:");
                cashRegister.availableItems();
                System.out.println("\nPlease select item # to be added to"
                        + " your purchase list. Select 0 to checkout. ");
                int selected = -1;
                do
                {
                    userInput = input.nextLine();
                    try
                    {
                        selected = Integer.parseInt(userInput);
                    }
                    catch(NumberFormatException e)
                    {
                        System.out.println("Please select another item using numerics.");
                    }
                }
                while(selected == -1);
                if(selected != 0)
                {
                    try
                    {
                        Electronics choice = cashRegister.getItem(selected -1);
                        cashRegister.addItemToPurchase(choice, 1);
                    }
                    catch(java.util.ConcurrentModificationException e)
                    {
                        // Handle concurrent modification exception (if needed)
                    }
                    
                }
                
            }
            while(!userInput.equals("0"));
            System.out.println("Your purchase list is:");
            cashRegister.printSelectedList();
            System.out.printf("\nSubtotal is: %.2f ",cashRegister.computePrice());
            System.out.println("Tax is: " + cashRegister.computeTax());
            System.out.printf("Your total is: %.2f ",cashRegister.computeTotal());
            System.out.println("\nConfirm total and check out?(Yes or No)");
            userInput = input.nextLine();
            if(userInput.equalsIgnoreCase("yes"));
            {
                cashRegister.clearPurchaseList();
            }
        }
    }

    /**
     * Populates the inventory with electronics items.
     */
    public static void populateInventory()
    {
        cashRegister.addItemToInventory(new Mobile("Apple", "Iphone24", 1200.93, 6, "Unlimited"));
        cashRegister.addItemToInventory(new Computer("Apple", "MacMini", 1200.93, 3, 4));
        cashRegister.addItemToInventory(new Printer("Apple", "Inkjet6448", 150.99, 2, false));
        cashRegister.addItemToInventory(new Printer("Hp", "Inkjet6478", 650.79, 1, true));
        cashRegister.addItemToInventory(new Mobile("Samsung", "S22", 1100.93, 9, "Unlimited 5g"));
        cashRegister.addItemToInventory(new Mobile("Apple", "Iphone21", 1600.93, 3, "limited 3g"));
        cashRegister.addItemToInventory(new Computer("Asus", "TUF Dash F15", 1200.93, 3, 6));
        cashRegister.addItemToInventory(new Computer("Apple", "Macbook", 3100.93, 7,8 ));
        cashRegister.addItemToInventory(new Mobile("Motorola", "One XZ", 300.01, 2, "limited 500mb"));
        cashRegister.addItemToInventory(new Printer("Canon", "Inkjet Special", 2200.93, 1, true));
        
    }
    
}
