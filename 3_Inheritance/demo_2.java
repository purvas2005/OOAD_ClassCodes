//code to demo multilevel inheritance

class base
{
    int a=10;
    static int s=50; //static variables are also inherited

    void baseclass()
    {
        System.out.println("Base class method");
    }
}


class child  extends base
{
    int b=20;

    void childclass()
    {
        System.out.println("Child class method");
    }



}

class child1 extends base
{
    int c=30;
}


class subchild extends child
{
    int d=40;
}

class demo_2
{
    public static void main(String[] args) {
        child c=new child();
        System.out.println(c.a);
        System.out.println(c.b);
        c.childclass();
        c.baseclass();
        
        //System.out.println(c.c);

        //System.out.println(c.d);

        //System.out.println(c.s);



        base bobj=new base();
        System.out.println(bobj.a);

        bobj.baseclass();


        base cobj=new child();
        cobj.baseclass();
        //cobj.childclass();   //why did this throw error?



        //bobj.childclass(); //error
        //System.out.println(bobj.b);           // error because b is not present in base class
    }
}


// If you create base cobj=new child() 