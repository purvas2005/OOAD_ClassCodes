abstract class Figure
{
    double dim1, dim2;
    Figure(double a, double b)    {
        dim1 = a;
        dim2 = b;   
    }
    abstract double findArea();

}

class Rectangle extends Figure
{
    Rectangle(double a, double b)    {
        super(a, b);
    }  
    double findArea()   {
        System.out.println("Inside rectangle area.");
        return dim1 * dim2;
    }
}


class Triangle extends Figure
{
    Triangle(double a, double b)    {
        super(a, b);
    }
    double findArea()   {
        System.out.println("Inside triangle area.");
        return dim1 * dim2 * 0.5;
    }
}

public class demo_1
{
    public static void main(String args[])
    {
        Figure figRef;
        Rectangle r = new Rectangle(2,3);
        figRef = r;
        System.out.println("Area is " + figRef.findArea());
        Triangle t = new Triangle(2,3);
        figRef = t;
        System.out.println("Area is " + figRef.findArea());
    }
}