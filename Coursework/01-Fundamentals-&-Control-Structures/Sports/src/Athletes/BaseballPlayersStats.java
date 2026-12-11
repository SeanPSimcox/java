package Athletes;

/**
 *
 * @author speciosr
 */
public class BaseballPlayersStats extends Athlete
{
    private int rbiTotal;
    private double innings;

    public BaseballPlayersStats(int rbiTotal, double innings, int age) {
        super(age);
        this.rbiTotal = rbiTotal;
        this.innings = innings;
    }

    @Override
    public String toString() {
        return "BaseballPlayersStats{" + "rbiTotal=" + rbiTotal + ", innings=" + innings + '}' + super.toString();
    }
    
    
}
