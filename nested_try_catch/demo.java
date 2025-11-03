// package nested_try_catch;

import java.lang.reflect.Array;
import java.util.Scanner;

public class demo {
    public static void main(String[] args){
        int[] marks =new int[3];
        marks[0]=15;
        marks[1]=60;
        marks[2]=80;
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the valut to divide of A:"+" ");
        int a= sc.nextInt();
        System.out.print("Enter the valut to divide of Arr:"+" ");
        int arr= sc.nextInt();
        try{
            System.out.println("The devided value A:"+" "+marks[arr]/a);
            System.out.println("this is my firat try!");
            try{
                System.out.println("print the array!"+" "+marks[6]);
            }catch(ArrayIndexOutOfBoundsException e){
                System.out.println("inner Excaptions!");
            }
        }catch(Exception e){
            System.out.println("this is the last exciptions!");
        }
    }
}
