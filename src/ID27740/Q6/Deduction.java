package ID27740.Q6;

public class Deduction extends SalaryStructure {
    private double rssbContribution;
    private double payeTax;
    private double loanDeduction;

    public Deduction(int id, String createdDate, String updatedDate,
                     String orgName, String orgCode, String rssbNumber, String contactEmail,
                     String deptName, String deptCode, String managerName,
                     int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                     int month, int year, String startDate, String endDate,
                     double basicPay, double transportAllowance, double housingAllowance,
                     double rssbContribution, double payeTax, double loanDeduction) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance);
        setRssbContribution(rssbContribution);
        setPayeTax(payeTax);
        setLoanDeduction(loanDeduction);
    }

    public double getRssbContribution() {
        return rssbContribution;
    }

    public void setRssbContribution(double rssbContribution) {
        double expected = getBasicPay() * 0.05;
        if (Math.abs(rssbContribution - expected) > 0.01) {
            throw new IllegalArgumentException("RSSB contribution must be 5% of basic pay");
        }
        this.rssbContribution = rssbContribution;
    }

    public double getPayeTax() {
        return payeTax;
    }

    public void setPayeTax(double payeTax) {
        if (payeTax < 0) {
            throw new IllegalArgumentException("PAYE tax must be >= 0");
        }
        this.payeTax = payeTax;
    }

    public double getLoanDeduction() {
        return loanDeduction;
    }

    public void setLoanDeduction(double loanDeduction) {
        if (loanDeduction < 0) {
            throw new IllegalArgumentException("Loan deduction must be >= 0");
        }
        this.loanDeduction = loanDeduction;
    }
}


