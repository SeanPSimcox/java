package mycollections;

/**
 *
 * @author speciosr
 * @param <T>
 */
public class Box<T>
{
   private T data;
   private int value;
   private T data2;

    public T getData() 
    {
        return data;
    }

    public void setData(T data) 
    {
        this.data = data;
    }
   

    public Box(T data, int value) 
    {
        this.data = data;
        this.value = value;
    }

    @Override
    public String toString() 
    {
        return "Box{" + "data=" + data + ", value=" + value + '}';
    }
   
   
}
