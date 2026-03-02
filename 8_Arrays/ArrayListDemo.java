//Array list is a resizable array, which can grow as needed. It is part of the Java Collections Framework and provides methods to manipulate the size of the array that is used internally to store the elements.
//  Here is an example of how to use an ArrayList in Java:

//no deloyment component sequence
import java.util.ArrayList;
class ArrayListDemo{
    public static void main(String[] args) {
        // Create an ArrayList of Strings
        ArrayList<String> students = new ArrayList<>();

        // Add elements to the ArrayList
        students.add("Anu");
        students.add("Ravi");
        students.add("Kiran");

        // Print the ArrayList
        System.out.println("Names: " + students);

        // Access an element by index
        System.out.println("First name: " + students.get(0));

        students.remove("Ravi");
        System.out.println("Names after removal: " + students);

        // Check if an element exists
        System.out.println("Contains Charlie? " + students.contains("Charlie"));

        // Get the size of the ArrayList
        System.out.println("Size of names list: " + students.size());
    }
}