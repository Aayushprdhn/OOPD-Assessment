interface A {
    default void show() {
        System.out.println("Default show() from Interface A");
    }
}

interface B {
    default void show() {
        System.out.println("Default show() from Interface B");
    }
}

class C implements A, B {
    @Override
    public void show() {

    	A.super.show();
        B.super.show();
        System.out.println("Custom implementation in Class C");
    }
}

public class Task12 {
    public static void main(String[] args) {
        C obj = new C();
        obj.show();
    }
}
