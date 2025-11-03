package ErrorsDemo;
import java.util.Scanner;

class error {
    public static void main(String[] args) {
        // syntax error
        // int a=10;
        // b=18; b is noe define

        // logical Error
        // write programs to print prime number 1 to 10
        // for(int i=0; i<5; i++){
        // System.out.println(2*i+1);
        // }

        // run time error
        // Scanner sc= new Scanner(System.in);
        // float v1= sc.nextFloat();
        // System.out.println("devide by 1000:"+1000/v1);
        // try {
        //     int a = 100;
        //     int b = 0;
        //     int c = a / b;
        //     System.out.println("this is the value:" + c);
        // } catch (Exception e) {
        //     System.out.println("this the Exception error!");
        //     System.out.println(e.getMessage());
        // }
        // // this time to run the out of the all programs!
        // // but bedhote try catch not run!
        // System.out.println("This is the end of the programs!");
        int[] marks=new int[3];
        marks[0]= 32;
        marks[1]= 42;
        marks[2]= 42;

        System.out.println("Enter the erray");
        Scanner sc = new Scanner(System.in);
        String st= new String();
        String number = sc.nex();
        System.out.println("Enter the value to divisual");
        int val = sc.nextInt();
        try{
               System.out.println(marks[number]/val);
            }catch(ArithmeticException e){
                System.out.println("arethmetic error by like!");
            }catch(ArrayIndexOutOfBoundsException e){
                System.out.println("out of the bound!");
            }catch(Exception e){
                System.out.println("this is the final error!");
            }
    }
}