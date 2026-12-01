
import java.util.Scanner;

public class IT26102746Lab9Q4 {

    // Calculate Final Mark
    public static double calcFinalMark(double assignment, double exam) {

        double finalMark;

        finalMark = (assignment * 0.30) + (exam * 0.70);

        return finalMark;
    }

    // Find Grade
    public static char findGrades(double mark) {

        if (mark >= 75) {
            return 'A';
        } else if (mark >= 60) {
            return 'B';
        } else if (mark >= 50) {
            return 'C';
        } else {
            return 'F';
        }
    }

    // Print Student Details
    public static void printDetails(String name, double finalMark,
                                    char grade) {

        System.out.printf("%-15s %-15.2f %-10c%n",
                name, finalMark, grade);
    }

    // Main Method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] names = new String[5];
        double[] finalMarks = new double[5];
        char[] grades = new char[5];

        double assignmentMark, examMark;

        // Input details of 5 students
        for (int i = 0; i < 5; i++) {

            System.out.print("Enter Name of Student "
                    + (i + 1) + ": ");

            names[i] = input.nextLine();

            System.out.print("Enter Assignment Mark (out of 100) for "
                    + names[i] + ": ");

            assignmentMark = input.nextDouble();

            System.out.print("Enter Exam Paper Mark (out of 100) for "
                    + names[i] + ": ");

            examMark = input.nextDouble();

            input.nextLine();

            finalMarks[i] = calcFinalMark(
                    assignmentMark, examMark);

            grades[i] = findGrades(finalMarks[i]);

            System.out.println();
        }

        // Display student details
        System.out.printf("%-15s %-15s %-10s%n",
                "Name", "Final Mark", "Grade");

        for (int i = 0; i < 5; i++) {

            printDetails(names[i], finalMarks[i], grades[i]);
        }

        input.close();
    }
}
