class base
{
    int a=10;
}


class child  extends base
{
    int b=20;

}

class demo_1
{
    public static void main(String[] args) {
        child c=new child();
        System.out.println(c.a);
        System.out.println(c.b);

        base bobj=new base();
        System.out.println(bobj.a);
        //System.out.println(bobj.b);           // error because b is not present in base class
    }
}