package recursive;

/**
 * The 'Recursive' class contains methods for performing recursive operations.
 * These include calculating the product of two integers, exponentiation, 
 * and string reversal.
 * 
 * @author Shashoom
 */
public class Recursive 
{
    /**
     * Calculates the product of two integers using recursion.
     * If either 'x' or 'y' is 0, the result is 0.
     * 
     * @param x The first integer.
     * @param y The second integer.
     * @return The product of 'x' and 'y'.
     */
    private static int product(int x, int y)
    {
        if(x == 0 || y == 0)
            return 0;
        int result;
        result = x + product(x,y-1);
        return result;
    }
    /**
     * Calculates the exponentiation of a base raised to an exponent using 
     * recursion.
     * If the exponent is 0, the result is 1.
     * 
     * @param base The base value.
     * @param exp The exponent value.
     * @return The result of 'base' raised to the power of 'exp'.
     */
    private static int exponent(int base, int exp)
    {
        if(exp == 0)
            return 1;
        return base * exponent(base, exp-1);
    }
    /**
     * Reverses a given string using recursion.
     * 
     * @param other The input string to be reversed.
     * @return The reversed string.
     */
    private static String stringReverser(String other)
    {
        if(other.length() == 0)
            return "";
        char first = other.charAt(0);
        String last = other.substring(1);
        last = stringReverser(last);
        return last + first;
    }

    /**
     * Main method to demonstrate the recursive operations.
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
         int product = product(7,4);
         System.out.println(product);
         
         product = product(3,23);
         System.out.println(product);
         
         int exponent = exponent(7,4);
         System.out.println(exponent);
         
         exponent = exponent(5,5);
         System.out.println(exponent);
         
         String reverse = stringReverser ("String");
         System.out.println(reverse);
         
         reverse = stringReverser("Magnanimous");
         System.out.println(reverse);
         
    }
    
}
