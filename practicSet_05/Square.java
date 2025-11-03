package practicSet_05.practic;

public class Square extends shape{
    Square(int dim1){
        super(dim1, 0);
    }
    public int area(){
        return this.dim1 * this.dim1;
    }
}
