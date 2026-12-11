package Publications;

/**
 *Parent class creating title and totalPages protected variables and a toString
 * print out.
 * @author Shashoom
 */
public class Publication 
{
    protected String title;
    protected int totalPages;
    /**
     * Publication constructor
     * @param title
     * @param totalPages 
     */
    public Publication(String title, int totalPages)
    {
        this.title = title;
        this.totalPages = totalPages;
    }
    /**
     * 
     * @return 
     */
    @Override
    public String toString() {
        return "Publication{" + "title=" + title + ", totalPages=" + totalPages + '}';
    }
    
    
}
