package ID27740.Q3;

public class TaxPayment extends TaxAssessment {
    private String paymentDate;
    private double paymentAmount;

    public TaxPayment(int id, String createdDate, String updatedDate,
                      String authorityName, String region, String email,
                      String categoryName, double rate, String code,
                      String tin, String taxpayerName, String address,
                      String employerName, String employerTIN, String contact,
                      String employeeName, double salary, String employeeTIN,
                      String declarationMonth, double totalIncome,
                      String assessmentDate, double assessedTax,
                      String paymentDate, double paymentAmount) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                declarationMonth, totalIncome, assessmentDate, assessedTax);
        setPaymentDate(paymentDate);
        setPaymentAmount(paymentAmount);
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        if (paymentDate == null || paymentDate.trim().isEmpty()) {
            throw new TaxDataException("Payment date cannot be empty");
        }
        this.paymentDate = paymentDate;
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(double paymentAmount) {
        if (paymentAmount <= 0) {
            throw new TaxDataException("Payment amount must be > 0");
        }
        this.paymentAmount = paymentAmount;
    }
}

