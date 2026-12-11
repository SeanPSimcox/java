package diceroller;

import java.util.Random;

/**
 *
 * @author Shashoom
 */
public class DiceRoller 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        int[] rolls = new int [4];
        int d1, d2,d3,d4;
        int [] abilities = new int[6];
        Random Rand = new Random();
        
        for(int index = 0; index < 6; index++)
        {
            for(int r = 0; r < 4; r++)
            {
                do
                {
                    rolls[r] = Rand.nextInt(6) + 1;
                }while(rolls[r] ==1);
            }
            
            if(rolls[0] <= rolls[1] && rolls[0] <= rolls[2] && rolls[0] <= rolls[3])
                abilities[index] = rolls[1] + rolls[2] + rolls[3];
            if(rolls[2] <= rolls[1] && rolls[1] <= rolls[2] && rolls[1] <= rolls[3])
                abilities[index] = rolls[0] + rolls[2] + rolls[3];
            else if(rolls[2] <= rolls[0] && rolls[2] <= rolls[1] && rolls[2] <= rolls[3])
                abilities[index] = rolls[0] + rolls[1] + rolls[3];
            else
                abilities[index] = rolls[0] + rolls[1] + rolls[2];
            
            System.out.println(" D1: " + rolls[0] + " D2: " + rolls[1] + " D3: " + rolls[2] + " D4: " + rolls[3]);
            System.out.println("Score: " + abilities[index] + "\n");
        }
    }
    
}
