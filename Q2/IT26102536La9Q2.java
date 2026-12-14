import java.util.Scanner;
public class IT26102536La9Q2 {

    public static double calcArea(double radius) {
        return Math.PI*(radius*radius);
    }

    public static void main(String[] args) {

        //declare variables
        double radius;

        //create scanner class
        Scanner input = new Scanner(System.in);

        //get user inputs
        System.out.print("Enter the radius of the circle: ");
        radius = input.nextDouble();

        System.out.print("The are of the circle with radius " +radius+ "is : ");


        double area = calcArea(radius);

        System.out.println(area);
        


        

    }
}