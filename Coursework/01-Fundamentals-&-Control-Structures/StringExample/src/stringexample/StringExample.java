package stringexample;

/**
 *
 * @author Shash
 */
public class StringExample {

    /**
     *
     */
    public static void main(String[] args) 
    
    {
        String FirstName;
        String LastName;
        String FullName;
        int CompareValue;
        boolean BoolCompareValue;
        
        FirstName = "Kayla";
        LastName = "Simcox";
        FullName = FirstName + " " + LastName;
        
        System.out.println("My ladies first name is " + FirstName + " " + LastName );
        System.out.println( FullName);
        
        
        CompareValue = FirstName.compareTo(FirstName);
        System.out.println(CompareValue);
        CompareValue = FirstName.compareTo(LastName);
        System.out.println(CompareValue);
        BoolCompareValue = FirstName.equals(LastName);
        System.out.println(BoolCompareValue);
        System.out.println(LastName.length());
        System.out.println(LastName.charAt(4));
        
        double taxes = 3.3456;
                System.out.printf("Your total sales tax is %.4f for this purchase.\n", taxes);
                
        int price = 100;
                System.out.printf("Your total sales tax is %2d for this purchase.\n", price);
                
        final int ColWidth = 50;
        
        System.out.printf("%" + ColWidth +"f"+ "%" + ColWidth + "f", taxes, price);
        
        
    }
    
}
