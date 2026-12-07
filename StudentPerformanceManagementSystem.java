import java.util.Scanner;

public class StudentPerformanceManagementSystem {

    // Convert student name into title case
    public static String titleCase(String name) {
        String[] words = name.trim().toLowerCase().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)));
                result.append(word.substring(1));
                result.append(" ");
            }
        }

        return result.toString().trim();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Display application title
        System.out.println("=".repeat(50));
        System.out.println("     STUDENT PERFORMANCE MANAGEMENT SYSTEM");
        System.out.println("=".repeat(50));

        // Define subjects
        String[] subjects = {"Python", "Java", "SQL", "HTML", "CSS"};

        // Main application loop
        while (true) {

            System.out.println("\n1. Evaluate Student");
            System.out.println("2. Exit");

            System.out.print("\nEnter your choice: ");
            String choice = scanner.nextLine().trim();

            // Exit application
            if (choice.equals("2")) {
                System.out.println("Thank you for using the application!");
                break;
            }

            // Validate menu choice
            else if (!choice.equals("1")) {
                System.out.println("Invalid choice. Try again.");
                continue;
            }

            // Get student information
            System.out.print("\nEnter student name: ");
            String studentName = titleCase(scanner.nextLine());

            System.out.println("\nEnter marks for each subject");

            int[] marks = new int[subjects.length];
            int total = 0;

            // Collect subject marks
            for (int i = 0; i < subjects.length; i++) {

                while (true) {

                    System.out.print("Enter " + subjects[i] + " marks: ");
                    String input = scanner.nextLine().trim();

                    int mark;

                    try {
                        mark = Integer.parseInt(input);
                    }

                    catch (NumberFormatException error) {
                        System.out.println("Please enter a valid number.");
                        continue;
                    }

                    // Validate marks
                    if (mark < 0 || mark > 100) {
                        System.out.println(
                            "Marks must be between 0 and 100"
                        );
                        continue;
                    }

                    marks[i] = mark;
                    total += mark;

                    break;
                }
            }

            // Calculate average
            double average = (double) total / subjects.length;

            // Determine grade
            String grade;
            String status;

            if (average >= 90) {
                grade = "A+";
                status = "Excellent";
            }

            else if (average >= 80) {
                grade = "A";
                status = "Very Good";
            }

            else if (average >= 70) {
                grade = "B";
                status = "Good";
            }

            else if (average >= 60) {
                grade = "C";
                status = "Average";
            }

            else if (average >= 50) {
                grade = "D";
                status = "Pass";
            }

            else {
                grade = "F";
                status = "Fail";
            }

            // Check individual subject performance
            int minimumMark = marks[0];

            for (int mark : marks) {
                if (mark < minimumMark) {
                    minimumMark = mark;
                }
            }

            if (minimumMark < 35) {
                status = "Fail";
                grade = "F";
            }

            // Display student report
            System.out.println("\n" + "=".repeat(50));
            System.out.println("              STUDENT REPORT");
            System.out.println("=".repeat(50));

            System.out.println("Student Name : " + studentName);

            System.out.println("-".repeat(50));

            // Display individual subject marks
            for (int i = 0; i < subjects.length; i++) {
                System.out.printf(
                    "%-15s: %5d%n",
                    subjects[i],
                    marks[i]
                );
            }

            System.out.println("-".repeat(50));

            System.out.printf(
                "Total Marks   : %d/%d%n",
                total,
                subjects.length * 100
            );

            System.out.printf("Average       : %.2f%n", average);
            System.out.println("Grade         : " + grade);
            System.out.println("Performance   : " + status);

            System.out.println("=".repeat(50));

            // Ask whether to evaluate another student
            System.out.print(
                "\nDo you want to evaluate another student? (yes/no): "
            );

            String another = scanner.nextLine()
                                    .trim()
                                    .toLowerCase();

            if (!another.equals("yes")) {
                System.out.println("\nApplication closed successfully!");
                break;
            }
        }

        scanner.close();
    }
}