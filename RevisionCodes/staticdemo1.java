class Student {

    // static variable (shared by all objects)
    static String college = "PES University";

    // non-static variable (unique for each object)
    String name;

    // static block (runs only once when class loads)
    static {
        System.out.println("Static block executed (Class Loaded)");
    }

    // constructor
    Student(String name) {
        this.name = name;
    }

    // non-static method
    void display() {
        System.out.println("Name: " + name + ", College: " + college);
    }

    // static method
    static void showCollege() {
        System.out.println("College Name: " + college);
    }
}

public class staticdemo1 {
    public static void main(String[] args) {

        // calling static method without object
        Student.showCollege();

        // creating objects
        Student s1 = new Student("Shreya");
        Student s2 = new Student("Aditya");

        // displaying details
        s1.display();
        s2.display();

        // changing static variable
        Student.college = "PES University";

        System.out.println("\nAfter changing static variable:\n");

        // again displaying
        s1.display();
        s2.display();
    }
}
