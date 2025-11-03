// package thread;

// class MyThr extends Thread {
//     public MyThr(String name) {
//         super(name);
//     }

//     public void run() {
//         System.out.println("this is MyThread!");
//     }
// }

// public class DemoID {
//     public static void main(String[] args) {
//         MyThr t1 = new MyThr("rahul");
//         t1.start();
//         System.out.println("this is the id of thread:"+ t1.threadId());
//         System.out.println("this is the name of thread:"+ t1.getName());
//     }
// }

// class MyThr implements Runnable {
//     private String name;
//     public MyThr( String name) {
//         this.name= name;
//     }

//     public void run() {
//         System.out.println("This is MyThread running! Name: " + name);
//     }
// }

// public class DemoID {
//     public static void main(String[] args) {
//         MyThr t1 = new MyThr("rahul");
//         Thread th= new Thread(t1, "my-thred-rahul");
//         th.start();
//         System.out.println("this is the id of thread:" + th.threadId());
//         System.out.println("this is the name of thread:" + th.getName());
//     }
// }

