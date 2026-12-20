interface Animal{
     void sound(); // or 
    //public abstract void sound();
    
}
class Dog implements  Animal{
    @Override
    public void sound(){
        System.out.println("Dog Barks");
    }
}
class Cat implements Animal{
    @Override
    public void sound(){
        System.out.println("Cat meows");
    }
}
public class InterfaceBasic {

    public static void main(String[] args){
        Dog d = new Dog();
        Cat c = new Cat();

        c.sound();
        d.sound();
    }
    
}
