public class A
{

    int x;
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
    int x;
    B()
    {
        System.out.println("Class B constructor");
    }

    B(int b)
    {
        System.out.println("Inside parameterized B ctt");
    }
}


class C extends B{

    int x;
    C(int a,int b, int c)
    {
        //System.out.println("Class C constructor");
        //x=a;
        super(a); //pass the value of a to the parent class constructor 
        //the super keyword must always be the first line of the constructor

        y=b;
        z=c;
    }

}



class demo_4
{
    public static void main(String args[])
    {
        C obj=new C(10,20,30);
        System.out.println(obj.x);
        System.out.println(obj.x);
        System.out.println(obj.x);
    }
}


// all the constructors get called in heirarchical order (goes from top most to bottom) {
    

