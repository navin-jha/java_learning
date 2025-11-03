package practicSet_05.practic;

import java.util.Scanner;

public class shape {
    int dim1, dim2;

    shape(int dim1, int dim2) {
        this.dim1 = dim1;
        this.dim2 = dim2;
    }

    public int getDim1() {
        return this.getDim1();
    }

    public int getDim2() {
        return this.getDim2();
    }

    public void setDim1(int dim1) {
        this.dim1 = dim1;
    }

    public void setDim2(int dim2) {
        this.dim2 = dim2;
    }

    public static void main(String[] args) {
        System.out.print("This is my solution of ex5!");
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt();
        System.out.print("Enter tha breadth of rectangle:");
        int b = sc.nextInt();
        Rectangle re = new Rectangle(l, b);
        System.out.println(re);
        sc.close();
    }
}
