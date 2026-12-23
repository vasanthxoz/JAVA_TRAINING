class Animal_{
    void sound(){
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal_{
    
    @Override
    void sound(){
        System.out.println("Dog barks");
    }
}
class Cat extends Animal_{
    @Override
    void sound(){
        System.out.println("Cat meows");
    }
}
public class Animal {
    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();
        d.sound();
        c.sound();
    }
}
