package PracticSet_01;

import java.util.Arrays;
// import java.util.Scanner;
public class Game {
    public static void main(String[] args) {
        // System.out.println("welcome to the loops foundations!");
        // for(int a=0; a<5; a++){
        //     for(int j=a; j<5; j++){
        //         System.out.print("*");
        //     }System.out.println("\n");
        // }

        // int a=5;
        // while( a>0){
        //     int j=0;
        //     while(j<a){
        //         System.out.print("*");
        //         j++;
        //     }
        //     System.out.print("\n");
        //     a--;
        // }
        // int[] arr= new int[4];
        // for(int i=0; i<arr.length; i++){
        //     System.out.print("enter the value:" + " ");
        //     Scanner scanner = new Scanner(System.in);
        //     int val = scanner.nextInt();
        //     arr[i]= val;
        // }
        // System.out.println(Arrays.toString(arr));   
        
        
        // int[] arr=new int[5];
        // arr[0]= 323;
        // arr[1]= 323;
        // arr[2]= 323;
        // arr[3]= 323;
        // arr[4]= 323;
        // System.out.print(arr[4]);

        // int[] arr= {23,45,67,89,90};
        // System.out.print(Arrays.toString(arr));
        int [][] arr= {
            {1,2,3,5,4,3},
            {4,5,6},
            {7,8,9}
        };
        // System.out.println(Arrays.deepToString(arr));
         for(int i=0; i<arr.length; i++){
             for(int j=0; j<arr[i].length; j++){
                System.out.print(arr[i][j]+", ");
             }
             System.out.println("\n");
         }
     }
}


