
class thred1 extends Thread {
    @Override
    public void run() {
        while (true) {
            try {
                sleep(200);
            } catch (Exception e) {
                System.out.println(e);
            }
            System.out.println("Good morning!");
        }
    }
}

class thred2 extends Thread {
    @Override
    public void run() {
        while (true) {
            try {
                sleep(200);
            } catch (Exception e) {
                System.out.println(e);
            }
            System.out.println("Welcome!");
        }
    }
}

public class practic4 {
    public static void main(String[] args) {
        thred1 t1 = new thred1();
        thred2 t2 = new thred2();
        t1.setPriority(1);
        t2.setPriority(10);
        System.out.println("t1 Priority: " + t1.getPriority());
        System.out.println("t2 Priority: " + t2.getPriority());
        System.out.println(t2.getState());
        System.out.println(Thread.currentThread().getState());
        // t1.start();
        // t2.start();
    }
}
