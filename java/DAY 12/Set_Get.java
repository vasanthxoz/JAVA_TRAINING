public class Set_Get {
    private  String name;
    private int marks;

    // Setter method for name
    public void setName(String name){
        this.name = name;
    }

    // Getter method for name
    public String getName( ){
        return name;
    }

    // Setter method for marks
    public void setMarks(int marks){
        if(marks >= 0 && marks<=100){
            this.marks = marks;
        }
        else{
            System.out.println("Invalid Marks");
        }
    }

    // Getter method for marks
    public int getMarks(){
        return marks;
    }
    public static void main(String[] args) {
        Set_Get s1 = new Set_Get();
        s1.setName("ABC");
        s1.setMarks(77);
        System.out.println("Name: " +s1.getName());
        System.out.println("Mark: "+s1.getMarks());
    }

}
