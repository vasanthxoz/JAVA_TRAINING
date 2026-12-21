public class Constructor_Overloading {
    String name;
    int age;
    String dept;

    // Constructor 
    Constructor_Overloading(){
        name = "Unknown";
        age = 0;
        dept = "not assigned";
    }

    // Constructor with 1 parameter
    Constructor_Overloading(String n){
        name = n;
        age = 20;
        dept = "CSE";
    }

    // Constructor with 2 parameter

    Constructor_Overloading(String n, int a){
        name = n;
        age = a;
        dept ="CSE";

    }

    // Constructor with  3 parameter

    Constructor_Overloading(String n,int a, String d){
        name = n;
        age = a;
        dept = d;
    }

    void display(){
        System.out.println("Student Name: "+ name);
        System.out.println("Student Age: "+age);
        System.out.println("Department: "+dept);
    }
    public static void main(String[] args) {
    Constructor_Overloading s1 = new Constructor_Overloading(); 
    Constructor_Overloading s2 = new Constructor_Overloading("ABC");  
    Constructor_Overloading s3 = new Constructor_Overloading("ABC",20); 
    Constructor_Overloading s4 = new Constructor_Overloading("ABC",20,"AIDS"); 
        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}