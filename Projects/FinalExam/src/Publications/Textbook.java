package Publications;

/**
 *Textbook child class from parent publication class adding a private variable
 * numberChapters and a toString to print out.
 * 
 * @author Shashoom
 */
public class Textbook extends Publication
{
    private final int numberChapters;
    /**
     * Constructor of Textbook 
     * @param numberChapters
     * @param title
     * @param totalPages 
     */
    public Textbook(int numberChapters, String title, int totalPages)
    {
        super (title, totalPages);
        this.numberChapters = numberChapters;
    }

    @Override
    public String toString() {
        return "Textbook{" + "Number of chapters = " + numberChapters + ", Title = " + title + ", Total pages = " + totalPages + '}';
    }
    
}
