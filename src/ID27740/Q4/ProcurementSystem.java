package ID27740.Q4;

import java.util.Scanner;

public class ProcurementSystem {
    private static final Scanner SCANNER = new Scanner(System.in);
    public static final String std= "27740";

    public static void main(String[] args) {
        System.out.println("STudent ID" + std);
        System.out.println("=== PROCUREMENT MANAGEMENT SYSTEM  ===");
        ProcurementReport report = collectReport();
        System.out.println();
        report.displayReport();
    }

    private static ProcurementReport collectReport() {
        int id = readPositiveInt("Entity ID (>0): ");
        String createdDate = readNonEmpty("Created date: ");
        String updatedDate = readNonEmpty("Updated date: ");

        String orgName = readNonEmpty("Organization name: ");
        String orgCode = readCode("Organization code (>=3 chars): ", 3);
        String contactEmail = readEmail("Organization contact email: ");

        String deptName = readNonEmpty("Department name: ");
        String deptCode = readCode("Department code (>=3 chars): ", 3);

        String supplierName = readNonEmpty("Supplier name: ");
        String supplierTIN = readDigits("Supplier TIN (9 digits): ", 9);
        String supplierContact = readDigits("Supplier contact (10 digits): ", 10);

        String productName = readNonEmpty("Product name: ");
        double unitPrice = readPositiveDouble("Unit price (>0): ");
        int quantity = readNonNegativeInt("Quantity (>=0): ");

        String poNumber = readNonEmpty("PO number: ");
        String orderDate = readNonEmpty("Order date: ");
        double totalAmount = readPositiveDouble("PO total amount (>0): ");

        String deliveryDate = readNonEmpty("Delivery date: ");
        String deliveredBy = readNonEmpty("Delivered by: ");

        String inspectorName = readNonEmpty("Inspector name: ");
        String status = readStatus("Inspection status (Passed/Failed): ");
        String remarks = readNonEmpty("Inspection remarks: ");

        String invoiceNo = readNonEmpty("Invoice number: ");
        double invoiceAmount = readPositiveDouble("Invoice amount (>0): ");

        String reportDate = readNonEmpty("Report date: ");
        String summary = readNonEmpty("Report summary: ");

        return new ProcurementReport(
                id, createdDate, updatedDate,
                orgName, orgCode, contactEmail,
                deptName, deptCode,
                supplierName, supplierTIN, supplierContact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy,
                inspectorName, status, remarks,
                invoiceNo, invoiceAmount,
                reportDate, summary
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

    private static int readNonNegativeInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(SCANNER.nextLine().trim());
                if (value >= 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a number >= 0.");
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

    private static String readStatus(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.equalsIgnoreCase("Passed") || line.equalsIgnoreCase("Failed")) {
                return line.substring(0, 1).toUpperCase() + line.substring(1).toLowerCase();
            }
            System.out.println("Enter Passed or Failed.");
        }
    }
}



