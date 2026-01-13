package assignment;
import java.util.*;

public class ArrayListDemo {
    public static void main(String[] args) {

       
        ArrayList<String> list1 = new ArrayList<>();
        ArrayList<String> list2 = new ArrayList<>(20);
        ArrayList<String> list3 = new ArrayList<>(Arrays.asList("A", "B", "C"));

      
        list1.add("Apple");
        list1.add("Banana");
        list1.add(1, "Orange");
        list1.remove("Banana");
        list1.remove(0);
        list1.addAll(list3);
        list1.contains("A");
        list1.get(0);
        list1.set(0, "Kiwi");
        list1.size();
        list1.isEmpty();
        list1.indexOf("Kiwi");
        list1.lastIndexOf("C");
        list1.clear();
        list1.addAll(list3);
        list1.toArray();

        System.out.println("ArrayList: " + list1);
    }
}
