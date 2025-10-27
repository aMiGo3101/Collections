package LinkedList;

import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList<String> fruits = new LinkedList<>();
        fruits.add("Apple");
        fruits.add("Cherry");
        fruits.add("Banana");

        System.out.println(fruits);
        fruits.addFirst("Potatoes");
        fruits.addFirst("Currant");
        System.out.println(fruits);

        fruits.remove("Banana");
        fruits.remove(3);
        fruits.removeFirst();
        fruits.removeLast();
        System.out.println(fruits);

        System.out.println("Iterating over LinkedList:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

    }
}
