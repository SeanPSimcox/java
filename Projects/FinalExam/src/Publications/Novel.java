package Publications;

/**
 *Novel child class from parent publication class adding a private variable genre
 * and a toString print out.
 * 
 * @author Shashoom
 */
public class Novel extends Publication
{
    private final String genre;
    /**
     * Constructor of Novel
     * @param genre description ellaborated.
     * @param title
     * @param totalPages 
     */
    public Novel(String genre, String title, int totalPages)
    {
        super (title, totalPages);
        this.genre = genre;
    }

    @Override
    public String toString() 
    {
        return "Novel{" + "Genre = " + genre + ", Title = " + title + ", Total pages = " + totalPages + '}';
//return "Novel{" + "genre =" + genre + '}';
    }
    
    
}
