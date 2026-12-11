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

import java.util.*;
import java.util.Scanner;

public class StudentInfo   //BEGIN Class Definition (must be same as file name)
{

//Instance Data
private String name;
private String address;
private String ID;

public StudentInfo (String studentName, String studentAddress, String studentID)
{
   name = studentName;
   address = studentAddress;
   ID = studentID;
}//end StudentInfo constructor

public StudentInfo ()
{
    name = "Unknown";
    address = "afhjenfei jhe";
    ID = "000000";
}//end empty constructor

public void setName(String studentName)
{
   name = studentName;
}//end setName

public String getName()
{
   return name;
}

public void setAddress(String studentAddress)
{
   address = studentAddress;
}//end setAddress

public String getAddress()
{
   return address;
}

public void setID(String studentID)
{
   ID = studentID;
}//end setAddress

public String getID()
{
   return ID;
}

public String getStudentInfo()
{
   String allStudentInfo;
   allStudentInfo = "Student Name: " + name + " Student Address: " + address + " Student ID: " + ID + "\n";
   return allStudentInfo;
   
}//end getStudentInfo


}//end class