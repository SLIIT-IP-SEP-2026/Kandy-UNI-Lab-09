public class IT26101586Lab9Q3 {
    public static int add(int first, int second) {
        return first + second;
    }

    public static int multiply(int first, int second) {
        return first * second;
    }

    public static int square(int number) {
        return multiply(number, number);
    }

    public static void main(String[] args) {
        int firstResult = square(add(multiply(3, 4), multiply(5, 7)));
        int secondResult = add(square(add(4, 7)), square(add(8, 3)));

        System.out.println("Result of (3 * 4 + 5 * 7)²      : " + firstResult);
        System.out.println("Result of (4 + 7)² + (8 + 3)²   : " + secondResult);
    }
}
