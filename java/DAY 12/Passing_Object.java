public class Passing_Object {
    String name ="ABC";
    void display(){
        System.out.println(name);
    }
    void show(Passing_Object s){
        s.display();
    }
    void callDisplay(){

        // Passing current object
        show(this);
    
    }
    public static void main(String[] args) {
        Passing_Object s1 = new Passing_Object();
        s1.display();
    }
}
