package ID27740.Q4;

public final class ProcurementReport extends Invoice {
    private String reportDate;
    private String summary;

    public ProcurementReport(int id, String createdDate, String updatedDate,
                             String orgName, String orgCode, String contactEmail,
                             String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, String orderDate, double totalAmount,
                             String deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             String reportDate, String summary) {
        super(id, createdDate, updatedDate, orgName, orgCode, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy,
                inspectorName, status, remarks,
                invoiceNo, invoiceAmount);
        setReportDate(reportDate);
        setSummary(summary);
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

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        if (summary == null || summary.trim().isEmpty()) {
            throw new IllegalArgumentException("Summary cannot be empty");
        }
        this.summary = summary;
    }

    public double calculateTotal() {
        // total purchase = quantity * unit price or invoice amount
        return getQuantity() * getUnitPrice();
    }

    public void displayReport() {
        System.out.println("----- PROCUREMENT REPORT -----");
        System.out.println("Organization: " + getOrgName() + " [" + getOrgCode() + "]");
        System.out.println("Department: " + getDeptName() + " (" + getDeptCode() + ")");
        System.out.println("Supplier: " + getSupplierName() + " (TIN: " + getSupplierTIN() + ")");
        System.out.println("Product: " + getProductName() + " x " + getQuantity() + " @ " + getUnitPrice());
        System.out.println("PO: " + getPoNumber() + " on " + getOrderDate());
        System.out.println("Delivery: " + getDeliveryDate() + " by " + getDeliveredBy());
        System.out.println("Inspection: " + getInspectorName() + " - " + getStatus());
        System.out.println("Invoice: " + getInvoiceNo() + " amount $" + getInvoiceAmount());
        System.out.println("Report Date: " + reportDate);
        System.out.println("Summary: " + summary);
        System.out.println("Calculated Total Purchase: $" + calculateTotal());
        System.out.println("--------------------------------");
    }
}


