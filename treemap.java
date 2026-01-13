package assignment;

import java.util.*;

public class treemap{
    public static void main(String[] args) {

        TreeMap<Integer, String> t1 = new TreeMap<>();
        TreeMap<Integer, String> t2 = new TreeMap<>(Collections.reverseOrder());
        TreeMap<Integer, String> t3 = new TreeMap<>(t1);

        t1.put(1, "One");
        t1.put(2, "Two");
        t1.put(3, "Three");
        t1.remove(2);
        t1.containsKey(3);
        t1.containsValue("One");
        t1.get(3);
        t1.size();
        t1.isEmpty();
        t1.replace(1, "ONE");
        t1.putIfAbsent(4, "Four");
        t1.firstKey();
        t1.lastKey();
        t1.keySet();
        t1.values();
        t1.entrySet();
        t1.clear();

        System.out.println("TreeMap: " + t1);
    }
}
