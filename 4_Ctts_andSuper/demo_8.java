class A {
    int x = 10;
}

class B extends A {
    int x=100;
}


public class demo_8 {
    public static void main(String[] args)
    {
        B bobj = new B();
        System.out.println(bobj.x); 
        System.out.println(((A)bobj).x);  // typecast bobj to class A type to access the x variable of class A
    }

}
