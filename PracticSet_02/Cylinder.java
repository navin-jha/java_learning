// package PracticSet_02;

import java.util.Scanner;

public class Cylinder {
  static class Constructor {
    int redius;
    float a;               //a=2πrh
    float v;             // v= πr2h
    float pay = 3.14159f;
    int hight;
    Scanner sc = new Scanner(System.in);

    void setter() {
      System.out.print("Enter the redius of clinder:");
      redius = sc.nextInt();
      System.out.print("enter the hight of cylinder:");
      hight = sc.nextInt();
      System.out.print("\n");
      a=2*pay* redius* hight;
      v= pay*(redius*redius)*hight;
      

    }

    void gettar() {
      System.out.println("the redius of cylinder:" + " " + a);
      System.out.println("the valume of cylinder:" + " " + v);
    }
  }

  public static void main(String[] args) {
    Constructor t1 = new Constructor();
    t1.setter();
    t1.gettar();
  }
}
