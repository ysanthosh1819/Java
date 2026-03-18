import java.util.ArrayList;
import java.util.List;

public class Arraylist {
    public static void main(String[] args) {

        List<String> arrayList = new ArrayList<>();

        // Add elements
        arrayList.add("Dog");
        arrayList.add("Cat");
        arrayList.add("Cow");
        System.out.println("ArrayList: " + arrayList);

        // Access element
        String animal = arrayList.get(0);
        System.out.println("Accessed element in ArrayList: " + animal);

        // Change element
        arrayList.set(2, "Horse");
        System.out.println("Modified ArrayList: " + arrayList);

        // Remove element
        arrayList.remove(1);
        System.out.println("ArrayList after removal: " + arrayList);

        // ArrayList does not have addFirst() and addLast()
        // Instead use index-based add()

        arrayList.add(0, "Zebra"); // add at beginning
        System.out.println("ArrayList after adding at first: " + arrayList);

        arrayList.add("Lion"); // add at last (default)
        System.out.println("ArrayList after adding at last: " + arrayList);
    }
}