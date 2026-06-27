import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("     STUDENT GRADE CALCULATOR");
        System.out.println("====================================");

        int numberOfSubjects;

        while (true) {
            System.out.print("Enter Number of Subjects: ");

            if (sc.hasNextInt()) {
                numberOfSubjects = sc.nextInt();

                if (numberOfSubjects > 0) {
                    break;
                } else {
                    System.out.println("Number of subjects must be greater than 0.");
                }
            } else {
                System.out.println("Invalid Input! Enter a valid number.");
                sc.next();
            }
        }

        int totalMarks = 0;

        for (int i = 1; i <= numberOfSubjects; i++) {

            int marks;

            while (true) {

                System.out.print("Enter Marks for Subject " + i + " (0-100): ");

                if (sc.hasNextInt()) {

                    marks = sc.nextInt();

                    if (marks >= 0 && marks <= 100) {
                        break;
                    } else {
                        System.out.println("Marks must be between 0 and 100.");
                    }

                } else {
                    System.out.println("Invalid Input! Enter numeric value.");
                    sc.next();
                }
            }

            totalMarks += marks;
        }

        double percentage = (double) totalMarks / numberOfSubjects;

        String grade;

        if (percentage >= 90) {
            grade = "A";
        } else if (percentage >= 80) {
            grade = "B";
        } else if (percentage >= 70) {
            grade = "C";
        } else if (percentage >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }

        String result;

        if (percentage >= 40) {
            result = "PASS";
        } else {
            result = "FAIL";
        }

        System.out.println("\n========== RESULT ==========");
        System.out.println("Total Marks       : " + totalMarks);
        System.out.println("Percentage        : " + String.format("%.2f", percentage) + "%");
        System.out.println("Grade             : " + grade);
        System.out.println("Pass/Fail Status  : " + result);
        System.out.println("============================");

        sc.close();
    }
}
