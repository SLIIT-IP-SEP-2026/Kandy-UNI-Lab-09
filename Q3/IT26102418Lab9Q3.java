public class IT26102418Lab9Q3 {
	public static void main (String[] args) {
		
		int expression1 = square(add(multiply(3,4),multiply(5,7)));
		System.out.println("Result of (3*4+5*7)^2:" +expression1);
		
		int expression2 = add(square(add(4,7)),square(add(8,3)));
		System.out.println("Result of (4+7)^2 + (8+3)^2:" +expression2);
	}
		
		public static int add(int x, int y) {
			return x+y;
		}
		public static int multiply(int x, int y) {
			return x*y;
		}
				
		public static int square(int x) {
			return x*x;
		}
}