public class callbyobject {
    String name;
    static void changeName(callbyobject s){
        
        //changing original
        s.name = "XYZ";
    }
    public static void main(String[] args){
        callbyobject s1 = new callbyobject();
        s1.name = "ABC";
        System.out.println("before:" +s1.name);
        changeName(s1);
        System.out.println("After:" +s1.name);
    }
}

