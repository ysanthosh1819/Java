import java.util.LinkedList;
import java.util.List;

public class Linkedlist {
    public static void main(String[] args) {
        List<String> linkedList = new LinkedList<>();

        // Add an element to list
        linkedList.add("Dog");
        linkedList.add("Cat");
        linkedList.add("Cow");
        System.out.println("Linked list: " + linkedList);

        String animal = linkedList.get(0);
        System.out.println("Accessed element in linked list: " + animal);

        // change an element
        linkedList.set(2, "Horse");
        System.out.println("Modified linkedlist: " + linkedList);

        // remove an element
        linkedList.remove(1);
        System.out.println("Linked List after removal: " + linkedList);

        // linked list also has specific methods for head/tail operations
        ((LinkedList<String>) linkedList).addFirst("Zebra");
        System.out.println("Linkedlist after addfirst: " + linkedList);
        ((LinkedList<String>) linkedList).addLast("Lion");
        System.out.println("Linkedlist after addlast: " + linkedList);

    }
}