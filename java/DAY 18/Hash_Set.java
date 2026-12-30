import java.util.*;
public class Hash_Set {
    public static void main(String[] args) {
        HashSet<Integer> number = new HashSet();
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
