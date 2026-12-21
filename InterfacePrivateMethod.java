interface Animal {

    private void message() {
        System.out.println("Animal is making sound");
    }

    default void dogSound() {
        message();
        System.out.println("Dog Barks");
    }

    default void catSound() {
        message();
        System.out.println("Cat Meows");
    }
}

class Dog implements Animal {

}

class Cat implements Animal {
    
}
public class InterfacePrivateMethod {

     public static void main(String[] args) {

        Dog d = new Dog();
        Cat c = new Cat();

        d.dogSound();
        c.catSound();
    }
    
}
