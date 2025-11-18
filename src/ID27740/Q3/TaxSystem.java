package ID27740.Q3;

import java.util.Scanner;

public class TaxSystem {
    private static final Scanner SCANNER = new Scanner(System.in);
    public static final String std = "27740";

    public static void main(String[] args) {
        System.out.println("Student ID" + std);
        System.out.println("=== TAX ADMINISTRATION SYSTEM (Q3) ===");
        TaxRecord record = collectTaxRecord();
        System.out.println();
        double computedTax = record.computeTax();
        System.out.println("----- TAX RECORD DETAILS -----");
        System.out.println("Receipt No: " + record.getReceiptNo());
        System.out.println("Total Tax: " + record.getTotalTax());
        System.out.println("Tax Authority: " + record.getAuthorityName() + " (" + record.getRegion() + ")");
        System.out.println("Email: " + record.getEmail());
        System.out.println("Tax Category: " + record.getCategoryName() + " [" + record.getCode() + "]");
        System.out.println("Tax Rate: " + record.getRate() + "%");
        System.out.println("Taxpayer: " + record.getTaxpayerName() + " (TIN: " + record.getTin() + ")");
        System.out.println("Address: " + record.getAddress());
        System.out.println("Employer: " + record.getEmployerName() + " (TIN: " + record.getEmployerTIN() + ")");
        System.out.println("Contact: " + record.getContact());
        System.out.println("Employee: " + record.getEmployeeName() + " (TIN: " + record.getEmployeeTIN() + ")");
        System.out.println("Salary: $" + record.getSalary());
        System.out.println("Declaration Month: " + record.getDeclarationMonth());
        System.out.println("Total Income: $" + record.getTotalIncome());
        System.out.println("Assessment Date: " + record.getAssessmentDate());
        System.out.println("Assessed Tax: $" + record.getAssessedTax());
        System.out.println("Payment Date: " + record.getPaymentDate());
        System.out.println("Payment Amount: $" + record.getPaymentAmount());
        System.out.println("Credits: $" + record.getCredits());
        System.out.println("Computed Tax (salary × rate - credits): $" + computedTax);
        System.out.println("--------------------------------");
    }

    private static TaxRecord collectTaxRecord() {
        int id = readPositiveInt("Entity ID (>0): ");
        String createdDate = readNonEmpty("Created date: ");
        String updatedDate = readNonEmpty("Updated date: ");

        String authorityName = readNonEmpty("Tax authority name: ");
        String region = readNonEmpty("Region: ");
        String email = readEmail("Authority email: ");

        String categoryName = readNonEmpty("Tax category name: ");
        double rate = readPositiveDouble("Tax rate (>0): ");
        String code = readCode("Category code (>=3 chars): ", 3);

        String tin = readTIN("Taxpayer TIN (9 digits): ");
        String taxpayerName = readNonEmpty("Taxpayer name: ");
        String address = readNonEmpty("Address: ");

        String employerName = readNonEmpty("Employer name: ");
        String employerTIN = readTIN("Employer TIN (9 digits): ");
        String contact = readDigits("Employer contact (10 digits): ", 10);

        String employeeName = readNonEmpty("Employee name: ");
        double salary = readPositiveDouble("Employee salary (>0): ");
        String employeeTIN = readTIN("Employee TIN (9 digits): ");

        String declarationMonth = readNonEmpty("Declaration month: ");
        double totalIncome = readNonNegativeDouble("Total income (>=0): ");

        String assessmentDate = readNonEmpty("Assessment date: ");
        double assessedTax = readNonNegativeDouble("Assessed tax (>=0): ");

        String paymentDate = readNonEmpty("Payment date: ");
        double paymentAmount = readPositiveDouble("Payment amount (>0): ");

        String receiptNo = readNonEmpty("Receipt number: ");
        double totalTax = readNonNegativeDouble("Total tax (>=0): ");
        double credits = readNonNegativeDouble("Credits (>=0): ");

        return new TaxRecord(
                id, createdDate, updatedDate,
                authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome,
                assessmentDate, assessedTax,
                paymentDate, paymentAmount,
                receiptNo, totalTax, credits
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
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Value must be a positive integer.");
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
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Value must be > 0.");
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
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Value must be >= 0.");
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

    private static String readEmail(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
                return line;
            }
            System.out.println("Invalid email format.");
        }
    }

    private static String readCode(String prompt, int minLength) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.length() >= minLength) {
                return line;
            }
            System.out.println("Code must be at least " + minLength + " characters.");
        }
    }

    private static String readTIN(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.matches("\\d{9}")) {
                return line;
            }
            System.out.println("TIN must be exactly 9 digits.");
        }
    }

    private static String readDigits(String prompt, int length) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.matches("\\d{" + length + "}")) {
                return line;
            }
            System.out.println("Value must contain exactly " + length + " digits.");
        }
    }
}


