//Prologue Section

/**********************************************************************

 *Program Name:       Use your last name and Program#  Ex:  mcCarthyProg1

 *Author:             Insert your name here

 *Date:               Insert due date here

 *Course/Section:     CSC 111-001 (***put in your section number here)

 *Program Description: 

 *   Put a brief description of what the program does here

 *  

 *  

 *

 *Initial Algorithm:

 *  Place the Initial Algorithm here

 *

 *
 *

 *Refined Algorithm:

 *BEGIN Prog1

 *   Place the Refined Algorithm here

 *  

 *  

 *  

 *END Prog1

 *********************************************************************/

//Pre-Processor Declaration Section

//Place all imports here

import java.util.Scanner;
import java.util.*;

public class StudentInfoDriver  //BEGIN Class Definition (must be same as file name)

{
        public static void main (String[] args)  //BEGIN Main Method

        {
          //Data Declaration Section

          //List all Class Objects here
          Scanner scan = new Scanner(System.in); //Instantiation of Class Scanner
          //scan is an Object of Class Scanner
          //when creating an Instance of Class Scanner - you are creating an Object
          //so "scan" is an Object of Class Scanner
          
          //create an object of class StudentInfo
          StudentInfo studentData1 = new StudentInfo();  //First Student Object
          StudentInfo studentData2 = new StudentInfo("Sally Gnash", "123 Elm Street", "12345");
          StudentInfo studentData3 = new StudentInfo("Fred Fergal", "456 Oak Street", "56789");
          
          //Local Constants
          //List all constants here

          //Local Variables
          //List all variables here
          String addressStudent;
          String idStudent;
          String nameStudent;
          String temp;
          
          //Executable Statement Section
          //This is where the code goes
          //Do NOT declare any variables, constants, or Objects in this section.  NEVER!
            
         //Get information for studentData1
         System.out.println("Please enter the student's name");
         nameStudent = scan.nextLine();
         System.out.println("Please enter the student's address");
         addressStudent = scan.nextLine();
         System.out.println("Please enter the student's ID");
         idStudent = scan.nextLine();
         
         //initialize studentData1 with information
         studentData1.setName(nameStudent);
         studentData1.setAddress(addressStudent);
         studentData1.setID(idStudent);
         
         //print out studentData2 name
         nameStudent = studentData2.getName();
         System.out.println("Student 2 name: " + nameStudent);
         System.out.println(studentData2.getStudentInfo()); 
         
         //print out studentData1 name
         nameStudent = studentData1.getName();
         System.out.println("Student 1 name: " + nameStudent);
         temp = studentData1.getStudentInfo();
         System.out.println(temp);
         
         //print out StudentData3 name
         nameStudent = studentData3.getName();
         System.out.println("Student 3 name: " + nameStudent);
         studentData3.getStudentInfo();
         System.out.println(studentData3.getStudentInfo()); 


      }//END main method

 

  }//END mcCarthyProg1 Class