package util;

/**
 *
 * @author Shashoom
 */
public class MyDate 
{
    private String year;
    private String month;
    private String day;

    public MyDate(String year, String month, String day) 
    {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    @Override
    public String toString() 
    {
        return "\nMyData{" + "year=" + year + ", month=" + month + 
                ", day=" + day + '}';
    }
    
    
}
