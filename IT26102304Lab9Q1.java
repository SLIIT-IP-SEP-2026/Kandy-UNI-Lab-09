import java.util.Scanner;
public class IT26102304Lab9Q1{
	
public static void main(String[]args){
	
Scanner input = new Scanner(System.in);
int a , b , c ;
double value1 , value2 ,root , sq ;	
	
System.out.println("Enter value a :");
a = input.nextInt();
System.out.println("Enter value b :");
b = input.nextInt();
System.out.println("Enter value c:");
c = input.nextInt();

 sq =  Math.pow(b,2);
 root = Math.sqrt(sq - 4*a*c);	
	
value1 = (-b + root) /(2*a) ;
value2 = (-b - root) /(2*a) ;	
	
if(root == 0)
{
	System.out.println("Roots are real and same");
	System.out.println("Root :" +value1);
}	
else if(root>0)
{
	System.out.println("roots are real and different");
	System.out.println("Root 1 :" +value1);
	System.out.println("Root 2 :" +value2);
}
else
{
	System.out.println("Roots are imaginary");
}	
	
	 
	
	
	
	
	
	
	
	
	
	
	
	
}
}