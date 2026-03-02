class Parent {
    Parent(int x) {
        System.out.println("Parent");
    }
}

class Child extends Parent {
    Child() {
        super(10);
        System.out.println("Child");    
     }
}


public class demo_1 {
    public static void main(String[] args) {
        Child c = new Child();
    }
}