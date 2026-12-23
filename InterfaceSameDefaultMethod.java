interface A{
    default void show(){
        System.out.println("Interface A");
    }
}
interface B{
    default void show(){
        System.out.println("Interface B");

    }
}
class Test implements  A,B{
    public void show(){
        A.super.show();
        B.super.show();

    }
}
public class InterfaceSameDefaultMethod {
    public static void main(String[] args) {
        
        Test t = new Test();
        t.show();
    }
}
