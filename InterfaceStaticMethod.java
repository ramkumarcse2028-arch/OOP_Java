interface Calculator {

    static int add(int a, int b) {
        return a + b;
    }

    static void show() {
        System.out.println("Welcome to Calculator");
    }
}

public class InterfaceStaticMethod {
    public static void main(String[] args) {

        Calculator.show();

        int result = Calculator.add(10, 20);

        System.out.println("Addition: " + result);
    }
}
