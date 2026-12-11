package exceptionclasses;

import java.util.Scanner;

/**
 * The 'ExceptionClasses' class contains methods for validating passwords and
 * custom exceptions related to password criteria.
 * It provides a 'validatePassword' method that checks if a password meets
 * specific requirements. 
 * The class also defines custom exceptions('PasswordTooShort', 'NoUpperCase', 
 * 'NoLowerCase, and 'NoDigit') to handle different validations.
 * 
 * @author Shashoom
 */

public class ExceptionClasses 
{  
    /**
     * Validates a password based on specific criteria.
     * 
     * @param password The password string to validate.
     * @return 'true if the password meets all criteria, otherwise 'false'.
     * @throws PasswordTooShort If the password length is less than 8 characters.
     * @throws NoUpperCase If the password does not contain at least one uppercase letter.
     * @throws NoLowerCase If the password does not contain at least one lowercase letter.
     * @throws NoDigit If the password does not contain at least one digit.
     */
    private static boolean validatePassword(String password) throws 
            PasswordTooShort, NoUpperCase, NoLowerCase, NoDigit
    {
        boolean hasUpper = false, hasLower = false, hasDigit = false; 
        char c;
        if(password.length() < 8)
        {
            throw new PasswordTooShort("Invalid password length, must"
                    + " be 8 characters long.");
        }


        for(int count = 0; count < password.length();count++)
        {
            c = password.charAt(count);
            if(Character.isUpperCase(c))
            {
                hasUpper = true;
            }
            else if(Character.isLowerCase(c))
            {
                hasLower = true;
            }
            else if(Character.isDigit(c))
            {
                hasDigit = true;
            }    
        }
            
        if(!hasUpper)
        {
            throw new NoUpperCase("Password must contain at least one "
                    + "uppercase letter.");
        }
        if(!hasLower)
        {
            throw new NoLowerCase("Password must contain at least one "
                    + "lowercase letter. ");
        }
        if(!hasDigit)
        {
            throw new NoDigit("Password must contain at least one digit. ");
        }

        return hasUpper && hasLower && hasDigit;
    }
    /**
     * Entry point for the program.
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);
        String password;
        boolean valid = false;
        
        while(!valid)
        {
            System.out.print("Enter your password: ");
            password = scan.nextLine();

            try
            {
                valid = validatePassword(password);
                
                System.out.println("Password is valid.");
            }    
            catch(PasswordTooShort ex)
            {
                System.out.println(ex.getMessage());
            }
            catch(NoUpperCase ex)
            {
                System.out.println(ex.getMessage());
            }
            catch(NoLowerCase ex)
            {
                System.out.println(ex.getMessage());
            }
            catch(NoDigit ex)
            {
                System.out.println(ex.getMessage());
            }
            
        }
    }
}
    
    

