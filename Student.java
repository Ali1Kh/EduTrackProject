package com.mycompany.edutrackproject;

public class Student {

    public String name;
    public Subject[] subjects; // Dynamic array of subjects
    
    public double average;
    public String letterGrade;
    public boolean isPassing;

    public Student(String name, Subject[] subjects) {
        this.name = name;
        this.subjects = subjects;
        
        // Extract grades into a double array for the Engine to process
        double[] gradeValues = new double[subjects.length];
        for (int i = 0; i < subjects.length; i++) {
            gradeValues[i] = subjects[i].grade;
        }

        this.average = EduTrackEngine.calculateAverage(gradeValues);
        this.letterGrade = EduTrackEngine.getLetterGrade(this.average);
        this.isPassing = EduTrackEngine.isPassing(this.average);
    }

   public void printRecord() {
        System.out.println("------------------------------------");
        System.out.printf("%-10s : %s\n", "Student", name);
        
        
        // Loop through the subjects dynamically
        for (Subject s : subjects) {
            System.out.printf("%-10s : %.1f\n", s.subjectName, s.grade);
        }
        
        System.out.printf("%-10s : %s\n", "Grade", letterGrade);
        System.out.printf("%-10s : %.1f\n", "Average", average);
        System.out.printf("%-10s : %s\n", "Status", (isPassing ? "PASS" : "FAIL"));
        System.out.println("------------------------------------");
    }
}