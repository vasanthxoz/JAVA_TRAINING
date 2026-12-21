 class Acess_modifiers {
    private int salary = 30000;
    int age = 20;
    protected String dept = "IT";
    public String name = "xyz";

    public void displayDetails(){
        System.out.println(salary);
        System.out.println(age);
        System.out.println(dept);
        System.out.println(name);
    }
}
public class Main{
    public static void main(String[] args) {
        Acess_modifiers a = new Acess_modifiers();
        a.displayDetails();
        System.out.println("Name: "+a.name);
        System.out.println("Age: "+a.age);
        System.out.println("Department: "+a.dept);
     
        
    }
}