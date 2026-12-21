public class Student {
    String name;
    int age;

    void display(){
        System.out.println("Student Name: "+ name);
        System.out.println("Student Age: "+age);
    }
    public static void main(String[] args) {
        Student s1 = new Student();  
        s1.display();
    }
}