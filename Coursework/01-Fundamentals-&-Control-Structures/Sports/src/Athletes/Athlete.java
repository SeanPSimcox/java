package Athletes;

/**
 *
 * @author speciosr
 */
public class Athlete 
{
    protected int age;

    public Athlete(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Athlete{" + "age=" + age + '}';
    }
        
}
