import java.util.Scanner;

public class IT26101644Lab9Q4{

	//Calculate final mark (30% assignment + 70% exam)
	public static double calcFinalMark(double assignment, double exam){
		return assignment * 0.30 + exam * 0.70;
	}

	//Find grade for a final mark
	public static char findGrades(double mark){
		char grade;

		if (mark >= 75){
			grade = 'A';
		}
		else if (mark >= 60){
			grade = 'B';
		}
		else if (mark >= 50){
			grade = 'C';
		}
		else {
			grade = 'F';
		}

		return grade;
	}

	//Print name, final mark and grade of a student
	public static void printDetails(String name, double finalMark, char grade){
		System.out.printf("%-16s%-14.2f%c\n", name, finalMark, grade);
	}

	public static void main(String[] args){

		String[] names = new String[5];
		double[] finalMarks = new double[5];
		double assignment, exam;

		//Scanner object
		Scanner input = new Scanner(System.in);

		//Capture inputs
		for (int count = 0; count < 5; count++){
			System.out.print("\nEnter Name of Student " + (count + 1) + ": ");
			names[count] = input.next();

			System.out.print("Enter Assignment Mark (out of 100) for " + names[count] + ": ");
			assignment = input.nextDouble();

			System.out.print("Enter Exam Paper Mark (out of 100) for " + names[count] + ": ");
			exam = input.nextDouble();

			finalMarks[count] = calcFinalMark(assignment, exam);
		}

		//Print details
		System.out.printf("\n%-16s%-14s%s\n", "Name", "Final Mark", "Grade");
		for (int count = 0; count < 5; count++){
			printDetails(names[count], finalMarks[count], findGrades(finalMarks[count]));
		}

	}
}
