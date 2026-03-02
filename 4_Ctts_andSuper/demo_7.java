class A {

    int x=10;
    void show() {
        System.out.println("A");
    }
}



class B extends A {

    int y=20;
    @Override
    void show(int x) {
        System.out.println("B");
    }
}



public class demo_7 {

    public static void main(String[] args) {
        A aobj= new A();
        aobj.show(); // This will call the show method of class A
        System.out.println(aobj.x); // This will print 10
        B bobj = new B();
        bobj.show(4); // This will call the show method of class B
        System.out.println(bobj.x); // This will print 10, inherited from class A
        System.out.println(bobj.y); // This will print 20, specific to class B




        aobj=bobj; // Upcasting: B object is assigned to A reference
        aobj.show(); // This will call the show method of class B due to dynamic method dispatch aka runtime polymorphism
        System.out.println(aobj.x); // This will print 10, inherited from class A
        //System.out.println(aobj.y); // This will cause a compile-time error because the reference type A does not have access to y
    }   
    
}
