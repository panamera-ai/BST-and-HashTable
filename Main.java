import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- HashTable Test ---");
        MyHashTable<MyTestingClass, String> table = new MyHashTable<>(100);
        Random rand = new Random();
        for (int i = 0; i < 10000; i++) {
            table.put(new MyTestingClass(rand.nextInt(100000), "Name" + i), "Value" + i);
        }
        table.printBucketSizes();

        System.out.println(" BST Test");
        BST<Integer, String> tree = new BST<>();
        tree.put(5, "Five");
        tree.put(3, "Three");
        tree.put(7, "Seven");
        tree.put(2, "Two");
        tree.put(4, "Four");

        for (var elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }

        System.out.println("Tree size: " + tree.size());
    }
}