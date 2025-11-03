package ArrayPractic_02;

import java.util.Arrays;
import java.util.Scanner;

public class Array {
    public static void main(String[] strg) {
        // float[] first=new float[5];
        // float sum=0;
        // for(int i=0; i<5; i++){
        // System.out.print("Enter the float vaule:");
        // Scanner scanner = new Scanner(System.in);
        // float value = scanner.nextFloat();
        // first[i]= value;
        // System.out.print(Arrays.toString(first));
        // sum +=first[i];
        // }
        // System.out.print("\n");
        // System.out.print("Sum of the value: ");
        // System.out.print(sum);

        // float[] marks={1.2f, 2.3f, 5.2f, 6.2f, 4.3f};
        // System.out.println("enter the chacking value!");
        // Scanner scanner= new Scanner(System.in);
        // Float num= scanner.nextFloat();
        // for(int i=0; i<marks.length; i++){
        // if(num.equals(marks[i])){
        // System.out.println("the velue is present in the given arragy!");
        // break;
        // }else if(i>=marks.length-1){
        // System.out.println("the given value is not match in given arrays!");}
        // }

        // int[] arr= {1, 2, 3, 4, 5,6};
        // int l= arr.length;
        // int n= Math.floorDiv(l, 2);
        // for(int i=0; i<n; i++){
        // int temp;
        // temp=arr[i];
        // arr[i]= arr[l-i-1];
        // arr[l-i-1]= temp;
        // }
        // for (int i : arr) {
        // System.out.print(" "+ i);
        // }

        int[] arr = { 75, -500, 20, 60, 23, 40 };
        int l = arr.length;
        int temp = 0;
        for (int i = 0; i < l; i++) {
            if (arr[i] > temp) {
                temp = arr[i];
            }
        }
        System.out.println(temp);
    }
}
