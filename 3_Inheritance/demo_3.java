class base
{
    int a;

    base()
    {

    }


    base(int a)
    {
        this.a=a;
    }
}


class child extends base{
    int b;
    child()
    {

    }


    child(int a, int b)
    {
        this.a=a;
        this.b=b;
    }

    child(int b)
    {

    }
}


class demo_3
{
    public static void main(String[] args) {
        base bobj=new base(100);
        child cobj=new child (200,300);
    }
}

