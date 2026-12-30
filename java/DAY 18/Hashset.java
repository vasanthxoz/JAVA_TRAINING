import java.util.*;
public class Hashset {
    public static void main(String[] args) {
        HashSet<String> course = new HashSet();
        course.add("Python");
        course.add("Java");
        course.add("Python");
        course.add("C");
        course.add("C++");
        System.out.println("Original set: "+course);
        System.out.println("Size of the  set: "+course.size());
        System.out.println(course.contains("Python"));
        course.remove("C");
        System.out.println("After removing the course: "+course);
        

    }
}
