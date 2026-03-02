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

        System.out.println(x);
        System.out.println(super.x);

}
}


class C extends B{

    int x=30;
    // C(int a,int b, int c)
    // {
    //     //System.out.println("Class C constructor");
    //     //x=a;
    //     super(a); //pass the value of a to the parent class constructor 
    //     //the super keyword must always be the first line of the constructor

    //     // y=b;
    //     // z=c;


    // }

    void printc()
    {

        System.out.println(x);
        System.out.println(super.x);

}

}



class demo_4
{
    public static void main(String args[])
    {
        C obj=new C();
        // System.out.println(obj.x);
        // System.out.println(obj.x);
        // System.out.println(obj.x);

        obj.printc();
        obj.printb();
    }
}


// all the constructors get called in heirarchical order (goes from top most to bottom) {
    
