class demo
{
    void show(int a)
    {
        System.out.println("Single int method");
    }

    void show(int... a)
    {
        System.out.println("Varargs methosd");
    }

    void show(String... a)
    {
        System.out.println("Varargs methosd for string");
    }

    void show(String a)
    {
        System.out.println("VSingle string methosd");
    }





}


public class demo_6 {
    public static void main(String[] args)
    {
        demo d= new demo();
        d.show(10);
        d.show(10,20,30);
        d.show("Hello world");
        d.show("I","am","inevitable");
       // d.show(); will give compile error because it isnt defined and it needs params
    }
    
}
