// package thread;

class thread1 implements Runnable {
    public void run() {
        for(int i=0; i<100; i++){
            System.out.println("this is thred one!");
        }
        
    }
}

class thread2 implements Runnable {
    public void run() {
        for (int i = 0; i < 100; i++) {
        System.out.println("this is thred two!");
        }
    }
}

public class Demo {
    public static void main(String[] args) {
        thread1 bullat1 = new thread1();
        Thread gun1 = new Thread(bullat1);
        gun1.start();
        thread2 bullat2 = new thread2();
        Thread gun2 = new Thread(bullat2);
        gun2.start();
    }

}
