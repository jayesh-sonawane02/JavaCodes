package LinkedList;

import java.util.LinkedList;

public class Test {
    public static void main(String[] args) {
        // LinkedList<Double> linkedList = new LinkedList<>();
        // linkedList.add(30.0);
        // linkedList.add(20.5);
        // System.out.println(linkedList);

        // linkedList.remove(Double.valueOf(30.0));
        // System.out.println(linkedList);

        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Apple");
        linkedList.add("Banana");   
        linkedList.add("Cherry");
        System.out.println(linkedList);

        linkedList.remove("Banana");
        System.out.println(linkedList);
    }
}
