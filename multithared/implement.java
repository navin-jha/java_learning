// package multithared;

class thread1 extends Thread  {
    int i = 0;
    @Override
    public void run() {
        while (i < 25) {
            System.out.println("thread1 is good!");
            System.out.println("i am sad!");
            i++;
        }
    }
}

class thread2 extends Thread {
    int i=0;
    @Override
    public void run() {
        while ( i < 25) {
            System.out.println("thread2 is good");
            System.out.println("i am sad!");
            i++;
        }
    }
}

public class implement {
    public static void main(String[] args) {
        System.out.println("hellow Guys!");
        thread1 t1 = new thread1();
        thread2 t2 = new thread2();
        t1.start();
        t2.start();

    }
}
