package ID27740.Q6;

public class payroll extends Allawance {
    private double grossSalary;
    private double totalDeductions;
    private double netSalary;

    public payroll(int id, String createdDate, String updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, String startDate, String endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus);
        setGrossSalary(grossSalary);
        setTotalDeductions(totalDeductions);
        setNetSalary(netSalary);
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public void setGrossSalary(double grossSalary) {
        double allowances = getTransportAllowance() + getHousingAllowance() + (getOvertimeHours() * getOvertimeRate()) + getBonus();
        double expectedGross = getBasicPay() + allowances;
        if (Math.abs(grossSalary - expectedGross) > 0.01) {
            throw new IllegalArgumentException("Gross salary must equal basic pay plus allowances");
        }
        this.grossSalary = grossSalary;
    }

    public double getTotalDeductions() {
        return totalDeductions;
    }

    public void setTotalDeductions(double totalDeductions) {
        double expectedDeductions = getRssbContribution() + getPayeTax() + getLoanDeduction();
        if (Math.abs(totalDeductions - expectedDeductions) > 0.01) {
            throw new IllegalArgumentException("Total deductions must equal RSSB + PAYE + loan deduction");
        }
        this.totalDeductions = totalDeductions;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(double netSalary) {
        double expectedNet = getGrossSalary() - getTotalDeductions();
        if (Math.abs(netSalary - expectedNet) > 0.01) {
            throw new IllegalArgumentException("Net salary must equal gross salary minus total deductions");
        }
        this.netSalary = netSalary;
    }
}


