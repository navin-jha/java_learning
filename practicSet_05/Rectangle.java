package practicSet_05.practic;
public class Rectangle extends shape{
    Rectangle(int dim1, int dim2){
        super(dim1, dim2);
    }
    public int area(int dim1, int dim2){
        return this.dim1 * this.dim2;
    }
}