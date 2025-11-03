// package PracticSet_06;

import java.util.Scanner;

class InvalideInputExcaption extends Exception {
    @Override
    public String toString() {
        return "coun't add 8 and 9!";
    }
    @Override
    public String getMessage() {
        return "I am getMessage()";
    }
}

class MaxInputExcaption extends Exception {
    @Override
    public String toString() {
        return "invilade input  excaption!";
    }
}

class mathExcaption extends Exception {
    @Override
    public String toString() {
        return "coun't devide by zero!!";
    }
}

class multipleReachExcaption extends Exception {
    @Override
    public String toString() {
        return "coun't multiply value like grater then 7000!";
    }
}

class customCalculator {
    double add(double a, double b) throws InvalideInputExcaption, MaxInputExcaption {
        if(a>10000 || b>10000){
            throw new MaxInputExcaption();
        }
        if (a == 8 || b == 9) {
            throw new InvalideInputExcaption();
        }
        return a + b;
    }

    double subtract(double a, double b) {
        return a - b;
    }

    double division(double a, double b) throws  mathExcaption{
        if(a==0 || b==0){
            throw new mathExcaption();
        }
        return a / b;
    }

    double multipaction(double a, double b)throws multipleReachExcaption {
        if(a>7000 || b>7000){
            throw new multipleReachExcaption();
        }
        return a * b;
    }

}

public class Demo {
    public static void main(String[] args) throws InvalideInputExcaption, MaxInputExcaption, mathExcaption , 
            multipleReachExcaption{
        Scanner sc = new Scanner(System.in);
        customCalculator cu = new customCalculator();
        
        // double db1=cu.add(2, 4);
        // double db = cu.add(8, 9);
        // System.out.println("this is the valu of sum givem input:"+db1);
        // System.out.println(db);
        // double value= cu.add(10000,100000);
        // cu.division(0, 58);
        cu.multipaction(70000, 980);
    }
}
