import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;

public class TestClasses {

    public static String shapes = "-- Area and Perimeter Calculator --" +
            "Shapes:" +
            "\n1) Square" +
            "\n2) Right Triangle" +
            "\n3) Isosceles Triangle" +
            "\n4) Parallelogram" +
            "\n5) Quit";

    public static int getSelection(){
        int selection;

        try{
            Scanner read = new Scanner(System.in);
            selection = read.nextInt();
        }
        catch (InputMismatchException e) {
            throw new InputMismatchException();
        }
        return selection;
    }

    static double getDouble(){
        double selection;

        try{
            Scanner read = new Scanner(System.in);
            selection = read.nextDouble();
        }
        catch (InputMismatchException e) {
            throw new InputMismatchException();
        }
        return selection;
    }

    public static void main(String[] args){
        boolean loop = true;
        int selection = 0;
        double shapeA,shapeP;
        double base,height,angle;


        while(loop){
            System.out.println(shapes);

            selection = getSelection();

            if(selection == 1){
                base = getDouble();
                Square square = new Square(base);
                shapeP = square.perimeter();
                shapeA = square.area();

                System.out.println("-- Square --\nPerimeter: "+shapeP+"\nArea: "+shapeA);

                System.out.println("Another?\t");
                selection = getSelection();
            }

            else if(selection == 2){
                base = getDouble();
                height = getDouble();
                RightTriangle triangle = new RightTriangle(base,height);
                shapeP = triangle.perimeter();
                shapeA = triangle.area();

                System.out.println("-- Right Triangle --\nPerimeter: "+shapeP+"\nArea: "+shapeA);

                System.out.println("Another?\t");
                selection = getSelection();
            }

            else if(selection == 3){
                base = getDouble();
                height = getDouble();
                IsoscelesTriangle triangle = new IsoscelesTriangle(base,height);
                shapeP = triangle.perimeter();
                shapeA = triangle.area();

                System.out.println("-- Isosceles Triangle --\nPerimeter: "+shapeP+"\nArea: "+shapeA);

                System.out.println("Another?\t");
                selection = getSelection();
            }

            else if(selection == 4){
                base = getDouble();
                height = getDouble();
                angle = getDouble();

                Parallelogram parallelogram = new Parallelogram(base,height,angle);
                shapeP = parallelogram.perimeter();
                shapeA = parallelogram.area();

                System.out.println("-- Parallelogram --\nPerimeter: "+shapeP+"\nArea: "+shapeA);

                System.out.println("Another?\t");
                selection = getSelection();
            }

            else if(selection == 5){
                System.out.println("Goodbye!");
                loop = false;
            }


        }
    }

}