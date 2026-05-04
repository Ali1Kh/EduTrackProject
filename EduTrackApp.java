package com.mycompany.edutrackproject;

import java.util.Scanner;

public class EduTrackApp {

    public static final String[] GLOBAL_SUBJECTS = {
        "Java", "Math", "English", "Physics", "Chemistry", 
        "History", "Biology", "Database", "Networking", "Security"
    };
    
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Student[] students = new Student[10];
        int count = 0;

        while (true) {
            displayMenu();

            System.out.print("Enter Your Choice: ");
            int choice = input.nextInt();
            input.nextLine(); // FIX

            switch (choice) {
                case 1:
                    count = addStudent(input, students, count);
                    break;

                case 2:
                    showAllStudents(students, count);
                    break;

                case 3:
                    searchByName(input, students, count);
                    break;

                case 4:
                    showTopStudent(students, count);
                    break;

                case 5:
                    showBottomStudent(students, count);
                    break;

                case 6:
                    showStatistics(students, count);
                    break;

                case 7:
                    searchByAverage(input, students, count);
                    break;

                case 8:
                    System.out.println("Goodbye 👋");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // --- New Methods ---

    public static void displayMenu() {
      System.out.println("\n1 Add Student");
            System.out.println("2 Display All Students");
            System.out.println("3 Search Student By Name");
            System.out.println("4 Show Top Student");
            System.out.println("5 Show Last Student");
            System.out.println("6 Show Class SStatistics");
            System.out.println("7 Search by Average");
            System.out.println("8 Exit");
    }

    public static int addStudent(Scanner input, Student[] students, int count) {
        if (count == 10) {
            System.out.println("Class is full!");
            return count;
        }

        System.out.print("Name: ");
        String name = input.nextLine();

        Subject[] studentSubjects = new Subject[GLOBAL_SUBJECTS.length];
        
        for (int i = 0; i < GLOBAL_SUBJECTS.length; i++) {
            double sGrade = getValidGrade(input, GLOBAL_SUBJECTS[i]);
            studentSubjects[i] = new Subject(GLOBAL_SUBJECTS[i], sGrade);
        }
        students[count] = new Student(name, studentSubjects);
        return ++count;
    }

    public static void showAllStudents(Student[] students, int count) {
        if (count == 0) {
            System.out.println("No students available");
            return;
        }
        showAll(students, count);
    }

    public static void searchByName(Scanner input, Student[] students, int count) {
        if (count == 0) {
            System.out.println("No students available");
            return;
        }

        System.out.print("Enter name: ");
        String search = input.nextLine();

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (students[i].name.equalsIgnoreCase(search)) {
                students[i].printRecord();
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Student not found");
    }

    public static void showTopStudent(Student[] students, int count) {
        if (count == 0) {
            System.out.println("No students available");
            return;
        }

        double max = students[0].average;
        int index = 0;

        for (int i = 1; i < count; i++) {
            if (students[i].average > max) {
                max = students[i].average;
                index = i;
            }
        }

        System.out.println("Top Student:");
        students[index].printRecord();
    }

    public static void showBottomStudent(Student[] students, int count) {
        if (count == 0) {
            System.out.println("No students available");
            return;
        }

        double min = students[0].average;
        int minIndex = 0;

        for (int i = 1; i < count; i++) {
            if (students[i].average < min) {
                min = students[i].average;
                minIndex = i;
            }
        }

        System.out.println("Bottom Student:");
        students[minIndex].printRecord();
    }

    public static void showStatistics(Student[] students, int count) {
        if (count == 0) {
            System.out.println("No students available");
            return;
        }

        System.out.println("============================================================================================================");
        System.out.println("                                         EduTrack Class Report                                              ");
        System.out.println("============================================================================================================");
        
        System.out.printf("%-4s %-15s", "No.", "Name");
        for (String subName : GLOBAL_SUBJECTS) {
            String shortName = subName.length() > 5 ? subName.substring(0, 5) : subName;
            System.out.printf(" %-6s", shortName); 
        }
        System.out.printf(" %-7s %-7s %-7s\n", "Avg", "Grade", "Status");
        
        System.out.print("---- ---------------");
        for (int i = 0; i < GLOBAL_SUBJECTS.length; i++) System.out.print(" ------");
        System.out.println(" ------- ------- -------");

        double totalClassAverage = 0;
        Student topStudent = students[0];

        for (int i = 0; i < count; i++) {
            Student s = students[i];
            totalClassAverage += s.average;
            if (s.average > topStudent.average) topStudent = s;

            System.out.printf("%-4d %-15s", (i + 1), s.name);
            
            for (Subject sub : s.subjects) {
                System.out.printf(" %-6.1f", sub.grade);
            }
            
            System.out.printf(" %-7.1f %-7s %-7s\n", 
                s.average, s.letterGrade, (s.isPassing ? "PASS" : "FAIL"));
        }

        double classAvg = totalClassAverage / count;
        String[] gradesArr = new String[count];
        int passCount = 0;
        for (int i = 0; i < count; i++) {
            gradesArr[i] = students[i].letterGrade;
            if (students[i].isPassing) passCount++;
        }
        int[] gradeCounts = EduTrackEngine.countGrades(gradesArr);

        System.out.println("============================================================================================================");
        System.out.printf("Class Average  : %.1f\n", classAvg);
        System.out.printf("Top Student    : %s (%.1f)\n", topStudent.name, topStudent.average);
        
        char[] gradeLabels = {'A', 'B', 'C', 'D', 'F'};
        for (int i = 0; i < gradeCounts.length; i++) {
            System.out.printf("Grade %c Count  : %d\n", gradeLabels[i], gradeCounts[i]);
        }
        
        System.out.printf("Passing        : %-3d |  Failing: %d\n", passCount, (count - passCount));
        System.out.println("============================================================================================================");
    }

    public static void searchByAverage(Scanner input, Student[] students, int count) {
        if (count == 0) {
            System.out.println("No students available");
            return;
        }

        System.out.print("Enter average to search: ");
        double target = input.nextDouble();
        input.nextLine();
        
        double[] avgs = new double[count];
        for (int i = 0; i < count; i++) {
            avgs[i] = students[i].average;
        }

        int result = EduTrackEngine.linearSearch(avgs, target);

        if (result != -1) {
            System.out.println("Student found:");
            students[result].printRecord();
        } else {
            System.out.println("No student with this average");
        }
    }

    // --- Original Helper Methods ---

    public static double getValidGrade(Scanner input, String subject) {
        double grade;
        while (true) {
            System.out.print(subject + ": ");
            if (input.hasNextDouble()) {
                grade = input.nextDouble();
                if (grade >= 0 && grade <= 100) {
                    return grade;
                } else {
                    System.out.println("Invalid grade! (0 - 100)");
                }
            } else {
                System.out.println("Please enter a number!");
                input.next(); 
            }
        }
    }

    public static void showAll(Student[] students, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println("====================");
            students[i].printRecord();
        }
    }
}