public class IT26102748Lab9Q3 {

    // Method to add two numbers
    public static int add(int a, int b) {

        return a + b;
    }

    // Method to multiply two numbers
    public static int multiply(int a, int b) {

        return a * b;
    }

    // Method to calculate square
    public static int square(int number) {

        return number * number;
    }

    public static void main(String[] args) {

        // Expression 1: (3 * 4 + 5 * 7)^2

        int result1;

        result1 = square(
                    add(
                        multiply(3, 4),
                        multiply(5, 7)
                    )
                  );

        System.out.println("Expression 1: " + result1);


        // Expression 2: (4 + 7)^2 + (8 + 3)^2

        int result2;

        result2 = add(
                    square(add(4, 7)),
                    square(add(8, 3))
                  );

        System.out.println("Expression 2: " + result2);

    }
}