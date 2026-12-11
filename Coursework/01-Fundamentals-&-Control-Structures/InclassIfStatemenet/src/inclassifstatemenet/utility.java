package inclassifstatemenet;


/**
 * Description of what the class does and provides.
 * @author Shash
 */
public class utility 
{
   /**
    * Description of what the method does.
    * Compares if the values are greater than less than or equal to
    * @param value
    * @return whats it returns
    */
    public int compareTo(int value)
   {
       int result = 0;//assume value is zero
       
       if (value > 0)
           result = 1;
       else if (value < 0)
           result = -1;
       //else 
         //  result = 0;
       
       return result;
   }
   
   public void DetermineVote(int age)
   {
       int diff;
       if(age >= 18)
       {    
           System.out.println("You can vote");
       }
       else
       {
           System.out.println("You cannot vote");
           diff = 18 - age;
           System.out.println("You need to wait " +
                   diff + " years to vote.");
       }   
   
   }
   
   public int EvenOrOdd(int value)
   {
       int result = 1;//assume value is odd
       
       if(value%2 == 0)
           result = 0;
       
       
       return result;
   }
   /*
   If number 1 is greater han number 2 
    Display ""
   Else if number 1 is less than number 2 
    Display ""
   
   */
   public void Largest(int num1, int num2)
   {
       if (num1 > num2)
       {
           System.out.println(num1 + " is grether than " + num2);
           
       }
       else if (num1 < num2)
       {
           System.out.println(num1 + " is less than " + num2);
       }
       else
       {
           System.out.println("The number are equal");
       }
   }
   
   public boolean StringEqual(String word1, String word2)
   {
       return word1.equals(word2);
   }
}
   
