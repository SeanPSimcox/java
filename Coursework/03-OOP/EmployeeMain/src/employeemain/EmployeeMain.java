package employeemain;

import java.util.Scanner;

/**
 *
 * @author Shash
 */
public class EmployeeMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        Scanner inputNum = new Scanner(System.in);
        
    //Employees    
        Employee emp1 = new Employee();
        Employee emp2 = new Employee();
        Employee emp3 = new Employee();
        Employee emp4 = new Employee ("Mark Hamill", 12345, "IT", "Programmer");
        
    //Declared Employee class    
        String name;
        int id;
        String dpt;
        String pos;
        
    //User Input    
        System.out.print("Enter the employee name ");
        name = input.nextLine();
        emp1.setName(name);
        
        System.out.print("Enter the employee ID ");
        id = inputNum.nextInt();
        emp1.setIdNumber(id);
        
        System.out.print("Enter the employee department ");
        dpt = input.nextLine();
        emp1.setDepartment(dpt);
        
        System.out.print("Enter the employee position ");
        pos = input.nextLine();
        emp1.setPosition(pos);
        
        System.out.print("Enter the employee name ");
        name = input.nextLine();
        emp2.setName(name);
        
        System.out.print("Enter the employee ID ");
        id = inputNum.nextInt();
        emp2.setIdNumber(id);
        
        System.out.print("Enter the employee department ");
        dpt = input.nextLine();
        emp2.setDepartment(dpt);
        
        System.out.print("Enter the employee position ");
        pos = input.nextLine();
        emp2.setPosition(pos);
        
        System.out.print("Enter the employee name ");
        name = input.nextLine();
        emp3.setName(name);
        
        System.out.print("Enter the employee ID ");
        id = inputNum.nextInt();
        emp3.setIdNumber(id);
        
        System.out.print("Enter the employee department ");
        dpt = input.nextLine();
        emp3.setDepartment(dpt);
        
        System.out.print("Enter the employee position ");
        pos = input.nextLine();
        emp3.setPosition(pos);
        
        
    //Print Employee Name, Id number, Department, Postion
      /*System.out.println("Employee name is " + emp1.getName());
        System.out.println("Employee ID is " + emp1.getIdNumber());
        System.out.println("Employee department is " + emp1.getDepartment());
        System.out.println("Employee position is " + emp1.getPosition());
        System.out.println("Employee name is " + emp2.getName());
        System.out.println("Employee ID is " + emp2.getIdNumber());
        System.out.println("Employee department is " + emp2.getDepartment());
        System.out.println("Employee position is " + emp2.getPosition());
        System.out.println("Employee name is " + emp3.getName());
        System.out.println("Employee ID is " + emp3.getIdNumber());
        System.out.println("Employee department is " + emp3.getDepartment());
        System.out.println("Employee position is " + emp3.getPosition());
    */
        System.out.printf("%-20s%-20s%-20s%-20s\n", "Name",
                "ID Number","Department","Position");
        
        DisplayEmployee(emp1);
        DisplayEmployee(emp2);
        DisplayEmployee(emp3);
        DisplayEmployee(emp4);
        
    }//end of main
    
    private static void DisplayEmployee(Employee emp)
    {
        System.out.printf("%-20s%-20d%-20s%-20s\n" ,
                emp.getName(), emp.getIdNumber(),
                emp.getDepartment(), emp.getPosition());
    }
           
}//end of class
