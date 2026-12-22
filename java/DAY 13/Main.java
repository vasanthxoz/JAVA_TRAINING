class Collage{
    String Collage = "NGP Collage";
    void displayCollage(){
        System.out.println(Collage);
    }
}
class Student extends Collage{

}
class Teacher extends Collage{

}

public class Main{
    public static void main(String[] args) {
        Student s = new Student();
        Teacher t = new Teacher();
        s.displayCollage();
        t.displayCollage();
    }
}