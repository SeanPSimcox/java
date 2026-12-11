package Animals;

/**
 *
 * @author Shashoom
 */
public class Animal 
{
    protected String name;
    protected int age;

    public Animal(String name, int age) 
    {
        this.name = name;
        this.age = age;
        System.out.println("Animal constuctor");
    }
    
  /*public Animal()
    {
        name = "";
        age = 1;
    }*/

    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public int getAge() 
    {
        return age;
    }

    public void setAge(int age) 
    {
        this.age = age;
    }
    
    @Override
    public String toString()
    {
        String info;
        info = "Animal's name is " + name + " and they are " + age + " years old.";
        return info;
    }
    
}
