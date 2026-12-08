interface A {
    default void show() {
        System.out.println("interface A");
    }
}

interface B {
    default void show1() {
        System.out.println("interface B");
    }
}

public class Test implements A, B {
    @Override
    public void show() {
        // A.super.show();
        // B.super.show();
        System.out.println("class me hai bhai");
    }

    public static void main(String[] args) {

        Test p = new Test();

        // p.show();
        p.show();
    }
}
