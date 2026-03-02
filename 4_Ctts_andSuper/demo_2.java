class A
{

    A(int a, int b)
    {
        System.out.println("Inside param ctt");
    }

}


class B extends A{
    B()
    {
        System.out.println("Class B constructor");
    }

    B(int a, int b)
    {
        System.out.println("Inside param ctt");
    }

}


class C extends B{
    C()
    {
        System.out.println("Class C constructor");
    }

    C(int a, int b)
    {
        System.out.println("Inside param ctt");
    }

}



class demo_2
{
    public static void main(String args[])
    {
        C obj=new C(1,2);
    }
}


// all the constructors get called in heirarchical order (goes from top most to bottom)

