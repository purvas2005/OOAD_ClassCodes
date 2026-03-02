//dynamic mehtod dispatching and super keyword
//super keyword is used to refer to the parent class members (variables and methods)
//super keyword can be used to call the parent class constructor
//Say you have a parent class A and a child class B which extends A. Now if you create an object of class B, 
// then the constructor of class A will also get called. Now if you have parameterized constructors in both the classes, 
// then you can use the super keyword to call the parent class constructor

//you can also call parent's methods using super keyword



//super can refer only one level above class

class A
{

    int x=10;
    A()
    {
        System.out.println("Class A constructor");
    }

    A(int a)
    {
        System.out.println("Inside parameterized A ctt");
    }


}


class B extends A{
    int x=20;
    B()
    {
        System.out.println("Class B constructor");
    }

    B(int b)
    {
        System.out.println("Inside parameterized B ctt");
    }


    void printb()
    {

        System.out.println("Print b method");

}
}


class C extends B{

    int x=30;


    void printc()
    {

        System.out.println(x);
        System.out.println(super.x);
        super.printb();

}

}



class demo_5
{
    public static void main(String args[])
    {
        C obj=new C();


        obj.printc();
        //obj.printb();
    }
}



    
