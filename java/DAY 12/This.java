public class This {
    
    String name;
    int age;

    This(String name, int age){
        this.name=name;
        this.age=age;
    }

    void display(){
        System.out.println("Student Name: "+ name);
        System.out.println("Student Age: "+age);
    }
    public static void main(String[] args) {
        This s1 = new This("ABC",20);  
        s1.display();
    }
} 