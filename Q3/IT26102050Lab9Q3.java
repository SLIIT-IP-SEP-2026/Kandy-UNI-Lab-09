public class IT26102050Lab9Q3 {
	
    static int add(int a, int b)      { return a + b; }
    static int multiply(int a, int b) { return a * b; }
    static int square(int a)          { return multiply(a, a); }

    public static void main(String[] args) {
        int r1 = square(add(multiply(3, 4), multiply(5, 7)));
        int r2 = add(square(add(4, 7)), square(add(8, 3)));

        System.out.println("Result of (3 * 4 + 5 * 7)²      : " + r1);   // 2209
        System.out.println("Result of (4 + 7)² + (8 + 3)²   : " + r2);   // 242
    }
}