import java.util.Arrays;

public class Array_Demo {
    public static void main(String[] args) {
        int[] marks = {85, 90, 78, 92};

        // Print the original array
        System.out.println("First element: " + marks[0]);
        System.out.println("Array length: " + marks.length);
        System.out.println("Original array: " + (marks));
        System.out.println("Original array (using Arrays.toString): " + Arrays.toString(marks));

        System.out.println("All elements in the array:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println(marks[i]);

    }
    
}

}
