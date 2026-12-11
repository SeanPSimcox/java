package inheritanceexample;
import Animals.*;
/**
 *
 * @author Shashoom
 */
public class Inheritanceexample 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        /*Animal a = new Animal("Harold", 30);
        
        System.out.println(a);
        */
        Owl o = new Owl(20,"Eda",30);
        
        //System.out.println(o);
        
        Tiger t = new Tiger("Charlie", 12, "big stripes", 3);
        
        //System.out.println(t);
        
        Zoo z = new Zoo(o,t);
        
        System.out.println("This zoo is an example of aggregtion because a zoo has an owl and a tiger.");
        
        System.out.println(z);

    }
    
}
