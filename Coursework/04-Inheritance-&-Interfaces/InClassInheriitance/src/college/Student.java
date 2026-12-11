package college;

/**
 *
 * @author Shashoom
 */
public class Student extends Person 
{
    public enum CLASS_STATUS {freshmen, sophmore, junior, senior};
    protected CLASS_STATUS status;
    
    public Student(CLASS_STATUS status,String name, String phoneNumber, 
            String emailAddress, String street, String city, String state, 
            String zipcode) 
    {
        super(name, phoneNumber, emailAddress, street, city, state, zipcode);
        this.status = status;
    }

    @Override
    public String toString() 
    {
        return "Student{" + "status=" + status + super.toString() + '}';
    }
    
    @Override
    public void PrintBio()
    {
        System.out.println("Student Bio:");
        System.out.println("\tName: " + name);
        System.out.println("\tPhone number: " + phoneNumber);
        System.out.println("\tEmail address: " + emailAddress);
        System.out.println("\tAddress: " + myAddress);
        System.out.println("\tClass Rank: " + status);
    }
}
