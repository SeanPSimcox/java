package money;

import Coin.Coin;
import Coin.MonetaryCoin;

public class Money 
{
    public static void main(String[] args)
    {
        int countHeads = 0, countTails = 0;
        Coin coin1;        
        coin1 = new Coin();
        
        for(int count = 0; count < 10; count++)
        {
            coin1.flip();
            System.out.println(coin1);
            
            if(coin1.isHeads())
                countHeads++;
            else
                countTails++;
        }
        
        System.out.println("Heads: " + countHeads);
        System.out.println("Tails: " + countTails);
        
        MonetaryCoin mCoin = new MonetaryCoin();
        
        System.out.println(mCoin);
        mCoin.SetValue(0.25);
        System.out.println(mCoin);  
        mCoin.flip();
        System.out.println(mCoin);
        
        MonetaryCoin mCoin2 = new MonetaryCoin(0.10);
        System.out.println(mCoin2);
        System.out.println(mCoin); 
        
        System.out.println("Starting array");
        MonetaryCoin [] myCoins = new MonetaryCoin[5];
        myCoins[0] = new MonetaryCoin();
        myCoins[1] = new MonetaryCoin(0.50);  
        myCoins[2] = new MonetaryCoin();
        myCoins[3] = new MonetaryCoin();
        myCoins[4] = new MonetaryCoin();
        
        myCoins[0].SetValue(0.01);
        myCoins[1].SetValue(0.10);        
        myCoins[2].SetValue(0.05);        
        myCoins[3].SetValue(0.01);        
        myCoins[4].SetValue(0.25);  

        
        for(int count=0; count < myCoins.length; count++)
        {
            System.out.println(myCoins[count]);
        }
    }
    
}
