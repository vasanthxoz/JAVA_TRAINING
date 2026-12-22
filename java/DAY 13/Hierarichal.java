class animal__ {
    void eat(){
        System.out.println("Animal is eating");
    }
}
class Dog extends animal__{
    void bark(){
        System.out.println("Dog is barking");
    }
}
class Cat extends animal__{
    void meow(){
        System.out.println("Cat is meowing");
    }
}
public class Hierarichal{
    public static void main(String[] args) {
        Cat c = new Cat();
        Dog d = new Dog();
        d.eat();
        d.bark();
        c.meow();
    }
}
