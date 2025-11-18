package ID27740.Q6;

import java.util.Scanner;

public class PayrollSystem {
    private static final Scanner SCANNER = new Scanner(System.in);
    public static final String STD = "27740";

    public static void main(String[] args) {
        System.out.println("student id" + STD);
        System.out.println("=== PAYROLL MANAGEMENT SYSTEM (Q6) ===");
        Payslip payslip = collectPayslip();
        System.out.println();
        payslip.generatePayslip();
    }

    private static Payslip collectPayslip() {
        int id = readPositiveInt("Entity ID (>0): ");
        String createdDate = readNonEmpty("Created date: ");
        String updatedDate = readNonEmpty("Updated date: ");

        String orgName = readNonEmpty("Organization name: ");
        String orgCode = readCode("Organization code (>=3 chars): ", 3);
        String rssbNumber = readDigits("RSSB number (8 digits): ", 8);
        String contactEmail = readEmail("Contact email: ");

        String deptName = readNonEmpty("Department name: ");
        String deptCode = readCode("Department code (>=3 chars): ", 3);
        String managerName = readNonEmpty("Manager name: ");

        int employeeID = readPositiveIntMin("Employee ID (>=1000): ", 1000);
        String fullName = readNonEmpty("Employee full name: ");
        String position = readNonEmpty("Employee position: ");
        double baseSalary = readPositiveDouble("Base salary (>0): ");
        boolean rssbRegistered = readBoolean("RSSB registered? (true/false): ");

        int month = readIntInRange("Payroll month (1-12): ", 1, 12);
        int year = readPositiveIntMin("Payroll year (>=2000): ", 2000);
        String startDate = readNonEmpty("Period start date: ");
        String endDate = readNonEmpty("Period end date: ");

        double basicPay = readNonNegativeDouble("Basic pay (>=0): ");
        double transportAllowance = readNonNegativeDouble("Transport allowance (>=0): ");
        double housingAllowance = readNonNegativeDouble("Housing allowance (>=0): ");

        double rssbContribution = readNonNegativeDouble("RSSB contribution (5% of basic pay): ");
        double payeTax = readNonNegativeDouble("PAYE tax (>=0): ");
        double loanDeduction = readNonNegativeDouble("Loan deduction (>=0): ");

        double overtimeHours = readNonNegativeDouble("Overtime hours (>=0): ");
        double overtimeRate = readNonNegativeDouble("Overtime rate (>=0): ");
        double bonus = readNonNegativeDouble("Bonus (>=0): ");

        double grossSalary = readNonNegativeDouble("Gross salary (= basic + allowances): ");
        double totalDeductions = readNonNegativeDouble("Total deductions (= RSSB + PAYE + loan): ");
        double netSalary = readNonNegativeDouble("Net salary (= gross - deductions): ");

        String payslipNumber = readNonEmpty("Payslip number: ");
        String issueDate = readNonEmpty("Issue date: ");

        return new Payslip(
                id, createdDate, updatedDate,
                orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus,
                grossSalary, totalDeductions, netSalary,
                payslipNumber, issueDate
        );
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(SCANNER.nextLine().trim());
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a positive integer.");
        }
    }

    private static int readPositiveIntMin(String prompt, int min) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(SCANNER.nextLine().trim());
                if (value >= min) {
                    return value;
                }
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter an integer >= " + min + ".");
        }
    }

    private static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(SCANNER.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a value between " + min + " and " + max + ".");
        }
    }

    private static double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(SCANNER.nextLine().trim());
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a number > 0.");
        }
    }

    private static double readNonNegativeDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(SCANNER.nextLine().trim());
                if (value >= 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a number >= 0.");
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Value cannot be empty.");
        }
    }

    private static String readDigits(String prompt, int length) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.matches("\\d{" + length + "}")) {
                return line;
            }
            System.out.println("Enter exactly " + length + " digits.");
        }
    }

    private static String readCode(String prompt, int minLength) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.length() >= minLength) {
                return line;
            }
            System.out.println("Enter at least " + minLength + " characters.");
        }
    }

    private static String readEmail(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
                return line;
            }
            System.out.println("Invalid email address.");
        }
    }

    private static boolean readBoolean(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim().toLowerCase();
            if (line.equals("true") || line.equals("false")) {
                return Boolean.parseBoolean(line);
            }
            System.out.println("Enter true or false.");
        }
    }
}


