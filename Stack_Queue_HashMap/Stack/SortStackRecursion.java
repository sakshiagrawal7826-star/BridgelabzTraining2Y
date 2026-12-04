
import java.util.Stack;

public class SortStackRecursion {

    // Insert element at correct position
    static void sortedInsert(Stack<Integer> stack, int x) {

        if (stack.isEmpty() || stack.peek() <= x) {
            stack.push(x);
            return;
        }

        int temp = stack.pop();

        sortedInsert(stack, x);

        stack.push(temp);
    }

    // Sort stack using recursion
    static void sortStack(Stack<Integer> stack) {

        if (stack.isEmpty()) {
            return;
        }

        int x = stack.pop();

        sortStack(stack);

        sortedInsert(stack, x);
    }

    
    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        stack.push(30);
        stack.push(10);
        stack.push(50);
        stack.push(20);
        stack.push(40);

        System.out.println("Original Stack: " + stack);

        sortStack(stack);

        System.out.println("Sorted Stack: " + stack);
    }
}
