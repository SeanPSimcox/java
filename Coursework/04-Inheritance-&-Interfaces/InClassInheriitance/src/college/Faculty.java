package college;

/**
 *
 * @author Shashoom
 */
public class Faculty extends Employee
{
    public enum RANK {Assistant, Associate, Professor};
    protected RANK rank;
    protected String officeHours;

    public Faculty(RANK rank, String officeHours, int officeNumber, 
            double salary, String name, String year, String month, String day, 
            String phoneNumber, String emailAddress, String street, String city,
            String state, String zipcode) 
    {
        super(officeNumber, salary, name, year, month, day, phoneNumber, 
                emailAddress, street, city, state, zipcode);
        this.rank = rank;
        this.officeHours = officeHours;
    }

    @Override
    public String toString() {
        return "Faculty{" + "rank=" + rank + ", officeHours=" + officeHours + 
                super.toString() + '}';
    }
    
    @Override
    public void PrintBio()
    {
        super.PrintBio();
        /*System.out.println("Employee Bio:");
        System.out.println("\tName: " + name);
        System.out.println("\tPhone number: " + phoneNumber);
        System.out.println("\tEmail address: " + emailAddress);
        System.out.println("\tAddress: " + myAddress);
        System.out.println("\tSalary: " + salary );
        System.out.println("\tOffice number: " + officeNumber);
        System.out.println("\tHired: " + hiredDate);*/
        System.out.println("\tOffice hours: " + officeHours);
        System.out.println("Rank: " + rank);
    }
}
