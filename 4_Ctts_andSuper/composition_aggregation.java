class Address
{
    String city, state;

    Address(String city, String state)
    {
        this.city=city;
        this.state=state;
    }
}


class Student  //aggregation example
{
    int id;
    String name;
    Address address; // Student has an Address, but Address can exist independently of Student

    Student(int id, String name, Address address)
    {
        this.id=id;
        this.name=name;
        this.address=address;
    }


    void displayStudent()
    {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("City: " + address.city);
        System.out.println("State: " + address.state);
    }
}


class Engine  //example of composition
{
    String type;

    Engine(String type)
    {
        this.type=type;
    }

    void start()
    {
        System.out.println("Engine of type " + type + " is starting.");
    }
}


class Car{
    String carName;
    private Engine engine; // Car has an Engine, and Engine cannot exist independently of Car

    Car(String carName)
    {
        this.carName=carName;
        this.engine=new Engine("Petrol"); //Engine created inside the Car class, so it is a part of Car and cannot exist independently
        //this is called a strong dependency, as the Engine is tightly coupled with the Car and cannot exist without it
    }


    void driveCar()
    {
        System.out.println("Car Name " + carName);
        engine.start(); // Car uses the Engine to start, showing the composition relationship
        System.out.println(carName + " is driving.");
    }
}



public class composition_aggregation {

    public static void main(String[] args)
    {

        System.out.println("------ Aggregation Example ------");
        // Aggregation example
        Address addr = new Address("Bengaluru", "Karnataka");
        Student s1 = new Student(101, "Ram", addr);
        s1.displayStudent();

        // Composition example
        System.out.println("------ Composition Example ------");
        Car c1 = new Car("Hyundai Creta");
        c1.driveCar();
    }
    
}

// Aggregation: Object is usually created outside the class and passed to the class through constructor or setter method. 
// The lifecycle of the contained object is not managed by the container class. 
// In the above example, Address is an example of aggregation as it can exist independently of Student.
