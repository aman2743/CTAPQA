package JavaCollectionFramewordCode;
import java.util.LinkedList;
import java.util.Stack;
import java.util.Vector;

public class LinkedListCode{
    public static void main(String[] args) {
        LinkedList<String> linkedList = new LinkedList<>();

        // Adding elements to the LinkedList
        linkedList.add("Aman");
        linkedList.add("Kumar");
        linkedList.add("Java");
        linkedList.add("LinkedList");
        linkedList.addFirst("Rohan");
        linkedList.addLast("End");

        // Displaying the LinkedList
        System.out.println("LinkedList: " + linkedList.toString());

        // Accessing elements in the LinkedList
        String firstElement = linkedList.getFirst();
        String lastElement = linkedList.getLast();
        System.out.println("First Element: " + firstElement);
        System.out.println("Last Element: " + lastElement);

        // Removing elements from the LinkedList
        linkedList.removeFirst();
        linkedList.removeLast();
        System.out.println("LinkedList after removing first and last elements: " + linkedList);

    }
}
