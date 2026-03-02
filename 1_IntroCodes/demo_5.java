class sample
{
    void add()
    {
        System.out.println("In no arg function");
    }

    void add(int p)
    {
        System.out.println("In one arg function");
    }

        void add(int p, int q)
        {
            System.out.println("In two arg function");
        }
    
        void add(double p, double q)
        {
            System.out.println("In two arg function with double parameters");
        }
}


// this is called function overloading, where you have multiple functions with the same name but different parameters. The compiler will determine which function to call based on the number and type of arguments passed to the function.
// It is an example of compile time polymorphism, where the function to be called is determined at compile time based on the arguments passed to the function. It is also an example of method overloading, where you have multiple methods with the same name but different parameters in the same class.


class demo_5 {
    public static void main(String[] args)
    {
        sample s = new sample();
        s.add(); // calls the no arg function
        s.add(10); // calls the one arg function
        s.add(10, 20); // calls the two arg function with int parameters
        s.add(10.5, 20.5); // calls the two arg function with double parameters
    }

    
}
