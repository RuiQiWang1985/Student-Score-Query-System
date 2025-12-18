import java.util.Scanner;

/**
 * Student Score Query System - Main Entry
 */
public class Main {
    public static void main(String[] args) {
        // Init teacher & student data
        Teacher.initTeachers();
        Student.initStudents();

        // Get user input
        Scanner input = new Scanner(System.in);

        // Show identity menu
        System.out.println("Please choose your identity");
        System.out.println("1. Teacher");
        System.out.println("2. Student");

        String choice = input.next();

        // Student: Query own score & rank
        if ("2".equals(choice)) {
            System.out.println("Welcome to check your scores");
            System.out.println("Please enter your student ID");
            String studentID = input.next();

            if (Student.checkStudentID(studentID)) {
                System.out.println("Hello! Here are your scores");
                // Get student info
                String name = Student.getName(studentID);
                String score = Student.getScore(studentID);
                int rank = Student.getStudentRank(studentID);
                System.out.println("Name: " + name + ", Score: " + score + ", Rank: " + rank);
            } else {
                System.out.println("Sorry, student not found");
            }
        }
        // Teacher: Multi-function query
        else if ("1".equals(choice)) {
            System.out.println("Welcome to check student scores");
            System.out.println("Please enter your teacher ID");
            String teacherID = input.next();

            if (Teacher.checkTeacherID(teacherID)) {
                System.out.println("Hello! Please choose query method");
                System.out.println("1. Query single student score");
                System.out.println("2. View all student scores (original order)");
                System.out.println("3. View score ranking (high to low)");
                System.out.println("4. Calculate average score");

                String queryChoice = input.next();
                // Execute selected function
                if ("1".equals(queryChoice)) {
                    System.out.println("Please enter student ID");
                    Teacher.showSingleStudentScore(input.next());
                } else if ("2".equals(queryChoice)) {
                    Teacher.showAllStudentScores();
                } else if ("3".equals(queryChoice)) {
                    Teacher.showSortedStudentScores();
                } else if ("4".equals(queryChoice)) {
                    Teacher.showAverageScore();
                } else {
                    System.out.println("Invalid query choice");
                }
            } else {
                System.out.println("Sorry, teacher not found");
            }
        } else {
            System.out.println("Invalid identity choice");
        }

        input.close(); // Close scanner
    }
}