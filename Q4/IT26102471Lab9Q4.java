import java.util.Scanner;

public class IT26102471Lab9Q4 {
    static double calcFinalMark(double assignment, double exam) {
        return assignment * 0.30 + exam * 0.70;
    }

    static char findGrades(double mark) {
        if (mark >= 75) return 'A';
        else if (mark >= 60) return 'B';
        else if (mark >= 50) return 'C';
        else return 'F';
    }

    static void printDetails(String name, double finalMark, char grade) {
        System.out.printf("%-15s%-12.2f%c%n", name, finalMark, grade);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = new String[5];
        double[] finals = new double[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("\nEnter Name of Student " + (i + 1) + ": ");
            names[i] = sc.next();
            System.out.print("Enter Assignment Mark (out of 100) for " + names[i] + ": ");
            double a = sc.nextDouble();
            System.out.print("Enter Exam Paper Mark (out of 100) for " + names[i] + ": ");
            double e = sc.nextDouble();
            finals[i] = calcFinalMark(a, e);
        }

        System.out.printf("%n%-15s%-12s%s%n", "Name", "Final Mark", "Grade");
        for (int i = 0; i < 5; i++) {
            printDetails(names[i], finals[i], findGrades(finals[i]));
        }
    }
}
