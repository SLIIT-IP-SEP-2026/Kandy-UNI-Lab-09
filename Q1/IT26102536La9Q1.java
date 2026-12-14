import java.util.Scanner;
public class IT26102536La9Q1 {

    public static double calcPow(int value_b) { //create pow() method and calculate 2 to the power of b
        return Math.pow(value_b,2);
    }

    public static double calcSqrt(double squreOf_b, int value_a, int value_c) { //create sqrt() method and calculate squre root
        return Math.sqrt(squreOf_b - (4*value_a*value_c));
    }

    public static double calcRoot_1(double squreRoot, int value_a, int value_b) { //find root value 1
        return ((-1*value_b) + squreRoot)/ (2*value_a);
    }

    public static double calcRoot_2(double squreRoot, int value_a, int value_b) { //find root value 2
        return ((-1*value_b) - squreRoot)/ (2*value_a);
    }




    public static void main(String[] args) { //main method
        
        //create Scanner class
        Scanner input = new Scanner (System.in);

        //get user inputs        
        System.out.print("Enter value a: ");
        int value_a = input.nextInt();

        System.out.print("Enter value b: ");
        int value_b = input.nextInt();

        System.out.print("Enter value c: ");
        int value_c = input.nextInt();

        double squreOf_b = calcPow(value_b);
    
        double squreRoot = calcSqrt(squreOf_b, value_a, value_c);
        
        double root1 = calcRoot_1(squreRoot,value_a, value_b);

        double root2 = calcRoot_2(squreRoot,value_a, value_b);


        System.out.println(" ");
        System.out.println("Roots are real and different:");

        System.out.printf("Root 1 : %.2f%n" ,root1);
        System.out.printf("Root 2 : %.2f%n" ,root2);



        input.close();
    }

}