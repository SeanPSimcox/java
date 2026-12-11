package inclassinterfaces;

/**
 *
 * @author Shashoom
 */
public class RationalNumber implements Comparable
{
    private int num;
    private int dom;

    /**
     * 
     * @param num
     * @param dom
     */
    public RationalNumber(int num, int dom) 
    {
        if(dom == 0)
        {
            dom = 1;
        }
        else if(dom < 0)
        {
            dom = Math.abs(dom);
            num *= -1;
        }
        
        this.num = num;
        this.dom = dom;
        
        reduce();
    }
    
    /*
     * 
     */
    private void reduce()
    {
        int common;
        
        common = gcd(num, dom);
        
        num = num / common;
        dom = dom / common;
    }
    
    public RationalNumber reciprocal()
    {
        RationalNumber temp = new RationalNumber(dom, num);
        return temp;
    }
    
    /*
     * 
     * @param num
     * @param dom
     * @return 
     */
    private int gcd(int num, int dom)
    {
        int common = 0;
        
        if(dom ==0)
            common = num;
        else
            common = gcd(dom, num%dom);
        
        common = Math.abs(common);
        
        return common;
    }

    @Override
    public String toString() 
    {
        return "RationalNumber{" + num + "/" + dom + "}";
    }
    
    public RationalNumber add (RationalNumber obj)
    {
        RationalNumber temp = null;
        RationalNumber temp2, temp3;
        temp2 = new RationalNumber(this.num, this.dom);
        temp3 = new RationalNumber(obj.num, obj.dom);
        
        if(obj.dom != this.dom)
        {
            temp2.dom *= obj.dom;
            temp2.num *= obj.num;
            temp3.dom *= this.dom;
            temp3.num *= this.dom;
        }
        temp = new RationalNumber(temp2.num + temp3.num, temp2.dom);
        
        return temp;
    }
    
    public RationalNumber subtract (RationalNumber obj)
    {
        RationalNumber temp = null;
        RationalNumber temp2, temp3;
        temp2 = new RationalNumber(this.num, this.dom);
        temp3 = new RationalNumber(obj.num, obj.dom);
        
        if(obj.dom != this.dom)
        {
            temp2.dom *= obj.dom;
            temp2.num *= obj.num;
            temp3.dom *= this.dom;
            temp3.num *= this.dom;
        }
        
        temp = new RationalNumber(temp2.num - temp3.num, temp2.dom);
        
        return temp;
    }
    
    public RationalNumber multiply (RationalNumber obj)
    {
        RationalNumber temp = null;
        
        temp = new RationalNumber(this.num * obj.num,
                                  this.dom * obj.dom);
        
        return temp;
    }
    
    public RationalNumber divide (RationalNumber obj)
    {
        RationalNumber temp = null;
        
        temp = obj.reciprocal();
        temp = this.multiply(temp);
        
        return temp;
    }

    @Override
    public int compareTo(Object o) 
    {
       RationalNumber temp = (RationalNumber)o;
       int result = 0;
       double cal1, cal2;
       
       cal1 = ((double)this.num)/this.dom;
       cal2 = ((double)temp.num)/temp.dom;
       
       if(cal1 == cal2)
           result = 0;
       else if (cal1 < cal2)
           result = -1;
       else // if (cal1 > cal2)
           result = 1;
       
       return result;
    }
    
}
