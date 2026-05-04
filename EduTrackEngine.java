/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author pc
 */
package com.mycompany.edutrackproject;

public class EduTrackEngine {

    public static double calculateAverage(double[] grades) {
        if (grades.length == 0) return 0;

        double sum = 0;
        for (int i = 0; i < grades.length; i++) {
           double value = grades[i];

            if (value < 0 || value > 100) {
                value = 0;
            }
            sum += value;
        }
        return sum / grades.length;
    }
    
    
 public static double calculateAverage(double a, double b, double c) {
    return (a + b + c) / 3;
}

    public static String getLetterGrade(double avg) {
        if (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return "D";
        else return "F";
    }

    public static boolean isPassing(double avg) {
        return avg >= 60;
    }

    public static int linearSearch(double[] arr, double target) {
    for (int i = 0; i < arr.length; i++) {
        if (Math.abs(arr[i] - target) < 0.5) return i;
    }
    return -1;
}
    

    public static int[] countGrades(String[] grades) {
        int[] count = new int[5];

        for (int i = 0; i < grades.length; i++) {
            switch (grades[i]) {
                case "A": count[0]++; break;
                case "B": count[1]++; break;
                case "C": count[2]++; break;
                case "D": count[3]++; break;
                case "F": count[4]++; break;
            }
        }
        return count;
    }
    
    public static void printStudentReport(String name, double[] grades) {
    double avg = calculateAverage(grades);
    String grade = getLetterGrade(avg);
    boolean pass = isPassing(avg);

    System.out.printf("%s | Avg: %.2f | Grade: %s | %s\n",
        name, avg, grade, (pass ? "PASS" : "FAIL"));    
}
    
    
//        public static void main(String[] args) {
//        double[] g = {80, 90, 100};
//        double[] g2 = {50, 40, 30};
//        
//        printStudentReport("Test", g);
//        printStudentReport("Test2", g2);
//        
//    }
}