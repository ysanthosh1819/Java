import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorIterable {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");

        System.out.println("Iterating using for-each loop:");
        for (String name : names) {
            System.out.println(name);
        }

        System.out.println("\nIterating using explicit iterator:");
        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            String name = iterator.next(); // get current element
            System.out.println(name);
            if (name.equals("Bob")) {
                iterator.remove(); // safely remove "Bob"
            }
        }

        System.out.println("\nList after removal using iterator: " + names);
    }
}