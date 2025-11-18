package ID27740.Q4;

public class Department extends Organization {
    private String deptName;
    private String deptCode;

    public Department(int id, String createdDate, String updatedDate,
                      String orgName, String orgCode, String contactEmail,
                      String deptName, String deptCode) {
        super(id, createdDate, updatedDate, orgName, orgCode, contactEmail);
        setDeptName(deptName);
        setDeptCode(deptCode);
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        if (deptName == null || deptName.trim().isEmpty()) {
            throw new IllegalArgumentException("Department name cannot be empty");
        }
        this.deptName = deptName;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptCode(String deptCode) {
        if (deptCode == null || deptCode.trim().length() < 3) {
            throw new IllegalArgumentException("Dept code must be at least 3 chars");
        }
        this.deptCode = deptCode;
    }
}


