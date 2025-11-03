// package thread;

class MyThread extends Thread {
    public MyThread(String name) {
        super(name);
    }

    public void run() {
        int i = 0;
        while (i < 10) {
            System.out.println("thank you"+ this.getName());
            i++;
        }

    }
}

public class demo1 {
    public static void main(String[] args) {
        MyThread th1 = new MyThread("rahul");
        MyThread th2 = new MyThread("high parerate");
        MyThread th3 = new MyThread("low sohan");
        th1.start();
        th2.start();
        th3.start();
        th2.setPriority(Thread.MAX_PRIORITY);
        th3.setPriority(Thread.MIN_PRIORITY);
        System.out.println("this is the name of thread:" + th1.getName());
        System.out.println("this is the name of thread:" + th2.getName());
        System.out.println("this is the name of thread:" + th3.getName());
    }
}