package practicSet_05.practic;

public class Sphere extends shape {
    float pi= 3.14f;
    Sphere(int dim1){
        super(dim1, 0);
    }

    public float area(int dim1) {
        return (4*(pi*(this.dim1*this.dim1)));
    }
}