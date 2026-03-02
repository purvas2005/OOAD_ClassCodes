class Employee {

    static int count = 0;   // static var(shared)
    String name;
    Employee(String name) 
    {
        this.name = name;
        count++;  // incr when obj is created
    }

    void display() {
        System.out.println("Employee Name: " + name);
    }

    static void showCount() {
        System.out.println("Total Emp= " + count);
    }
}

public class staticcounterdemo {
    public static void main(String[] args) {

        Employee e1 = new Employee("Rahul");
        Employee e2 = new Employee("Aditya");
        Employee e3 = new Employee("Shreya");

        e1.display();
        e2.display();
        e3.display();

        // static method call
        Employee.showCount();
    }
}
