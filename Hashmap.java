package assignment;

import java.util.*;

public class Hashmap {
    public static void main(String[] args) {

        HashMap<Integer, String> map1 = new HashMap<>();
        HashMap<Integer, String> map2 = new HashMap<>(20);
        HashMap<Integer, String> map3 = new HashMap<>(20, 0.75f);

        map1.put(1, "One");
        map1.put(2, "Two");
        map1.put(3, "Three");
        map1.remove(2);
        map1.containsKey(3);
        map1.containsValue("One");
        map1.get(1);
        map1.size();
        map1.isEmpty();
        map1.replace(1, "ONE UPDATED");
        map1.putIfAbsent(4, "Four");
        map1.keySet();
        map1.values();
        map1.entrySet();
        map1.clear();

        map1.putAll(map2);

        System.out.println("HashMap: " + map1);
    }
}
