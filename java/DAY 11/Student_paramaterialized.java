public class Student_paramaterialized {
    
    String name;
    int age;


    Student_paramaterialized(String n,int a){
        name =n;
        age = a;
    }
    void display(){
        System.out.println("Student Name: "+ name);
        System.out.println("Student Age: "+age);
    }
    public static void main(String[] args) {
        Student_paramaterialized s1 = new Student_paramaterialized("ABC",21);
         Student_paramaterialized s2 = new Student_paramaterialized("XYZ",20);
        s1.display();
        s2.display();
    }
}



