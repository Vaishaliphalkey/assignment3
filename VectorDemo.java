package assignment;

import java.util.*;

public class VectorDemo {
    public static void main(String[] args) {

        Vector<String> v1 = new Vector<>();
        Vector<String> v2 = new Vector<>(15);
        Vector<String> v3 = new Vector<>(20, 5);

        v1.add("Red");
        v1.add("Blue");
        v1.add("Green");
        v1.add(1, "Yellow");
        v1.remove("Blue");
        v1.remove(0);
        v1.addAll(v3);
        v1.contains("Green");
        v1.get(0);
        v1.set(0, "Black");
        v1.size();
        v1.capacity();
        v1.isEmpty();
        v1.indexOf("Black");
        v1.clear();

        System.out.println("Vector: " + v1);
    }
}
