package personexample;

/**
This class defines what a person is IT has data members for the person name the 
address and phone number.It also have the age.

 *
 * @author Shash
 */
public class Person 
{
 
  /**
  * These are the data members of the class, instance data members, attributes
  */
    private String Name;
    private String Address;
    private int Age;
    private String PhoneNumber;
    
   /**
   * Default constructor for the person class. which sets all the data members
   * to default values.
   */
    public Person()
    {
        Name =("unknown");
    }

    public Person(String Name, String Address, int Age, String PhoneNumber) {
        this.Name = Name;
        this.Address = Address;
        this.Age = Age;
        this.PhoneNumber = PhoneNumber;
    }
    
    
   /** The setName method accepts an argument that is stored
   *in the data member name.
   *
   *@param PersonName The name of the person  
   *
   */
    public void setName(String PersonName)
    {
        Name = PersonName;
    }

    /**
    * This method returns the current name of the person.
    * 
    * @return returns the current name of the person.
    */
    public String getName()
    {
        return Name;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String Address) {
        this.Address = Address;
    }

    public int getAge() {
        return Age;
    }

    public void setAge(int Age) {
        this.Age = Age;
    }

    public String getPhoneNumber() {
        return PhoneNumber;
    }

    public void setPhoneNumber(String PhoneNumber) {
        this.PhoneNumber = PhoneNumber;
    }
    
}
