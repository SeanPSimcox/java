import java.util.Scanner;

/**
 * instantiated light bulb with bulb class 
 * user is able to turn on/off light bulb and check status 
 * user input to exit loop
 * 
 * 
 * @author Shashoom
 */
public class Lights 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        Bulb lightBulb = new Bulb();//creating object instantiating
        int choice = 0;//variable
        boolean status;//variable
        Scanner scanInt = new Scanner(System.in);
        
        while (choice != 4) //while loop for menu
        {
            System.out.println("Please select a choice: ");
            System.out.print("1: turn on lights \n" + "2: turn off lights\n" + 
                                        "3: status of lights\n" + "4: exit\n");
            choice = scanInt.nextInt();
            if (choice == 1)//lightbulb object of bulb calling method of bulb
            {
                lightBulb.on(); //turn bulb on 
            }
            else if(choice == 2)
            {
                lightBulb.off();//turn bulb off
            }
            else if(choice == 3)//if statement to display status of lights
            {
                status = lightBulb.status();
                 if (status == true)   
                {
                    System.out.println("Light is on. ");
                }
                else
                {
                    System.out.println("Light is off. ");
                }       
            }  
        }
    }
    
}
