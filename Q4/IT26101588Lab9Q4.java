import java.util.Scanner;

public class IT26101588Lab9Q4 {

    public static double calcFinalMark(double assignment, double exam) {

        double finalMark;

        finalMark = (assignment * 0.30) + (exam * 0.70);

        return finalMark;
    }

    public static String findGrades(double mark) {

        if (mark >= 75) {
            return "A";
        } else if (mark >= 60) {
            return "B";
        } else if (mark >= 50) {
            return "C";
        } else {
            return "F";
        }
    }

    public static void printDetails(String name, double mark, String grade) {

        System.out.printf("%-15s%-15.2f%s%n", name, mark, grade);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String name, grade;
        double assignment, exam, finalMark;

        String[] names = new String[5];
        double[] marks = new double[5];
        String[] grades = new String[5];

        for (int i = 0; i < 5; i++) {

            System.out.print("Enter Name of Student " + (i + 1) + ": ");
            names[i] = input.next();

            System.out.print("Enter Assignment Mark (out of 100) for " + names[i] + ": ");
            assignment = input.nextDouble();

            System.out.print("Enter Exam Paper Mark (out of 100) for " + names[i] + ": ");
            exam = input.nextDouble();

            finalMark = calcFinalMark(assignment, exam);

            grade = findGrades(finalMark);

            marks[i] = finalMark;
            grades[i] = grade;

            System.out.println();
        }

        System.out.printf("%-15s%-15s%s%n", "Name", "Final Mark", "Grade");

        for (int i = 0; i < 5; i++) {

            printDetails(names[i], marks[i], grades[i]);
        }
    }
}