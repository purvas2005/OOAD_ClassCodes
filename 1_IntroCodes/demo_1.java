class student
{
    int srn;
    String name;
    boolean status;
    char section;

    void display()
    {
        System.out.println("SRN of the Student: " + srn);
        System.out.println("Name of the Student: " + name);
        System.out.println("Status of the Student: " + status);
        System.out.println("Section of the Student: " + section);
    }

}

class demo_1
{
    public static void main(String[] args)
    {
        student s1; // you creeated a reference variable here
        student s2;
        //object has not been created yet, you are just creating reference variables

        //now if you do:
        // s2=s1; // this will give a compile time error since s1 is not initialized to any object


        s1 = new student(); // you created an object here
        s2=s1; // it will work now since s1 is initialized to an object


        //initializing the variables of s1
        s1.srn = 101;
        s1.name = "Alice";
        s1.status = true;
        s1.section = 'A';

        s1.display();  //since you didnt initialize the variables, default values will be printed, which are 0 for int and null for String and false for boolean and '\u0000' (empty) for char
        s2.display(); // this will give a null pointer exception since s2 is not initialized to any object

        s2.srn = 102;
        s2.name = "Bob";
        s2.status = false;
        s2.section = 'B';

        s1.display(); // now since s1 and s2 are pointing to the same object, changes made through s2 will reflect in s1
        s2.display();

        System.out.println("Address of s1: " + s1);
        System.out.println("Address of s2: " + s2); // both will print the same address

        //in java we dont have pointers like in C/C++, but reference variables act like pointers

        //now if we do:

        s2=new student(); // now s2 is pointing to a new object
        s2.srn = 103;
        s2.name = "Charlie";
        s2.status = true;
        s2.section = 'C';

        s1.display(); // s1 will remain unchanged
        s2.display(); // s2 will print the new values

    }
}
