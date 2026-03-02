interface tasks
{
    void task1();
    void task2();
    int x=100; // this is a static variable because it is defined in an interface and it is final by default
    default void defaultmethod()
    //have to define method body for default method in interface
    // because it is not an abstract method like task1 and task2
    {
        System.out.println("default method");
    }
}


interface submission
{
    default void submitreport()
    {
        System.out.println("Submitting report");
    }
}
// access specifier here is just public
// we can also use default but not private or protected because they are not accessible outside the class
class student implements tasks,submission
{
    
    int srn;

    void instancemethod()
    {
        System.out.println("Instance method");
    }
    public void task1()  //this will override the task1 method of the tasks interface
    //  because we are implementing the tasks interface in the student class
    //but ot will throw error without 'public' access specifier 
    // because the task1 method in the tasks interface is public 
    // and we are trying to override it with default access specifier which is not allowed
    //default is literally the name and not a keyword in java 
    // it is the access specifier which is used when we do not specify any access specifier for a method or variable
    //the permissions it has are package-private which means it is accessible only within the same package
    {
        System.out.println("Overriding Task 1");
    }

    public void task2()
    {
        System.out.println("Overriding Task 2");
    }

    public void defaultmethod()
    {
        System.out.println("Overriding default method");
    }

    public void submitreport()
    {
        System.out.println("Overriding submit report method");
    }


}

public class demo_2
{
    public static void main(String[] args) {
        student s1 = new student();
        // s1.srn = 123;
        // System.out.println("SRN: " + s1.srn);
        // s1.instancemethod();
        // s1.task1();
        // s1.task2();

        tasks t1;
        t1=s1;
        //when you do this, basically you are upcasting the student object to the tasks interface reference variable
        // this is called upcasting because we are converting a subclass object to a superclass reference variable
        // in this case, student is the subclass and tasks is the superclass (interface)
        // we can only access the methods of the tasks interface through the reference variable t1
        // we cannot access the instance variable srn or the instancemethod() through the reference variable t1 because they are not defined in the tasks interface
        //t1 can still access the overridden methods task1() and task2() because they are defined in the tasks interface and implemented in the student class
        //also task1 and task2 are static by default in the tasks interface because they are not defined as instance methods in the student class
        t1.task1();
        t1.task2();
        //t1.instancemethod(); // this will throw error because the instancemethod is not defined in the tasks interface
        // we are trying to access it through the reference variable of the tasks interface

        System.out.println("Var in interface: " + tasks.x); 
        System.out.println("Var in interface: " + student.x);// we can access the static variable x of the tasks interface using the interface name
        //student.x=101; //this will throw error because x is a final variable and we cannot change its value

        //student.defaultmethod(); 
        //this throws error because defaultmethod is not a static method and we are trying to access it through the class name student

        t1.defaultmethod(); // we can access the default method of the tasks interface through the reference variable t1 because it is overridden in the student class
        s1.submitreport(); // we can access the default method of the submission interface through the class name student because it is overridden in the student class
    }

}