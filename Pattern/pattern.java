
//oops: abstraction, polomarpgism, inheridence, encapsualtion
public class pattern {
    // method abstraction
    static public int sum(int a, int b) {
        int add = a + b;
        return add;
    }
    //polomarpgism
    public int start(int g, int f) {
        int start = g + f;
        return start;
    }
    public static void main(String[] args) {
        int a = 10;
        int b = 15;
        int g = 200;
        int f = 250;
        pattern car = new pattern();
        System.out.println("the Car Start:"+car.start(g, f));
        System.out.println("the second sum:"+sum(a, b));
    }
}