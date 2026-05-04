package com.mycompany.edutrackproject;

import static com.mycompany.edutrackproject.EduTrackApp.GLOBAL_SUBJECTS;
import java.util.Scanner;

public class EduTrackAnalyzer {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Arrays to store data
        String[] names = new String[100];
        double[][] grades = new double[100][GLOBAL_SUBJECTS.length];
        double[] averages = new double[100];
        String[] letters = new String[100];

        // 1. Input Section
        int count = inputStudentData(input, names, grades, averages, letters);

        if (count == 0) {
            System.out.println("No students recorded");
            return;
        }

        // 2. Output Report Section
        displayReport(count, names, grades, averages, letters);

        // 3. Summary Statistics Section
        displaySummary(count, names, averages, letters);
    }

    /**
     * Handles the user input loop for student names and grades.
     */
    public static int inputStudentData(Scanner input, String[] names, double[][] grades, double[] averages, String[] letters) {
        int count = 0;
        while (count < 100) {
            System.out.print("Enter name (or done): ");
            String name = input.next();

            if (name.equalsIgnoreCase("done")) break;

            names[count] = name;

            for (int j = 0; j < GLOBAL_SUBJECTS.length; j++) {
                grades[count][j] = getValidGrade(input, GLOBAL_SUBJECTS[j]);
            }

            averages[count] = EduTrackEngine.calculateAverage(grades[count]);
            letters[count] = EduTrackEngine.getLetterGrade(averages[count]);

            count++;
        }
        return count;
    }

    /**
     * Helper method to validate grade input (0-100).
     */
    private static double getValidGrade(Scanner input, String subject) {
        double g;
        System.out.print("Enter grade for " + subject + ": ");
        while (true) {
            if (input.hasNextDouble()) {
                g = input.nextDouble();
                if (g >= 0 && g <= 100) return g;
            } else {
                input.next(); // consume invalid input
            }
            System.out.print("Invalid grade (0-100), enter again: ");
        }
    }

    /**
     * Prints the formatted table of students.
     */
    public static void displayReport(int count, String[] names, double[][] grades, double[] averages, String[] letters) {
        System.out.println("\n============================================================================================================");
        System.out.println("                                         EduTrack Class Report                                              ");
        System.out.println("============================================================================================================");

        // Header
        System.out.printf("%-4s %-15s", "No.", "Name");
        for (String sub : GLOBAL_SUBJECTS) {
            String shortName = sub.length() > 5 ? sub.substring(0, 5) : sub;
            System.out.printf(" %-6s", shortName);
        }
        System.out.printf(" %-7s %-7s %-7s\n", "Avg", "Grade", "Status");
        
        System.out.print("---- ---------------");
        for (int i = 0; i < GLOBAL_SUBJECTS.length; i++) System.out.print(" ------");
        System.out.println(" ------- ------- -------");

        // Data
        for (int i = 0; i < count; i++) {
            System.out.printf("%-4d %-15s", (i + 1), names[i]);
            for (int j = 0; j < GLOBAL_SUBJECTS.length; j++) {
                System.out.printf(" %-6.1f", grades[i][j]);
            }
            String status = (averages[i] >= 60 ? "PASS" : "FAIL");
            System.out.printf(" %-7.1f %-7s %-7s\n", averages[i], letters[i], status);
        }
    }

    /**
     * Calculates and displays the final statistics.
     */
    public static void displaySummary(int count, String[] names, double[] averages, String[] letters) {
        double total = 0;
        int topIdx = 0, minIdx = 0;
        int pass = 0;

        for (int i = 0; i < count; i++) {
            total += averages[i];
            if (averages[i] > averages[topIdx]) topIdx = i;
            if (averages[i] < averages[minIdx]) minIdx = i;
            if (averages[i] >= 60) pass++;
        }

        double classAvg = total / count;
        
        // Prepare letters for the engine count method
        String[] validLetters = new String[count];
        System.arraycopy(letters, 0, validLetters, 0, count);
        int[] gradeCount = EduTrackEngine.countGrades(validLetters);

        System.out.println("============================================================================================================");
        System.out.printf("Class Average  : %.1f\n", classAvg);
        System.out.printf("Top Student    : %s (%.1f)\n", names[topIdx], averages[topIdx]);
        System.out.printf("Bottom Student : %s (%.1f)\n", names[minIdx], averages[minIdx]);
        
        char[] labels = {'A', 'B', 'C', 'D', 'F'};
        for (int i = 0; i < gradeCount.length; i++) {
            System.out.printf("Grade %c Count  : %d\n", labels[i], gradeCount[i]);
        }
        
        System.out.printf("Passing        : %-3d |  Failing: %d\n", pass, (count - pass));
        System.out.println("============================================================================================================");
    }
}