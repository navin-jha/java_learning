// package modifier;


class baseClass{
    int a= 29;
    float b= 65.2f;
    
}
class mainClass extends baseClass{
    void sumFn(){
        float sum = a + b;
        System.out.println(sum);
    }
}
public class modeFier {
       public static void main(String[] args){
        mainClass t1= new mainClass();
        t1.sumFn();
       } 
}
