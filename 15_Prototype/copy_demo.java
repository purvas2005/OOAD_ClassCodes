class demo {
    int x;

    demo(int x) {
        this.x = x;
    }
}




class copy_demo {
    public static void main(String[] args) {
        demo d1 = new demo(10);
        System.out.println("d1: " + d1.hashCode());

        demo d2 = d1;  // Shallow copy


        System.out.println("d2: " + d2.hashCode());

        System.out.println("d1 value: " + d1.x);
        System.out.println("d2 value: " + d2.x);

        d2.x++;

        System.out.println("After modifying d2:");
        System.out.println("d1 value: " + d1.x);
        System.out.println("d2 value: " + d2.x);



        demo d3 = d1;  // Deep copy
        System.out.println("d3: " + d3.hashCode());
        System.out.println("d3 value: " + d3.x);




    }
}
