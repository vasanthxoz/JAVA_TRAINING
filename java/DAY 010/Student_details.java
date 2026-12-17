public class Student_details {
    String name;
    int roll_no;
    int mark;
    
    // Creating instance
    void details(){
        System.out.println("Student Name: "+name);
        System.out.println("Roll Number: "+roll_no);
        System.out.println("Mark: "+mark);
    }
    // Creating object
    public static void main(String[] args) {
        Student_details s1 = new Student_details();
        s1.name = "Vasanth";
        s1.roll_no = 15;
        s1.mark = 77;
        s1.details();


    }

}
