import java.util.*;
public class Subject {
    public static void main(String[] args) {
        ArrayList<String> subject = new ArrayList<>();
        subject.add("Java");
        subject.add("Python");
        subject.add("Maths");
        subject.add("Tamil");
        subject.add("Linear Algebra");

        ListIterator<String> itr = subject.listIterator();
        System.out.println("Subject in forward direction");
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        System.out.println("Subject in backward direction");

        while(itr.hasPrevious()){
            System.out.println(itr.previous());

        }
    }
}

