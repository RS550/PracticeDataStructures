public class Parallelogram{

    protected double base, height, angle;

    public Parallelogram(double base, double height, double angle){
        this.base = base;
        this.height = height;
        this.angle = angle;
    }

    public double perimeter(){
        //Height is ot the length of the sides, use sin(angle) divided by height
        //  for the length of each side, add to both base lengths.
        return 2 * (height/Math.sin(angle)) + 2 * base;
    }

    public double area(){
        //angle is consistent so the area is calculated like a rectangle
        return base*height;
    }
}
