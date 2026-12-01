import java.util.Scanner;

public class IT26101644Lab9Q2{

	//Method to calculate the area of a circle
	public static double circleArea(double radius){
		double area = Math.PI * radius * radius;
		return area;
	}

	public static void main(String[] args){

		double radius, area;

		//Scanner object
		Scanner input = new Scanner(System.in);

		System.out.print("Enter the radius of the circle: ");
		radius = input.nextDouble();

		area = circleArea(radius);

		System.out.println("The area of the circle with radius " + radius + " is : " + area);

	}
}
