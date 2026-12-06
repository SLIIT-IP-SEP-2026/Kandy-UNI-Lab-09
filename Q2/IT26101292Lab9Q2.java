import java.util.Scanner;

public class IT26101292Lab9Q2{	
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		
		System.out.print("Enter the radius of the circle:");
		double radius=input.nextDouble();
		
		double area=circlearea(radius);
		System.out.println("the area of the cicle with radius"+radius+"is :"+area);
	}
		public static double circlearea(double radius){
		return(22.0/7.0)*radius*radius;
		}
}