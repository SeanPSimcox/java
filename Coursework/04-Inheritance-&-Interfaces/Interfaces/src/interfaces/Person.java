package interfaces;

import util.Address;

/**
 * Represents a person with basic information.
 * This class implements the Comparable interface for sorting purposes.
 * @author Shashoom
 */
public class Person implements Comparable
{
    private String name;
    private String phoneNumber;
    private String emailAddress;
    private Address myAddress;

    /**
     * Constructs a Person object with the specified details.
     * 
     * @param name The name of the person.
     * @param phoneNumber The phone number of the person.
     * @param emailAddress The email address of the person.
     * @param street The street address.
     * @param city The city.
     * @param state The state.
     * @param zipcode The ZIP code.
     */
    public Person(String name, String phoneNumber, String emailAddress, 
             String street, String city, String state, String zipcode) 
    {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
        this.myAddress = new Address(street,city,state,zipcode);
    }

    /**
     * Returns a string representation of the person.
     * 
     * @return A formatted string containing name, phone number, email, and address.
     */
    @Override
    public String toString() 
    {
        return "\n" + name + "\nphone number: " + phoneNumber + 
                ", e-mail: " + emailAddress + "," + myAddress;
    }

    /**
     * Compares this person to another person based on their names.
     * 
     * @param o The other person to compare to.
     * @return A negative integer, zero, or a positive integer if this person's
     * name is less than, equal to, or greater than the other person's name.
     */
    public int compareTo(Object o) 
    {
        Person p = (Person)o;
        return this.name.compareTo(p.name);
    }
} 
