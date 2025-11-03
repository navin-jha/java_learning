package practicSet_05.practic;

public class Cylinder extends shape {
    float pi = 3.14f;
    Cylinder(int dim1, int dim2){
        super(dim1, dim2);
    }

    public float area(int dim1, int dim2){
        return 2*pi*this.dim1*(this.dim2 + this.dim1);
    }
}