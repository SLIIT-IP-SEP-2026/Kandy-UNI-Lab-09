import java.util.Scanner;

public class IT26101654Lab9Q2 {
    static double circleArea(double r) {
        return Math.PI * r * r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        double r = sc.nextDouble();
        System.out.println("The area of the circle with radius " + r + " is : " + circleArea(r));
    }
}
