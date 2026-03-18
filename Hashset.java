import java.util.HashSet;
import java.util.TreeSet;
import java.util.Set;

public class Hashset {
    public static void main(String[] args) {
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Mango");
        hashSet.add("Apple");
        hashSet.add("Banana");
        hashSet.add("Mango");
        hashSet.add("Cherry");
        hashSet.add(null);
        System.out.println("Hash set Elements (unordered): " + hashSet);

        Set<String> treeSet = new TreeSet<>();
        treeSet.add("Mango");
        treeSet.add("Apple");
        treeSet.add("Banana");
        treeSet.add("Mango");
        treeSet.add("Cherry");

        System.out.println("\nTreeset elements (sorted): " + treeSet);
        System.out.println("Does treeset contain 'Banana' ? " + treeSet.contains("Banana"));

        System.out.println("First element in treeset: " + ((TreeSet<String>) treeSet).first());

    }
}
