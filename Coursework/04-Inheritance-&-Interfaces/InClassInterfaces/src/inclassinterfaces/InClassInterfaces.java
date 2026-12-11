package inclassinterfaces;

/**
 *
 * @author Shashoom
 */
public class InClassInterfaces  
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        RationalNumber x = new RationalNumber(2,4);
        System.out.println(x);
        RationalNumber y = null;
        
        if(y != null)
            x = y.reciprocal();
        
        y = x.reciprocal();
        System.out.println(x);
        System.out.println(y);
        
        RationalNumber w = new RationalNumber(1,4);
        y = x.add(w); //x.add
        System.out.println(y);
        
        y = x.subtract(w);
        System.out.println(y);
        
        y = x.multiply(w);
        System.out.println(y);
        
        y =x.divide(w);
        System.out.println(y);
        
        if(x.compareTo(w) == 0)
            System.out.println("X is equal to W");
        else if (x.compareTo(w) < 0)
            System.out.println("X is less than W");
        else
            System.out.println("X is greater than W");
        
    }
    
}
