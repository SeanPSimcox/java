package inclassinheriitance;

import college.Person;
import college.Student;
import college.Employee;
import college.Faculty;
import college.Staff;

/**
 *
 * @author Shashoom
 */
public class InClassInheriitance 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        /*Person me = new Person("Richard Specioso", "315-498-2522",
        "speciosor@sunyocc.edu", "123 Someplace Ave", "Syracuse", 
                "New York", "123456");
        
        System.out.println(me);
        System.out.println("");*/
        
        Student myStudent = new Student(Student.CLASS_STATUS.junior, 
                "Richard Specioso", "315-498-2522",
                "speciosor@sunyocc.edu", "123 Someplace Ave",
                "Syracuse", "New York", "123456");
        
        Person myStudent2 = new Student(Student.CLASS_STATUS.freshmen, 
                "Mary Jane", "315-498-2422",
                "m.jane@sunyocc.edu", "123 Linden Ave",
                "Dewitt", "New York", "789101112");
        
        myStudent.PrintBio();
        myStudent2.PrintBio();
        
        //System.out.println(myStudent);
        //System.out.println("");
        
        Employee myEmployee = new Employee(239, 1034.45,
                "Richard Specioso", "2023", "March",
                "15th", "315-498-2522",
                "speciosor@sunyocc.edu", 
                "123 Someplace Ave", "Syracuse", 
                "New York", "123456");
        
        //System.out.println(myEmployee);
        //System.out.println("");
        
        Faculty myFaculty = new Faculty(Faculty.RANK.Associate,
                "12:00 - 3:30", 239, 1034.45,
                "Richard Specioso", "2023", "March",
                "15th", "315-498-2522",
                "speciosor@sunyocc.edu", 
                "123 Someplace Ave", "Syracuse", 
                "New York", "123456");
        
        //System.out.println(myFaculty);
        //System.out.println("");
        
        Staff myStaff = new Staff("Admin", 239, 1034.45,
                "Richard Specioso", "2023", "March",
                "15th", "315-498-2522",
                "speciosor@sunyocc.edu", 
                "123 Someplace Ave", "Syracuse", 
                "New York", "123456");
        
        //System.out.println(myStaff);
        //System.out.println("");
        
        System.out.println("Working with array");
        Person myPeople[] = new Person[4];
        
        myPeople[0] = myStaff;
        myPeople[1] = new Faculty(Faculty.RANK.Associate,
                "12:00 - 3:30", 239, 1034.45,
                "Richard Specioso", "2023", "March",
                "15th", "315-498-2522",
                "speciosor@sunyocc.edu", 
                "123 Someplace Ave", "Syracuse", 
                "New York", "123456");
        myPeople[2] = myEmployee;
        myPeople[3] = myStudent;
        
        for(int index = 0; index < myPeople.length; index++)
        {
            myPeople[index].PrintBio();
        }
        
        for(Person temp : myPeople)
        {
            temp.PrintBio();
        }
    }
    
    
}
