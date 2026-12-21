public class Private{
    private int marks = 90;
    public void displayMarks(){
        System.out.println("Student mark: "+marks);
    }
    public static void main(String[] args){
        Private s1 = new Private();

    
        s1.displayMarks();
    }
}