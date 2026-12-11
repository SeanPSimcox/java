package util;

/**
 * Represents an address with street, city, state and ZIP code.
 * This class provides basic information about a location.
 * @author Shashoom
 */
public class Address 
{
    private String street;
    private String city;
    private String state;
    private String zipcode;

    /**
     *
     * @param street The street address.
     * @param city The city.
     * @param state The state.
     * @param zipcode The ZIP code.
     */
    public Address(String street, String city, String state, String zipcode) 
    {
        this.street = street;
        this.city = city;
        this.state = state;
        this.zipcode = zipcode;
    }

    /**
     * Returns a string representation of the address.
     * 
     * @return A formatted string containing street, city, state, and ZIP code.
     */
    @Override
    public String toString() 
    {
        return "\naddress: " + street + ", city: " + city + 
                ", state: " + state + ", zipcode: " + zipcode;
    }
    
    
}
