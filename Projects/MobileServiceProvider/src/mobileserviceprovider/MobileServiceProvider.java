package mobileserviceprovider;

import java.util.Scanner;

/**
 *
 * @author Shash
 */
public class MobileServiceProvider 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        ServicePlan cust1 = new ServicePlan();
        ServicePlan cust2 = new ServicePlan();
        
        String currentPkg;
        int x;
        Scanner keyboard = new Scanner(System.in);
        Scanner keyboardI = new Scanner(System.in);
        
        System.out.println("Package A is 39.99 per month with 450 and .45 per extra minute. ");
        System.out.println("Package B is 59.99 per month with 900 and .40 per extra minute. ");
        System.out.println("Package C is 69.99 per month with unlimited minutes. ");
        
        
        System.out.print("Please select your desired plan. ex. A,B,C. ");
        currentPkg = keyboard.nextLine();
        cust1.setCurrentPkg(currentPkg);
        
        System.out.print("Please enter minutes used monthly. ");
        x = Integer.parseInt(keyboard.nextLine());
        //minUsed = keyboardI.nextInt();
        cust1.setMinUsed(x);
        
        cust1.Calculate();
        
        System.out.print("Please select your desired plan. ex A,B,C. ");
        currentPkg = keyboard.nextLine();
        cust2.setCurrentPkg(currentPkg);
        
        System.out.print("Please enter minutes used monthly. ");
        x = Integer.parseInt(keyboard.nextLine());
        cust2.setMinUsed(x);
        
        cust2.Calculate();
        
    }
    
}
