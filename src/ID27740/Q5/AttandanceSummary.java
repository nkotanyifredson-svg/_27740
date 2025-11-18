package ID27740.Q5;

public final class AttandanceSummary extends LeaveRequest {
    private String reportDate;
    private int totalPresent;
    private int totalAbsent;

    public AttandanceSummary(int id, String createdDate, String updatedDate,
                             String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, int credits,
                             String instructorName, String email, String phone,
                             String studentName, String studentID, int age,
                             String sessionDate, String topic,
                             String recordStudentID, String sessionID, String status,
                             String requestDate, String reason, boolean approved,
                             String reportDate, int totalPresent, int totalAbsent) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone, studentName, studentID, age,
                sessionDate, topic, recordStudentID, sessionID, status,
                requestDate, reason, approved);
        setReportDate(reportDate);
        setTotalPresent(totalPresent);
        setTotalAbsent(totalAbsent);
    }

    public String getReportDate() {
        return reportDate;
    }

    public void setReportDate(String reportDate) {
        if (reportDate == null || reportDate.trim().isEmpty()) {
            throw new IllegalArgumentException("Report date cannot be empty");
        }
        this.reportDate = reportDate;
    }

    public int getTotalPresent() {
        return totalPresent;
    }

    public void setTotalPresent(int totalPresent) {
        if (totalPresent < 0) {
            throw new IllegalArgumentException("Total present must be >= 0");
        }
        this.totalPresent = totalPresent;
    }

    public int getTotalAbsent() {
        return totalAbsent;
    }

    public void setTotalAbsent(int totalAbsent) {
        if (totalAbsent < 0) {
            throw new IllegalArgumentException("Total absent must be >= 0");
        }
        this.totalAbsent = totalAbsent;
    }

    public double generateSummary() {
        int totalSessions = totalPresent + totalAbsent;
        if (totalSessions == 0) {
            return 0.0;
        }
        return (totalPresent / (double) totalSessions) * 100.0;
    }

    public void displaySummary() {
        System.out.println("----- ATTENDANCE SUMMARY -----");
        System.out.println("Institution: " + getInstitutionName() + " [" + getCode() + "]");
        System.out.println("Department: " + getDepartmentName() + " (" + getDepartmentHead() + ")");
        System.out.println("Course: " + getCourseName() + " (" + getCourseCode() + "), Credits: " + getCredits());
        System.out.println("Instructor: " + getInstructorName() + " | " + getEmail());
        System.out.println("Student: " + getStudentName() + " (ID: " + getStudentID() + ", Age: " + getAge() + ")");
        System.out.println("Session: " + getSessionDate() + " - " + getTopic());
        System.out.println("Report Date: " + reportDate);
        System.out.println("Total Present: " + totalPresent);
        System.out.println("Total Absent: " + totalAbsent);
        System.out.println("Attendance Percentage: " + String.format("%.2f%%", generateSummary()));
        System.out.println("-------------------------------");
    }
}



