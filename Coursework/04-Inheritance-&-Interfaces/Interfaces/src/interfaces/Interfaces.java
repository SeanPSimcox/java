package interfaces;

/**
 * The 'Interfaces' class demonstrated sorting an array of 'Person' objects.
 * It initializes an array of people, sorts them by name, and prints the results.
 * 
 * @author Shashoom
 */
public class Interfaces 
{

    /**
     * Entry point of program.
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        Person[] people = new Person[5];
        int n;
        Person temp;
        
        // Initializes people array with sample data
        people[0] = new Person("Cookie Monster", "123-456-7890",
                "Nomnomnom@google.com", "17 Sesame St.",
                "Manhattan" ,"N.Y", "10001");
        people[1] = new Person("Elmo", "123-456-7891",
                "tickle-me@google.com", "18 Sesame St.",
                "Manhattan" ,"N.Y", "10001");
        people[2] = new Person("Bert", "123-456-7892",
                "Darniternie@google.com", "19 Sesame st.",
                "Manhattan" ,"N.Y", "10001");
        people[3] = new Person("Ernie", "123-456-7893",
                "rubberducky@google.com", "20 Sesame St.",
                "Manhattan" ,"N.Y", "10001");
        people[4] = new Person("Big Bird", "123-456-7894",
                "birdstheword@google.com", "21 Sesame St.",
                "Manhattan" ,"N.Y", "10001");
        
        // Print unsorted people
        for(int index = 0; index < people.length; index++)
            System.out.println(people[index]);
        
        // Bubble sort by name (ascending order)
        n = people.length; 
        for (int i = 0; i < n - 1; i++) 
            for (int j = 0; j < n - i - 1; j++) 
                if (people[j].compareTo(people[j + 1])>0) 
                {  
                    temp = people[j]; 
                    people[j] = people[j + 1]; 
                    people[j + 1] = temp; 
                } 
        
        // Print out to seperate sorted from non sorted for readability
        System.out.println("\n__________sorted_____________");
        //  Print sorted people
        for(int index = 0; index < people.length; index++)
            System.out.println(people[index]);
        
    }
    
}
