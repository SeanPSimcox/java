package employeemain;

/**
 *
 * @author Shash
 */
public class Employee 
{
    private String name;
    private int idNumber;
    private String department;
    private String position;
    
    public Employee()
    {
        name = "Unknown";
        idNumber = 00000;
        department = "Unknown";
        position = "Unknown";
    }   
    public Employee(String name, int idNumber, String department,String position)
            
    {
       setName(name);
       this.idNumber = idNumber;
       this.department = department;
       this.position = position;
               
    }
    /**
     * 
     * @return  
     */
    public String getName() {
        return name;
    }
    /**
     * Sets the provided name to the employee name in the class.
     * 
     * @param name the name to set for the employee
     */
    public void setName(String name) {
        this.name = name;
    }
    /**
     * 
     * @return 
     */
    public int getIdNumber() {
        return idNumber;
    }
    /**
     * Sets the provided Id number to the employee Id number in the class.
     * 
     * @param idNumber the Id number to set for the the employee 
     */
    public void setIdNumber(int idNumber) {
        this.idNumber = idNumber;
    }
    /**
     * 
     * @return 
     */
    public String getDepartment() {
        return department;
    }
    /**
     * Sets provided department to the department of the employee in the class.
     * 
     * @param department sets the department the employee works in.
     */
    public void setDepartment(String department) {
        this.department = department;
    }
    /**
     * 
     * @return 
     */
    public String getPosition() {
        return position;
    }
    /** 
     * Sets the provided position to the position of the employee in the class.
     * 
     * @param position sets the position of the employee. 
     */
    public void setPosition(String position) {
        this.position = position;
    }
    
    
    
}
