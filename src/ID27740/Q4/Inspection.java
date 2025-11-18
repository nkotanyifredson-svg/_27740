package ID27740.Q4;

public class Inspection extends Delivery {
    private String inspectorName;
    private String status; // Passed/Failed
    private String remarks;

    public Inspection(int id, String createdDate, String updatedDate,
                      String orgName, String orgCode, String contactEmail,
                      String deptName, String deptCode,
                      String supplierName, String supplierTIN, String contact,
                      String productName, double unitPrice, int quantity,
                      String poNumber, String orderDate, double totalAmount,
                      String deliveryDate, String deliveredBy,
                      String inspectorName, String status, String remarks) {
        super(id, createdDate, updatedDate, orgName, orgCode, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy);
        setInspectorName(inspectorName);
        setStatus(status);
        setRemarks(remarks);
    }

    public String getInspectorName() {
        return inspectorName;
    }

    public void setInspectorName(String inspectorName) {
        if (inspectorName == null || inspectorName.trim().isEmpty()) {
            throw new IllegalArgumentException("Inspector name cannot be empty");
        }
        this.inspectorName = inspectorName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || !(status.equalsIgnoreCase("Passed") || status.equalsIgnoreCase("Failed"))) {
            throw new IllegalArgumentException("Status must be Passed or Failed");
        }
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        if (remarks == null || remarks.trim().isEmpty()) {
            throw new IllegalArgumentException("Remarks cannot be empty");
        }
        this.remarks = remarks;
    }
}


