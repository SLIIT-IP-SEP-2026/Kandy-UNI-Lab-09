import java.util.Scanner;

public class IT26102304Lab9Q2{
	public static double circleArea(double radius){
		return (22.0/7.0) * radius * radius ;
	}
public static void main(String[]args){	
Scanner input=new Scanner(System.in);		
		
System.out.println("Enter the radius of the circle :");
double radius = input.nextDouble();

double area = circleArea(radius);	
		
System.out.println("The area of the circle with radius " +radius +" is :" +area);		
		
		
			
}	
		
	}
