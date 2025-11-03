// package matrics_03;

import java.util.Arrays;
import java.util.Scanner;

public class matric {
    public static void main(String[] args){
        int[][] mat1={
            {1,2,3},
            {4,5,6}
        };
        int[][] mat2={
            {2,3,4},
            {1,5,3}
        };
        int[][] finalMat={
            {0, 0, 0},
            {0, 0, 0}
        };
        for(int i=0; i<mat1.length; i++){
            for(int j=0; j<mat2[i].length; j++){
                finalMat[i][j]= mat1[i][j] + mat2[i][j];
            }
        }
        // for (int i = 0; i < mat1.length; i++) {
        //     for (int j = 0; j < mat2[i].length; j++) {
        //         System.out.print(finalMat[i][j] + " ");
        //     }
        // }
        // System.out.println(" \n");
        System.out.print(Arrays.deepToString(finalMat));

  
    }
}
