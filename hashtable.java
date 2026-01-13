package assignment;

import java.util.*;

public class hashtable {
    public static void main(String[] args) {

        Hashtable<Integer, String> table1 = new Hashtable<>();
        Hashtable<Integer, String> table2 = new Hashtable<>(15);
        Hashtable<Integer, String> table3 = new Hashtable<>(20, 0.75f);

        table1.put(1, "A");
        table1.put(2, "B");
        table1.put(3, "C");
        table1.remove(2);
        table1.containsKey(1);
        table1.containsValue("A");
        table1.get(1);
        table1.size();
        table1.isEmpty();
        table1.replace(1, "AA");
        table1.putIfAbsent(4, "D");
        table1.keySet();
        table1.values();
        table1.entrySet();
        table1.clone();
        table1.clear();

        System.out.println("Hashtable: " + table1);
    }
}
