class Multilevel{
    void eat(){
        System.out.println("Animal is eating");
    }
}
class Dog extends Animal_{
    void bark(){
        System.out.println("Dog is barking");
    }
}
class puppy extends Dog{
    void weep(){
        System.out.println("Puppy is weeping");

    }
}
public class Multi_Level{
    public static void main(String[] arg) {
        puppy p = new puppy();
        p.eat();
        p.bark();
        p.weep();
    } 
} 
