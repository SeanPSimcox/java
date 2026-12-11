package college;

/**
 *
 * @author Shashoom
 */
public class Staff extends Employee
{
    protected String title;

    public Staff(String title, int officeNumber, double salary, String name,
            String year, String month, String day, String phoneNumber, 
            String emailAddress, String street, String city, String state, 
            String zipcode) 
    {
        super(officeNumber, salary, name, year, month, day, phoneNumber, 
                emailAddress, street, city, state, zipcode);
        this.title = title;
    }

    @Override
    public String toString() {
        return "Staff{" + "title=" + title + super.toString() + '}';
    }
    
    @Override
    public void PrintBio()
    {
        super.PrintBio();
        System.out.println("Staff Title " + title);
    }
}
