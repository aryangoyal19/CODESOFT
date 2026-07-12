import java.util.Scanner;

public class studentgradecalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=====================================");
        System.out.println("     STUDENT GRADE CALCULATOR");
        System.out.println("=====================================");

        System.out.print("Enter the number of subjects: ");
        int subjects = sc.nextInt();

        int totalMarks = 0;

        // Taking marks as input
        for (int i = 1; i <= subjects; i++) {

            int marks;

            while (true) {
                System.out.print("Enter marks of Subject " + i + " (0-100): ");
                marks = sc.nextInt();

                if (marks >= 0 && marks <= 100) {
                    break;
                } else {
                    System.out.println("Invalid Marks! Please enter marks between 0 and 100.");
                }
            }

            totalMarks += marks;
        }

        double average = (double) totalMarks / subjects;

        char grade;

        if (average >= 90) {
            grade = 'A';
        } else if (average >= 80) {
            grade = 'B';
        } else if (average >= 70) {
            grade = 'C';
        } else if (average >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        System.out.println("\n========== RESULT ==========");
        System.out.println("Total Marks : " + totalMarks);
        System.out.printf("Average     : %.2f%%\n", average);
        System.out.println("Grade       : " + grade);

        if (grade != 'F') {
            System.out.println("Status      : PASS");
        } else {
            System.out.println("Status      : FAIL");
        }

        System.out.println("============================");

        sc.close();
    }
}