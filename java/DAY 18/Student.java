import java.util.*;
class Students{
    
    int id;
    String name;
    int marks;

    Students(int id, String name, int marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}
class NameComparator implements Comparator<Students>{
    public int compare(Students s1, Students s2){
        return s1.name.compareTo(s2.name);
    }

}
public class Student {
    public static void main(String[] args) {
        ArrayList<Students> students = new ArrayList<>();
        students.add(new Students(101,"abc",87));
                                                                     

    }
}
