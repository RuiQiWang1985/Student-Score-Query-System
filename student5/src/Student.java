import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Manages student data & query functions
 */
public class Student {
    private static ArrayList<String> studentIDs = new ArrayList<>(); // Store student IDs
    private static String[] scores; // Store student scores
    private static ArrayList<String> studentNames = new ArrayList<>(); // Store student names

    /**
     * Init student data (IDs, scores, names)
     */
    public static void initStudents() {
        // Add student IDs 1-49
        studentIDs.add("1"); studentIDs.add("2"); studentIDs.add("3"); studentIDs.add("4"); studentIDs.add("5");
        studentIDs.add("6"); studentIDs.add("7"); studentIDs.add("8"); studentIDs.add("9"); studentIDs.add("10");
        studentIDs.add("11"); studentIDs.add("12"); studentIDs.add("13"); studentIDs.add("14"); studentIDs.add("15");
        studentIDs.add("16"); studentIDs.add("17"); studentIDs.add("18"); studentIDs.add("19"); studentIDs.add("20");
        studentIDs.add("21"); studentIDs.add("22"); studentIDs.add("23"); studentIDs.add("24"); studentIDs.add("25");
        studentIDs.add("26"); studentIDs.add("27"); studentIDs.add("28"); studentIDs.add("29"); studentIDs.add("30");
        studentIDs.add("31"); studentIDs.add("32"); studentIDs.add("33"); studentIDs.add("34"); studentIDs.add("35");
        studentIDs.add("36"); studentIDs.add("37"); studentIDs.add("38"); studentIDs.add("39"); studentIDs.add("40");
        studentIDs.add("41"); studentIDs.add("42"); studentIDs.add("43"); studentIDs.add("44"); studentIDs.add("45");
        studentIDs.add("46"); studentIDs.add("47"); studentIDs.add("48"); studentIDs.add("49");

        // Init scores array
        scores = new String[]{"125", "89", "81", "86", "79", "109", "92", "99", "102", "86",
                "94", "91", "95", "74", "90", "78", "60", "58", "87", "59",
                "80", "62", "92", "102", "88", "65", "91", "89", "71", "104",
                "83", "108", "84", "95", "59", "78", "78", "77", "105", "64",
                "50", "110", "81", "80", "91", "85", "96", "88", "79"};

        // Generate sample names
        String[] surnames = {"Zhang", "Li", "Wang", "Liu", "Chen", "Yang", "Zhao", "Huang", "Zhou", "Wu"};
        String[] givenNames = {"Ming", "Hua", "Qiang", "Wei", "Fang", "Na", "Lei", "Jing", "Jun", "Jie"};
        studentNames.clear();
        for (int i = 0; i < studentIDs.size(); i++) {
            String name = surnames[i % surnames.length] + givenNames[i % givenNames.length];
            studentNames.add(name + (i / 10 + 1));
        }
    }

    // Check if student ID exists
    public static boolean checkStudentID(String studentID) {
        return studentIDs.contains(studentID);
    }

    // Get score by student ID
    public static String getScore(String studentID) {
        int index = studentIDs.indexOf(studentID);
        return index != -1 ? scores[index] : "Student not found";
    }

    // Get name by student ID
    public static String getName(String studentID) {
        int index = studentIDs.indexOf(studentID);
        return index != -1 ? studentNames.get(index) : "Unknown";
    }

    // Get all student IDs
    public static ArrayList<String> getStudentIDs() {
        return studentIDs;
    }

    // Get all scores
    public static String[] getScores() {
        return scores;
    }

    // Get all student names
    public static ArrayList<String> getStudentNames() {
        return studentNames;
    }

    // Get students sorted by score (high to low)
    public static ArrayList<String[]> getStudentsSortedByScore() {
        ArrayList<String[]> studentInfoList = new ArrayList<>();
        // Add [ID, Name, Score] to list
        for (int i = 0; i < studentIDs.size(); i++) {
            String[] studentInfo = {studentIDs.get(i), studentNames.get(i), scores[i]};
            studentInfoList.add(studentInfo);
        }
        // Sort by score descending
        Collections.sort(studentInfoList, (s1, s2) -> Integer.parseInt(s2[2]) - Integer.parseInt(s1[2]));
        return studentInfoList;
    }

    // Calculate student rank (support tie ranks)
    public static int getStudentRank(String studentID) {
        if (!checkStudentID(studentID)) return -1; // Invalid ID

        int targetScore = Integer.parseInt(getScore(studentID));
        ArrayList<String[]> sortedList = getStudentsSortedByScore();

        int rank = 1;
        int prevScore = Integer.parseInt(sortedList.get(0)[2]);

        // Traverse sorted list to get rank
        for (int i = 0; i < sortedList.size(); i++) {
            String[] s = sortedList.get(i);
            int currScore = Integer.parseInt(s[2]);

            if (currScore < prevScore) {
                rank = i + 1;
                prevScore = currScore;
            }
            if (s[0].equals(studentID)) return rank;
        }
        return -1;
    }
}