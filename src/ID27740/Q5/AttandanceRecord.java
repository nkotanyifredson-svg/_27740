package ID27740.Q5;

public class AttandanceRecord extends ClassSession {
    private String recordStudentID;
    private String sessionID;
    private String status; // Present/Absent

    public AttandanceRecord(int id, String createdDate, String updatedDate,
                            String institutionName, String code, String address,
                            String departmentName, String departmentHead,
                            String courseName, String courseCode, int credits,
                            String instructorName, String email, String phone,
                            String studentName, String studentID, int age,
                            String sessionDate, String topic,
                            String recordStudentID, String sessionID, String status) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone, studentName, studentID, age,
                sessionDate, topic);
        setRecordStudentID(recordStudentID);
        setSessionID(sessionID);
        setStatus(status);
    }

    public String getRecordStudentID() {
        return recordStudentID;
    }

    public void setRecordStudentID(String recordStudentID) {
        if (recordStudentID == null || recordStudentID.trim().isEmpty()) {
            throw new IllegalArgumentException("Record student ID cannot be empty");
        }
        this.recordStudentID = recordStudentID;
    }

    public String getSessionID() {
        return sessionID;
    }

    public void setSessionID(String sessionID) {
        if (sessionID == null || sessionID.trim().isEmpty()) {
            throw new IllegalArgumentException("Session ID cannot be empty");
        }
        this.sessionID = sessionID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || !(status.equalsIgnoreCase("Present") || status.equalsIgnoreCase("Absent"))) {
            throw new IllegalArgumentException("Status must be Present or Absent");
        }
        this.status = status.substring(0, 1).toUpperCase() + status.substring(1).toLowerCase();
    }
}


