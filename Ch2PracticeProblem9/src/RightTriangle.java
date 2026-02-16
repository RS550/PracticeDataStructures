
public class RightTriangle implements FigureInterface{

    protected double base, height;

    public RightTriangle(double base, double height){
        this.base = base;
        this.height = height;
    }

    public double perimeter(){
        // Math.sqrt() gives triangles longest side + base + height
        return Math.sqrt(base * base + height * height) + base + height;
    }

    public double area(){
        //Triangle area = half of base * height
        return base*height*.5;
    }
}
