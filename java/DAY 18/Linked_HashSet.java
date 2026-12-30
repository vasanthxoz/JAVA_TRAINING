import java.util.*;
public class Linked_HashSet {
    public static void main(String[] args) {
        LinkedHashSet<Integer> number = new LinkedHashSet();
        number.add(10);
        number.add(20);
        number.add(30);
        number.add(20);
        number.add(40);
        number.add(10);

        System.out.println(number);
        System.out.println(number.size());
    }
}
