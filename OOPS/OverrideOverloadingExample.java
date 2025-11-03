// One public class per file
public class OverrideOverloadingExample {

    // 🔹 Method Overriding Example
    class Parent {
        void display() {
            System.out.println("This is the parent class method.");
        }
    }

    class Child extends Parent {
        @Override
        void display() {
            super.display(); // parent ka method call
            System.out.println("This is the child class method (Overridden).");
        }
    }

    // 🔹 Method Overloading Example
    void show() {
        System.out.println("This is show() with no parameters.");
    }

    void show(int a, int b) {
        System.out.println("This is show() with two parameters: " + a + ", " + b);
    }

    // ✅ main method
    public static void main(String[] args) {
        OverrideOverloadingExample obj = new OverrideOverloadingExample();

        // 🔸 Overloading demo
        obj.show();
        obj.show(10, 20);

        // 🔸 Overriding demo
        Child childObj = obj.new Child();
        childObj.display();
    }
}
