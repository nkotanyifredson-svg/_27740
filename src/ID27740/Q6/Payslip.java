package ID27740.Q6;

public final class Payslip extends payroll {
    private String payslipNumber;
    private String issueDate;

    public Payslip(int id, String createdDate, String updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, String startDate, String endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary,
                   String payslipNumber, String issueDate) {
        super(id, createdDate, updatedDate,
                orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus,
                grossSalary, totalDeductions, netSalary);
        setPayslipNumber(payslipNumber);
        setIssueDate(issueDate);
    }

    public String getPayslipNumber() {
        return payslipNumber;
    }

    public void setPayslipNumber(String payslipNumber) {
        if (payslipNumber == null || payslipNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Payslip number cannot be empty");
        }
        this.payslipNumber = payslipNumber;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        if (issueDate == null || issueDate.trim().isEmpty()) {
            throw new IllegalArgumentException("Issue date cannot be empty");
        }
        this.issueDate = issueDate;
    }

    public void generatePayslip() {
        System.out.println("========== PAYSLIP ==========");
        System.out.println("Payslip #: " + payslipNumber + " | Issued: " + issueDate);
        System.out.println("Employee: " + getFullName() + " (ID: " + getEmployeeID() + ")");
        System.out.println("Position: " + getPosition() + " | Department: " + getDeptName());
        System.out.println("Organization: " + getOrgName() + " (RSSB: " + getRssbNumber() + ")");
        System.out.println("-- Period --");
        System.out.println("Month: " + getMonth() + " / " + getYear() + "   (" + getStartDate() + " - " + getEndDate() + ")");
        System.out.println("-- Earnings --");
        System.out.println("Basic Pay: $" + getBasicPay());
        System.out.println("Transport Allowance: $" + getTransportAllowance());
        System.out.println("Housing Allowance: $" + getHousingAllowance());
        System.out.println("Overtime: " + getOvertimeHours() + " hrs @ $" + getOvertimeRate());
        System.out.println("Bonus: $" + getBonus());
        System.out.println("Gross Salary: $" + getGrossSalary());
        System.out.println("-- Deductions --");
        System.out.println("RSSB (5% Basic): $" + getRssbContribution());
        System.out.println("PAYE Tax: $" + getPayeTax());
        System.out.println("Loan Deduction: $" + getLoanDeduction());
        System.out.println("Total Deductions: $" + getTotalDeductions());
        System.out.println("-- Net Pay --");
        System.out.println("Net Salary: $" + getNetSalary());
        System.out.println("RSSB Registered: " + (isRssbRegistered() ? "Yes" : "No"));
        System.out.println("=============================");
    }
}


