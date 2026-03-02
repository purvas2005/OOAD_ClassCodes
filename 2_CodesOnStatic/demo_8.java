class hello
{
    static int a = m1();

    static{
        System.out.println("In static block");
    }

    static int m1()
    {
        System.out.println("In m1 function");
        return 10;
    }

    
}

class demo_8 {
    public static void main(String[] args) {
        //hello h = new hello();
        System.out.println("Value of a: " + hello.a);
        System.out.println("In main function");
    }
    
}

