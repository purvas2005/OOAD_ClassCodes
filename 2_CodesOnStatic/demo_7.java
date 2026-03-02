class student
{
    static int count=0;
    static int checkvar;  //static variables also have default values, for int it is 0, for String it is null, for boolean it is false, for char it is '\u0000'
    student()
    {
        count=count+1;
        System.out.println("Count of students: " + count);
    }
}

class demo_7 {
    public static void main(String[] args)
    {
        student s1 = new student();
        student s2 = new student();
        student s3 = new student();
        System.out.println("Value of static variable checkvar: " + s1.checkvar);
        
    }


}
