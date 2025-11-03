package practicSet_05.practic;

public class Circle extends shape {
    float pi = 3.14f;
    Circle(int dim1){
        super(dim1, 0);
    }

    public float area(int dim1) {
        return pi*(this.dim1 * this.dim1);
    }
}