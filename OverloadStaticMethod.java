class Demo {

    static void display(int a) {
        System.out.println(a);
    }
    static void display(String a) {
        System.out.println(a);
    }

}
public class OverloadStaticMethod {
    public static void main(String[] args) {
        Demo.display(100);
        Demo.display("Java");

    }
    
}
