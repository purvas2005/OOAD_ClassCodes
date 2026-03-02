abstract class A {
    int a;

    A(int a)
    {
        this.a = a;
        System.out.println("Param arg base class constructor");

    }

    A()
    {
        System.out.println("Zero arg base class constructor");
    }



    abstract void display();
    void print() {
        System.out.println("Hello");
    }
}

// ypu can have non abstract methods in an abstract class, but you cannot create objects of an abstract class
//  you have to create objects of the child class which implements the abstract method of the parent class
// you cant have a abstract method in a non abstract class, but you can have a non abstract method in an abstract class

class B extends A {
int b;

B(int a, int b)
{
    super(a);  //calls the zero arg constructor of the base class, if you dont write it, it will be called by default
    //if zero arg constructor is not present in the base class, then you have to call the parameterized constructor of the base class using super
    // otherwise, you will get a compile time error
    this.b = b;
}
@Override
void display() {
    System.out.println("overriden display");
}

}

public class demo_2 {
    public static void main(String args[]) {
       A ref;
       B bobj = new B(10,20);
         ref = bobj;  //upcasting
         System.out.println("hello");
    
}

}


//final keyword prevents from overriding and that it can't be altered in any way