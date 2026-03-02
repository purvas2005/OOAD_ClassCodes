final class student  
{
    final static String noc = "PESU";  //made it static is accessible to everyone, but not modifiable by everyone (read but not write)
    //by putting final before it, it is now final (immutable), cannot be changed by anyone
    final int srn;
    String name;


    void registration()
    {
        System.out.println("registration........");
    }
}


class ugstudent 
{ 
        //this will thow compile time error because once you declare a class final, you can not inherit from it
    void registration() 
    {
        System.out.println("Ug registration ........");
    }

}



public class demo_4{
    public static void main(String args[])
    {
        ugstudent s1 = new ugstudent();
        s1.registration();

    }

    
}
