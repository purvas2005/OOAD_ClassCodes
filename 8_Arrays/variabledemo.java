class A{
    int i=10;
    int j=20;

    void display()
    {
        System.out.println("Class A method.");
    }

}


class B extends A
{
    int i=100;
    int j=200;


    void display()
    {
        System.out.println("Class B method.");
    }
}


class variabledemo {
    public static void main(String[] args) {
        A obj = new B();

        System.out.println(obj.i); // Output: Value of i: 10
        System.out.println(obj.j); // Output: Value of j: 20

            obj.display(); // Output: Class B method
            //method overriding happens
            //because the method is called on the reference variable of type A, but the actual object is of type B, so the display() method of class B is executed.
            //but variable overriding does not happen because variables are accessed based on the reference type, not the actual object type.
            //So, obj.i and obj.j refer to the variables defined in class A, not class B.


            System.out.println(((B)obj).i); // Output: Value of i: 10
            System.out.println(((B)obj).j); // Output: Value of j: 20
            obj.display(); // Output: Class B method
    }
    
}