package LinkedList;

import java.util.LinkedList;

public class StackExample{
    public static void main(String[] args) {
        LinkedList<Integer> stack = new LinkedList<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        System.out.println("Stack after pushing elements: " + stack);

        int poppedElement = stack.pop(); // removes the top element
        System.out.println("Popped element: " + poppedElement);
        System.out.println("Stack after popping: " + stack);

        int top = stack.peek();
        System.out.println("Top element of the stack: " + top);

        System.out.println("Iterating over the stack:");
        for (int element : stack) {
            System.out.println(element);
        }
    }
}
