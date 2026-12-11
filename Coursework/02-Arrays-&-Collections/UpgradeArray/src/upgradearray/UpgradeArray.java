package upgradearray;
import java.util.Scanner;
/**
 *
 * @author Shashoom
 */
public class UpgradeArray 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {

        RetailItem item1 = new RetailItem();
        RetailItem item2 = new RetailItem("Designer Jeans", 40, 34.95);
        RetailItem item3 = new RetailItem( "Shirt", 20, 24.95);
        String again = "yes";
        Scanner keyboard = new Scanner(System.in);
        Scanner keyboardNum = new Scanner(System.in);
        
        System.out.println("Array output");
        RetailItem [] myItems = new RetailItem[4];
        myItems[0] = item1;
        myItems[1] = item2;
        myItems[2] = item3; 
        myItems[3] = new RetailItem( "Rich", 67, 45);
        RetailItem [] myItems2 = { new RetailItem("Rich", 67, 45),
                                    new RetailItem("Rich", 67, 45),
                                    new RetailItem("Rich", 67, 45)};
        System.out.println(myItems2.length);
        myItems[0].DisplayItem();
        myItems[1].DisplayItem();        
        myItems[2].DisplayItem();  
        myItems[3].DisplayItem(); 
        
        item1.setDescription("Jacket");
        item1.setPrice(59.95);
        item1.setUnitsOnHand(12);
           
        int x;

        while(again.equalsIgnoreCase("yes"))
        {
            System.out.printf("%-20s%20s%20s\n", "Desciption","Units on Hand", "Price");
            item1.DisplayItem();
            item2.DisplayItem();
            item3.DisplayItem();
            
            System.out.println("Enter an integer ");
            x = keyboardNum.nextInt();
            System.out.println(x);
            
            System.out.print("Do you want to do this again? (Yes/No) ");
            again = keyboard.nextLine();
            
        }

    }
    

    
}// TODO code application logic here

