import java.util.Stack;

class StackDemo {
    public static void main(String[] args) {
        // Create a Stack of Strings
        Stack<Integer> stack = new Stack<>();

        // Push elements onto the stack
        stack.push(10);
        stack.push(20);
        stack.push(30);

        // Print the stack
        System.out.println("Stack: " + stack);

        // Peek at the top element
        System.out.println("Top element: " + stack.peek());

        // Pop an element from the stack
        int poppedElement = stack.pop();
        System.out.println("Popped element: " + poppedElement);
        System.out.println("Stack after pop: " + stack);

        // Check if the stack is empty
        System.out.println("Is the stack empty? " + stack.isEmpty());

        // Get the size of the stack
        System.out.println("Size of the stack: " + stack.size());

        //use search
        System.out.println("Position of 20 in stack: " + stack.search("20")); // returns the 1-based position of the element from the top of the stack
    }
}