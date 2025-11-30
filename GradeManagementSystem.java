import java.util.Scanner;

public class GradeManagementSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        String[] names = new String[n];
        int[] marks = new int[n];

        // Input student data
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of Student " + (i + 1));
            System.out.print("Name: ");
            names[i] = sc.next();

            System.out.print("Marks (0–100): ");
            marks[i] = sc.nextInt();
        }

        System.out.println("\n----- Grade Report -----");

        // Display student grades
        for (int i = 0; i < n; i++) {
            double avg = marks[i];  // Since only one subject, average = marks

            String grade = getGrade(avg);

            System.out.println("\nStudent: " + names[i]);
            System.out.println("Marks  : " + marks[i]);
            System.out.println("Average: " + avg);
            System.out.println("Grade  : " + grade);
        }

        sc.close();
    }

    // Method to calculate grade based on average
    public static String getGrade(double avg) {
        if (avg >= 90) return "A";
        else if (avg >= 75) return "B";
        else if (avg >= 60) return "C";
        else if (avg >= 40) return "D";
        else return "F";
    }
}
