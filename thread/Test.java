//  package thread;

class thr1 extends Thread {
    @Override
    public void run() {
        int i=0;
        while (i<100) {
            System.out.println("This is the first thread!");
            i++;
        }
    }
}

class thr2 extends Thread {
    @Override
    public void run() {
        int i=0;
        while (i<100) {
            System.out.println("This is the second thread!");
            i++;
        }
    }
}

class Test {
    public static void main(String[] args) {
        thr1 th1 = new thr1();
        thr2 th2 = new thr2();

        th1.start();
        try {
            th1.join(); 
        } catch (Exception e) {
            System.out.println(e);
        }
        th2.start();
    }
}
