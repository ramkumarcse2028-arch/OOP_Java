 // question Method overloading using different parameter order

class Demo {

    public void display(int a, String b) {

        System.out.println(a + " " + b);

    }

    public void display(String b, int a) {

        System.out.println(b + " " + a);

    }

}

public class OverloadingDifferent {
        public static void main(String[] args) {

        Demo d = new Demo();

        d.display(10, "Ram");

        d.display("Amit", 20);

    }

}
