package college;
import util.MyDate;
/**
 *
 * @author Shashoom
 */
public class Employee extends Person
{
    protected int officeNumber;
    protected double salary;
    protected MyDate hiredDate;
    
    public Employee(int officeNumber, double salary, String name, String year,
            String month, String day,String phoneNumber, String emailAddress, 
            String street, String city, String state, String zipcode) 
    {
        super(name, phoneNumber, emailAddress, street, city, state, zipcode);
        this.officeNumber = officeNumber;
        this.salary = salary;
        hiredDate = new MyDate (year ,month, day);
    }

    @Override
    public String toString() {
        return "\nEmployee{" + "officeNumber=" + officeNumber + ", salary=" 
                + salary + ", hiredDate=" + hiredDate + super.toString() + '}';
    }

    @Override
    public void PrintBio() 
    {
        System.out.println("Employee Bio:");
        System.out.println("\tName: " + name);
        System.out.println("\tPhone number: " + phoneNumber);
        System.out.println("\tEmail address: " + emailAddress);
        System.out.println("\tAddress: " + myAddress);
        System.out.println("\tSalary: " + salary );
        System.out.println("\tOffice number: " + officeNumber);
        System.out.println("\tHired: " + hiredDate);
    }
    
}
