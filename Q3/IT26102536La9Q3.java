import java.util.Scanner;
public class IT26102536La9Q3 {
	
    // add()method
    static int add(int left, int right) {        
        return left+right;
    }

    // multiply()method
    static int multiply(int x, int y) {        
        return x*y;		
    }

    // square()method
    static int square(int n) {
        return n*n;
    }

    public static void main(String[] args) {
        // i. (3 * 4 + 5 * 7)^2
        int left = multiply(3, 4);     
        int right = multiply(5, 7);    
        int sum = add(left, right);    
        int expr1 = square(sum);       

        // ii. (4 + 7)^2 + (8 + 3)^2
        int a = square(add(4, 7));
        int b = square(add(8, 3));
        int expr2 = add(a, b);

        System.out.println("Result of (3 * 4 + 5 * 7)^2          : " + expr1);
        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2      : " + expr2);
    }
}
		