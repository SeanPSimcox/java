package mobileserviceprovider;

/**
 *
 * @author Shash
 */
public class ServicePlan 
{
    private final double PKGA_PRICE_PER_MONTH = 39.99;
    private final int PKGA_MINUTES = 450;
    private final double PKGA_EXTRA_MINUTES = 0.45;
    
    private final double PKGB_PRICE_PER_MONTH = 59.99;
    private final int PKGB_MINUTES = 900;
    private final double PKGB_EXTRA_MINUTES = 0.40;
    
    private final double PKGC_PRICE_PER_MONTH = 69.99;
    
    private String currentPkg;
    private int minUsed;
    
    public String getCurrentPkg() 
    {
        return currentPkg;
    }

    public void setCurrentPkg(String currentPkg) 
    {
        this.currentPkg = currentPkg;
    }


    public int getMinUsed() 
    {
        return minUsed;
    }

    public void setMinUsed(int minUsed) 
    {
        this.minUsed = minUsed;
    }

    public void Calculate()
    {
        
        if ("A".equalsIgnoreCase(this.currentPkg))
        {
            if(this.minUsed <= PKGA_MINUTES)
            {
                System.out.println("Your total for this month is: " + PKGA_PRICE_PER_MONTH);
            }
            else
            {
                double overage = ((this.minUsed - PKGA_MINUTES) * PKGA_EXTRA_MINUTES) + PKGA_PRICE_PER_MONTH;
                System.out.println("Your total for this month is: " + overage);
            }
        }                        
        else if ("B".equalsIgnoreCase(this.currentPkg))
        {
            if(this.minUsed <= PKGB_MINUTES)
            {
                System.out.println("Your total for this month is: " + PKGB_PRICE_PER_MONTH);
            }
            else
            {
                double overage = ((this.minUsed - PKGB_MINUTES) * PKGB_EXTRA_MINUTES) + PKGB_PRICE_PER_MONTH;
                System.out.println("Your total for this month is: " + overage);
            }
        }
        else if ("C".equalsIgnoreCase(this.currentPkg))
        {
            System.out.println("Your total for this month is: " + PKGC_PRICE_PER_MONTH);
        }  
        
        upgradeOption();   
        
    }
    
    private void upgradeOption()
    {
        if ("A".equalsIgnoreCase(this.currentPkg))
        {
            if (PKGA_MINUTES + 50 < this.minUsed)
            {
                System.out.println("It is suggested to upgrade your plan to Package B");
            }
            else if (PKGB_MINUTES + 25 < this.minUsed)
            {
                System.out.println("It is suggested to upgrade your plan to Package C");
            }
        }    
        else if ("B".equalsIgnoreCase(this.currentPkg))
        {
            if (PKGB_MINUTES + 25 < this.minUsed)
            {
                System.out.println("It is suggested to upgrade your plan to Package C");
            }
        }
    }
}  

