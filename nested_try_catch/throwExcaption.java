// package nested_try_catch;

import java.util.Scanner;

class MyExciption extends Exception {
    @Override
    public String toString() {
        return super.toString() + "i am to string";
    }

    @Override
    public String getMessage() {
        return super.getMessage() + "i am a new getMessage!";
    }
}

public class throwExcaption {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if (a < 9) {
            try {
                throw new ArithmeticException("this is an excaption");
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println(e.toString());
                e.printStackTrace();
                System.out.println("finished");
            }
                System.out.println("yes finished");
        }

    }

}
