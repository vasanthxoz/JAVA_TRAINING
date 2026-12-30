import java.util.*;
public class Tree_Set {
    public static void main(String[] args) {
        
        TreeSet<Integer> price = new TreeSet<>();
        price.add(9);
        price.add(99);
        price.add(999);
        price.add(9999);
        price.add(99999);
        System.out.println("Original set: "+price);
        System.out.println("Descending order: "+price.descendingSet());
        System.out.println("Smallest price: " + price.first());
        System.out.println("Largest price: " + price.last());
    }
}
  