class student
{
    int srn;
    String name;


    final void registration()
    {
        System.out.println("registration........");
    }
}


class ugstudent extends student 
    void registration() // this will throw compile time error becase registartion method is a final method, and we cant override a final method
    {
    {
        System.out.println("Ug registration ........");
    }
}



public class demo_3 {
    public static void main(String args[])
    {
        ugstudent s1 = new ugstudent();
        s1.registration();

    }

    
}
