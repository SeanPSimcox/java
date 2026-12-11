package college;

import util.Address;

/**
 *
 * @author Shashoom
 */
abstract public class Person 
{
    protected String name;
    protected String phoneNumber;
    protected String emailAddress;
    protected Address myAddress;

    public Person(String name, String phoneNumber, String emailAddress, 
             String street, String city, String state, String zipcode) 
    {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
        this.myAddress = new Address(street,city,state,zipcode);
    } 

    @Override
    public String toString() 
    {
        return "\nPerson{" + "name=" + name + ", phoneNumber=" + phoneNumber + 
                ", emailAddress=" + emailAddress +
                ", myAddress=" + myAddress + '}';
    }
    
    abstract public void PrintBio();
    
}
