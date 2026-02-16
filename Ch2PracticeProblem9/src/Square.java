public class Square implements FigureInterface
{
    protected double base;

    public Square(double base){
        this.base=base;
    }

    public double perimeter(){
        return (base*4);
    }

    public double area(){
        return (base*base);
    }
}
