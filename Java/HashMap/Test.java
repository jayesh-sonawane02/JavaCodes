package HashMap;

import java.util.HashMap;

public class Test {
    public static void main(String[] args) {
        HashMap<Integer,String> map = new HashMap<>();
        map.put(10,"Jayesh");
        map.put(11,"Swapnil");
        System.out.println(map);
        System.out.println(map.containsKey(10));
        System.out.println(map.containsValue("Jayesh"));
    }
}
