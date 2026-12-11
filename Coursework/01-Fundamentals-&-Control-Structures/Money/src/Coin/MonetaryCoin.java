package Coin;

public class MonetaryCoin extends Coin
{
    protected double value;
    
    //default constructor
    public MonetaryCoin()
    {
        super();
        value = .01;
    }
    
    public MonetaryCoin(double value)
    {
        super();
        this.value = value;
    }
    
    public void SetValue(double value)
    {
        this.value = value;
    }
    
    public String toString()
    {
        String msg;
        
        msg = "The coin is currenly ";
        if(isHeads())
            msg += "Heads";
        else
            msg += "Tails";
        
        msg += " with a value of " + value;
        
        return msg;
    }
}
