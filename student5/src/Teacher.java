import java.util.ArrayList;
import java.util.List;

/**
 * Manages teacher data & query functions
 */
public class Teacher {
    private static List<String> teacherIDs = new ArrayList<>(); // Store teacher IDs

    // Init teacher data
    public static void initTeachers() {
        teacherIDs.add("001");
        teacherIDs.add("002");
        teacherIDs.add("003");
    }

    // Check if teacher ID exists
    public static boolean checkTeacherID(String teacherID) {
        return teacherIDs.contains(teacherID);
    }

    // Show all scores in original order
    public static void showAllStudentScores() {
        List<String> ids = Student.getStudentIDs();
        String[] scores = Student.getScores();
        ArrayList<String> names = Student.getStudentNames();

        if (ids.isEmpty()) {
            System.out.println("No student data");
            return;
        }

        System.out.println("\n=== All Student Scores (Original Order) ===");
        System.out.println("ID\tName\tScore");
        System.out.println("----------------------");
        for (int i = 0; i < ids.size(); i++) {
            System.out.println(ids.get(i) + "\t" + names.get(i) + "\t" + scores[i]);
        }
    }

    // Show scores sorted by rank
    public static void showSortedStudentScores() {
        ArrayList<String[]> sortedList = Student.getStudentsSortedByScore();

        if (sortedList.isEmpty()) {
            System.out.println("No student data");
            return;
        }

        System.out.println("\n=== Student Score Ranking ===");
        System.out.println("Rank\tID\tName\tScore");
        System.out.println("--------------------------");
        for (int i = 0; i < sortedList.size(); i++) {
            String[] s = sortedList.get(i);
            System.out.println((i + 1) + "\t" + s[0] + "\t" + s[1] + "\t" + s[2]);
        }
    }

    // Show single student's score
    public static void showSingleStudentScore(String studentID) {
        if (Student.checkStudentID(studentID)) {
            String name = Student.getName(studentID);
            String score = Student.getScore(studentID);
            System.out.println("ID: " + studentID + ", Name: " + name + ", Score: " + score);
        } else {
            System.out.println("Student ID not found");
        }
    }

    // Calculate average score
    public static double calculateAverageScore() {
        String[] scores = Student.getScores();
        if (scores == null || scores.length == 0) return 0.0;

        int total = 0;
        for (String s : scores) {
            try {
                total += Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Invalid score: " + s);
            }
        }
        return (double) total / scores.length;
    }

    // Show average score
    public static void showAverageScore() {
        double avg = calculateAverageScore();
        if (avg == 0 && Student.getScores().length == 0) {
            System.out.println("No student data");
        } else {
            System.out.printf("\n=== Average Score ===\nAverage: %.2f\n", avg);
        }
    }
}
