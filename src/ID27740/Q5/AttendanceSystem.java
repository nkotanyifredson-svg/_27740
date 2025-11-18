package ID27740.Q5;

import java.util.Scanner;

public class AttendanceSystem {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final String STUDENT_ID = "27740";

    public static void main(String[] args) {
        System.out.println("   student id  " + STUDENT_ID);
        System.out.println("=== ATTENDANCE MANAGEMENT SYSTEM (Q5) ===");
        AttandanceSummary summary = collectSummary();
        System.out.println();
        summary.displaySummary();
    }

    private static AttandanceSummary collectSummary() {
        int id = readPositiveInt("Entity ID (>0): ");
        String createdDate = readNonEmpty("Created date: ");
        String updatedDate = readNonEmpty("Updated date: ");

        String institutionName = readNonEmpty("Institution name: ");
        String institutionCode = readCode("Institution code (>=3 chars): ", 3);
        String address = readNonEmpty("Institution address: ");

        String departmentName = readNonEmpty("Department name: ");
        String departmentHead = readNonEmpty("Department head: ");

        String courseName = readNonEmpty("Course name: ");
        String courseCode = readNonEmpty("Course code: ");
        int credits = readPositiveInt("Course credits (>0): ");

        String instructorName = readNonEmpty("Instructor name: ");
        String instructorEmail = readEmail("Instructor email: ");
        String instructorPhone = readDigits("Instructor phone (10 digits): ", 10);

        String studentName = readNonEmpty("Student name: ");
        String studentID = readNonEmpty("Student ID: ");
        int age = readPositiveInt("Student age (>0): ");

        String sessionDate = readNonEmpty("Class session date: ");
        String topic = readNonEmpty("Class session topic: ");

        String recordStudentID = readNonEmpty("Attendance record student ID: ");
        String sessionID = readNonEmpty("Attendance session ID: ");
        String status = readStatus("Attendance status (Present/Absent): ");

        String requestDate = readNonEmpty("Leave request date: ");
        String reason = readNonEmpty("Leave reason: ");
        boolean approved = readBoolean("Leave approved? (true/false): ");

        String reportDate = readNonEmpty("Report date: ");
        int totalPresent = readNonNegativeInt("Total present (>=0): ");
        int totalAbsent = readNonNegativeInt("Total absent (>=0): ");

        return new AttandanceSummary(
                id, createdDate, updatedDate,
                institutionName, institutionCode, address,
                departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, instructorEmail, instructorPhone,
                studentName, studentID, age,
                sessionDate, topic,
                recordStudentID, sessionID, status,
                requestDate, reason, approved,
                reportDate, totalPresent, totalAbsent
        );
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(SCANNER.nextLine().trim());
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a positive integer.");
        }
    }

    private static int readNonNegativeInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(SCANNER.nextLine().trim());
                if (value >= 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a number >= 0.");
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Value cannot be empty.");
        }
    }

    private static String readDigits(String prompt, int length) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.matches("\\d{" + length + "}")) {
                return line;
            }
            System.out.println("Enter exactly " + length + " digits.");
        }
    }

    private static String readCode(String prompt, int minLength) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.length() >= minLength) {
                return line;
            }
            System.out.println("Enter at least " + minLength + " characters.");
        }
    }

    private static String readEmail(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
                return line;
            }
            System.out.println("Invalid email address.");
        }
    }

    private static String readStatus(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.equalsIgnoreCase("Present") || line.equalsIgnoreCase("Absent")) {
                return line.substring(0, 1).toUpperCase() + line.substring(1).toLowerCase();
            }
            System.out.println("Enter Present or Absent.");
        }
    }

    private static boolean readBoolean(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim().toLowerCase();
            if (line.equals("true") || line.equals("false")) {
                return Boolean.parseBoolean(line);
            }
            System.out.println("Enter true or false.");
        }
    }
}


