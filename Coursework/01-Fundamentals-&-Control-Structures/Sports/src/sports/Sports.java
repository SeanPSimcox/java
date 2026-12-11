package sports;

import Athletes.BaseballPlayersStats;
import Athletes.FootballPlayerStats;

/**
 *
 * @author speciosr
 */
public class Sports 
{
    private static BaseballPlayersStats myBB [] = new BaseballPlayersStats[3];
    private static FootballPlayerStats myFB [] = new FootballPlayerStats[3];
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        myBB[0] = new BaseballPlayersStats(23, 0, 33);
        
        System.out.println(myBB[0].toString());
    }
    
}
