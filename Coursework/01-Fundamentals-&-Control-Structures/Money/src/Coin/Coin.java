package Coin;

import java.text.NumberFormat;

public class Coin
{
    protected final int HEADS = 0; //1 is tails
    protected int face;
    
    public Coin()
    {
        flip();        
    }
    
    public void flip()
    {
        face = (int)(Math.random() * 2);        
    }
    
    public boolean isHeads()
    {
        return (face == HEADS);
    }
    
    public String toString()
    {
        String msg;
                
        if(face == HEADS)
            msg = "Heads";
        else
            msg = "Tails";
        
        return msg;            
    }
}
