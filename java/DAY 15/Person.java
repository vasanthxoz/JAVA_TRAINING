interface Student{
    void Studying();
}
interface Employee{
    void Working();
}
class Interface implements Student,Employee{
    public void Studying(){
        System.out.println("Student is studying");
    }
    public void Working(){
        System.out.println("Employee is  working");
    }
}
public class Person {
    public static void main(String[] args) {
        Interface i = new Interface();
        i.Studying();
        i.Working();
    }    
}
