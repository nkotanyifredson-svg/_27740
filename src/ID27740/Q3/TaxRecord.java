package ID27740.Q3;

public final class TaxRecord extends TaxPayment {
    private String receiptNo;
    private double totalTax;
    private double credits;

    public TaxRecord(int id, String createdDate, String updatedDate,
                     String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     String assessmentDate, double assessedTax,
                     String paymentDate, double paymentAmount,
                     String receiptNo, double totalTax, double credits) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                declarationMonth, totalIncome, assessmentDate, assessedTax,
                paymentDate, paymentAmount);
        setReceiptNo(receiptNo);
        setTotalTax(totalTax);
        setCredits(credits);
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        if (receiptNo == null || receiptNo.trim().isEmpty()) {
            throw new TaxDataException("Receipt number cannot be empty");
        }
        this.receiptNo = receiptNo;
    }

    public double getTotalTax() {
        return totalTax;
    }

    public void setTotalTax(double totalTax) {
        if (totalTax < 0) {
            throw new TaxDataException("Total tax must be >= 0");
        }
        this.totalTax = totalTax;
    }

    public double getCredits() {
        return credits;
    }

    public void setCredits(double credits) {
        if (credits < 0) {
            throw new TaxDataException("Credits must be >= 0");
        }
        this.credits = credits;
    }

    public double computeTax() {
        double salary = getSalary();
        double rate = getRate();
        double taxPayable = (salary * rate) - credits;
        return taxPayable > 0 ? taxPayable : 0;
    }
}

