public class Student{
    public static <T,U> void display(T name, U mark){
        System.out.println("Student name: "+name);
        System.out.println("Student mark: "+mark);
    }
    public static void main(String[] args){
        display("Arun",77);
        display("Arjun",92);
    }
}