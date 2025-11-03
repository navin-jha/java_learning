
public class DynamicMethodDispatch {
    static class Animal {
        void sound() {
            System.out.println("animal make some sound!");
        }
    }

    static class Dog extends Animal {
        void sound() {
            System.out.println("dog barks!");
        }
    }

    static class cat extends Animal {
        void sound() {
            System.out.println("cat is meaws!");
        }
    }

    public static void main(String[] args) {
        Animal obj;
        // DynamicMethodDispatch obj1 = new DynamicMethodDispatch();
        obj = new Dog();
        obj.sound();

        obj = new cat();
        obj.sound();

    }
}
