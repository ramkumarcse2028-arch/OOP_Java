interface Animal {

    default void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog implements Animal {

    @Override
    public void sound() {
        System.out.println("Dog Barks");
    }
}

class Cat implements Animal {
    // No need to override sound()
}

public class InterfaceDefaultMethod {
    
    public static void main(String[] args) {

        Dog d = new Dog();
        Cat c = new Cat();

        d.sound();
        c.sound();
    }
}
