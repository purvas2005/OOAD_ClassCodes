class student {
    String name;
    int srn;


    void output()
    {
        System.out.println("Name of the student: " + name);
        System.out.println("SRN of the student: " + srn);
    }


    public String toString() // this is called method overriding, where you have a method in the parent class and you override it in the child class.
    //  In this case, we are overriding the toString() method of the Object class, which is the parent class of all classes in Java. 
    // The toString() method is used to return a string representation of the object. 
    // By default, it returns the class name followed by the hash code of the object, but we can override it to return a more meaningful string representation of the object.
    // explicitly we added public here since the toString() method in the Object class is public, so we need to maintain the same access modifier while overriding it.
    
    {
        return "Name: " + name + ", SRN: " + srn;
    }

    //you can promote access privileges while overriding but you cannot demote them. For example, if the parent class method is public, the child class method cannot be protected or private.
}


public class demo_6 {

    public static void main(String[] args)
    {
        student s1 = new student();
        s1.name = "John";
        s1.srn = 12345;
        System.out.println("Address of s1: " + s1); ///works only for primitives, for objects it will print the address of the object in memory

    }
    
}
