
// public class inheritance {
    // public static class baseClass {
    // int a = 18;

    // int setVal1() {
    // return a;
    // }
    // }

    // public static class driveClass extends baseClass {
    // int y = 10;
    // int sum = a + y;

    // int setVal2() {
    // return sum;
    // }
    // }

    // public static void main(String[] str) {
    // baseClass bs = new baseClass();
    // System.out.println(bs.setVal1());
    // driveClass dv = new driveClass();
    // System.out.println(dv.setVal2());
    // }
// }

public class BaseClass {

        class Drave1 {
            Drave1(int n) {
                System.out.println("First constructor: " + n);
            }
        }

        class Drav2 extends Drave1 {
            Drav2(int a, int b) {
                super(a); // call parent constructor
                System.out.println("I am second Drav class! " + b);
            }
        }

        class LastConstructor extends Drav2 {
            LastConstructor(int s, int l, int h) {
                super(s, l); // call Drav2 constructor
                System.out.println("I am the last class! " + h);
            }
        }

        public static void main(String[] args) {
            // To create object of inner class, first make object of outer class
            BaseClass outer = new BaseClass();
            BaseClass.LastConstructor t1 = outer.new LastConstructor(10, 15, 20);
        }
    }


