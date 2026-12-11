package iface;

/**
 * An interface for comparing objects of type T.
 * Implementing classes should provide a method to check equality.
 * 
 * @author Shashoom
 * 
 * @param <T> The type of objects being compared.
 */
public interface Comparing<T>
{

    /**
     * Checks whether the current object is equal to the specified other object.
     * 
     * @param other The other object to compare with.
     * 
     * @return 'true' if the objects are equal, otherwise 'false/
     */
    public boolean isEqual(T other);
}
