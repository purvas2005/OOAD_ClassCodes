//It is used before downcasting to check if the object is an instance of a specific class or interface. 
// The instanceof operator returns true if the object is an instance of the specified type (class or subclass or interface)
//  and false otherwise. Here is an example of how to use the instanceof operator in Java:


class Animal
{
    void sound()
    {
        System.out.println("This animal sounds.");
    }
}

class Dog extends Animal
{
    @Override
    void sound()
    {
        System.out.println("The dog barks.");
    }

    void display()
    {
        System.out.println("This is a dog.");
    }
}


public class instanceofdemo {
    public static void main(String[] args) {
        Animal a = new Dog();

        // Method Overriding (Runtime Polymorphism)
        a.sound(); // Output: The dog barks.
        //a.display();


        // Using instanceof to check the type before downcasting
        if (a instanceof Dog) {
            System.out.println("a is an instance of Dog.");
            Dog d = (Dog) a; // Downcasting
            d.display(); // Output: This is a dog.
        }

        if(a instanceof Animal) {
            System.out.println("a is an instance of Animal.");
        }
    }
    
}

