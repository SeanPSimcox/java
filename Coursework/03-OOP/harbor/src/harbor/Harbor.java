package harbor;

import Ship.CargoShip;
import Ship.CruiseShip;
import Ship.Ship;

/**
 *
 * @author Shashoom
 */
public class Harbor
{
    
        private static Ship[] ships = new Ship[5];
        
        private static void shipsArray (Ship[] ships)
        {
                    
        ships[0] = new CargoShip(1901, "Red", 2500,
                " carries stop signs.");
        ships[1] = new CruiseShip(2018, "Fancy", 20000,
                "carries wealthy individuals."); 
        ships[2] = new CruiseShip(2023, "Bojangles", 10000,
                "carries individuals ready to eat burgers!");
        ships[3] = new CargoShip(1947, "Blue", 3500,
                "carries water."); 
        ships[4] = new CruiseShip(2024, "Disney", 15000,
                "carries you to Neverland.");
        }

    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)
    {
        shipsArray(ships);
        for(Ship temp : ships)
        {
            System.out.println(temp);
        }
        //System.out.println(ships[1].description());
        //System.out.println(ships[2]);
        //System.out.println(ships[2].description());
        
    }
}
