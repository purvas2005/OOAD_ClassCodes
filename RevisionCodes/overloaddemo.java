class overloaddemo
{

void add()
{
 System.out.println("No param add");
}

void add(int p)
{
System.out.println("one param add sum= "+p);
}

void add(int p, int q)
{
System.out.println("2 param add sum= "+(p+q));
}

public static void main(String args[])
{
overloaddemo d1=new overloaddemo();
d1.add();
d1.add(10);
d1.add(10,20);
}
}
