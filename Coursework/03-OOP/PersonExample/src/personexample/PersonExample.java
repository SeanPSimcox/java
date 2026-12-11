package personexample;

import java.util. Scanner;
/**
 *
 * @author Shash
 */
public class PersonExample 
{

    /**
     *
     * @param args
     */
    public static void main(String[] args) 
    {
        String Name;
        Person Kayla = new Person();//kayla = name
        Scanner input = new Scanner(System.in);
        
        System.out.println("Name in object is " + Kayla.getName());
        System.out.println("Enter your name");
        Name = input.nextLine();

        Kayla.setName(Name);
        Name = "John";
        System.out.println("Name in object is " + Kayla.getName());
        System.out.println("Main name is " + Name);
        
        Person Tom = new Person ("Tom","123Somewhere",44,"234232342");
        System.out.println("Name in object is " + Tom.getName() + Tom.getAddress() + Tom.getAge() + Tom.getPhoneNumber());
        System.out.println("Name in object " + Kayla.getName()+ Kayla.getAddress() + Kayla.getAge() + Kayla.getPhoneNumber());
    }
    
}
