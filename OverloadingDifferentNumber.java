class Calculator {

    // single parameter
    public int add(int a){
        return a;
    }

    // Two parameters
    public int add(int a, int b) {
        return a + b;
    }

    // Three parameters
    public int add(int a, int b, int c) {
        return a + b + c;
    }

}
public class OverloadingDifferentNumber {
    
    public static void main(String[] args) {

        Calculator c = new Calculator();
        System.out.println(c.add(10));
        System.out.println(c.add(10, 20));
        System.out.println(c.add(10, 20, 30));

    }

}
