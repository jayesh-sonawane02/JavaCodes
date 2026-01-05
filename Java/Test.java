import java.util.LinkedList;

public class Test {
    public static void main(String[] args) {
        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(11);
        linkedList.add(20);
        linkedList.add(30);
        linkedList.add(40);

        System.out.println(linkedList.get(2));
        System.out.println(linkedList);

        linkedList.addFirst(101);
        linkedList.addLast(201);

        System.out.println(linkedList);
        
        System.out.println(linkedList.getFirst());

        linkedList.remove();
        System.out.println(linkedList);
    }
}
