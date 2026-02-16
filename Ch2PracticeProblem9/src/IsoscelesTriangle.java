public class IsoscelesTriangle {
    protected double base, height;

    public IsoscelesTriangle(double base, double height){
        this.base = base;
        this.height = height;
    }

    public double perimeter(){
        // Math.sqrt() gives the sides of the triangle + base
        return 2 * (Math.sqrt(base * base + height * height)) + base;
    }

    public double area(){
        //Triangle area = half of base * height
        return base*height*.5;
    }
}
