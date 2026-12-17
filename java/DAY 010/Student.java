public class Student {
    String name;
    String State;

    // Static method
    static void displaycollage() {
        System.out.println("NGP collage");
    }

    // Instance method
    void displayName() {
        System.out.println("Student Name: " + name);
        System.out.println("State State: " + State);
    }

    public static void main(String[] args) {

        // Calling static method
        Student.displaycollage();
        
        // Creating object
        Student s1 = new Student();
        s1.name = "Vasanth";
        s1.State = "Tamil Nadu";

        // Calling instance method
        s1.displayName();

    }
}