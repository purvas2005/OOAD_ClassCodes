class student
{
    int srn;
    String name;

    student()  //this method is called a constructor
    // whether you define a constructor or not, java provides a default constructor (its zero argument constructor) if you dont define any constructor
    // the default constructor initializes the instance variables to their default values (0 for int, null for String, false for boolean, '\u0000' for char)

    {
        System.out.println("Zero arg constructor");
    }


    student(int x, String y)  //this method is called a parameterized constructor
    {
        srn = x;
        name = y;
        System.out.println("Parameterized constructor");
    }


    student(int x)  //this method is called a parameterized constructor
    {
        srn = x;
        name = "Unknown";
        System.out.println("Single parameter constructor");
    }

    student(student temp)  //this method is called a parameterized constructor
    {
        srn = temp.srn;
        name = temp.name;
        System.out.println("Single parameter  constructor with constructor overloading");
    }

    void display()
    {
        //srn=10;

        int t; // this is a local variable, it is created inside the method and can only be accessed inside the method, it will be destroyed once the method execution is over
        System.out.println("SRN of the Student: " + srn);
        System.out.println("Name of the Student: " + name);

        System.out.println("Value of local variable t: " + t); 
    }



}






class demo_2
{
    public static void main(String[] args)
    {
        student s1; // you created a reference variable here
       
        s1 = new student(); // will call the default constructor or the zero argument constructor
        
        System.out.println("Address of s1: " + s1);

        s1.display(); 

        student s2 = new student(201, "David"); // will call the parameterized constructor
        s2.display();

        student s3=new student(s2); // will give a compile time error since there is no constructor with one argument

    }
}
