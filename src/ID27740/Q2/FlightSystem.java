package ID27740.Q2;

import java.util.Scanner;

public class FlightSystem {
    private static final Scanner SCANNER = new Scanner(System.in);
    public static final String STUDENT_ID = "27740";

    public static void main(String[] args) {
        System.out.println("student id" + STUDENT_ID);
        System.out.println("=== FLIGHT BOOKING SYSTEM (Q2) ===");
        Ticket ticket = collectTicketData();
        System.out.println();
        double finalFare = ticket.calculateFare();
        System.out.println("----- TICKET DETAILS -----");
        System.out.println("Ticket Number: " + ticket.getTicketNumber());
        System.out.println("Issue Date: " + ticket.getIssueDate());
        System.out.println("Passenger: " + ticket.getPassengerName() + " (" + ticket.getAge() + ", " + ticket.getGender() + ")");
        System.out.println("Flight: " + ticket.getFlightNumber() + " from " + ticket.getDeparture() + " to " + ticket.getDestination());
        System.out.println("Airline: " + ticket.getAirlineName() + " [" + ticket.getAirlineCode() + "]");
        System.out.println("Airport: " + ticket.getAirportName() + " (" + ticket.getCode() + ")");
        System.out.println("Pilot: " + ticket.getPilotName() + " (License: " + ticket.getLicenseNumber() + ", Exp: " + ticket.getExperienceYears() + " years)");
        System.out.println("Crew: " + ticket.getCrewName() + " - " + ticket.getRole() + " (" + ticket.getShift() + " shift)");
        System.out.println("Seat: " + ticket.getSeatNumber() + " | Class: " + ticket.getTravelClass());
        System.out.println("Booking Date: " + ticket.getBookingDate());
        System.out.println("Payment: " + ticket.getPaymentMethod() + " - $" + ticket.getAmountPaid() + " on " + ticket.getPaymentDate());
        System.out.println("Base Fare: $" + ticket.getBaseFare());
        System.out.println("Final Fare (base + taxes - discounts): $" + finalFare);
        System.out.println("---------------------------");
    }

    private static Ticket collectTicketData() {
        int id = readPositiveInt("Entity ID (>0): ");
        String createdDate = readNonEmpty("Created date: ");
        String updatedDate = readNonEmpty("Updated date: ");

        String airportName = readNonEmpty("Airport name: ");
        String code = readUppercaseCode("Airport code (3 uppercase letters): ", 3);
        String location = readNonEmpty("Airport location: ");

        String airlineName = readNonEmpty("Airline name: ");
        String airlineCode = readAirlineCode("Airline code (2-4 letters): ");
        String contactEmail = readEmail("Airline contact email: ");

        String flightNumber = readNonEmpty("Flight number: ");
        String departure = readNonEmpty("Departure: ");
        String destination = readNonEmpty("Destination: ");
        double baseFare = readPositiveDouble("Base fare (>0): ");

        String pilotName = readNonEmpty("Pilot name: ");
        String licenseNumber = readNonEmpty("Pilot license number: ");
        int experienceYears = readIntMin("Pilot experience years (>=2): ", 2);

        String crewName = readNonEmpty("Cabin crew name: ");
        String role = readNonEmpty("Crew role: ");
        String shift = readShift("Crew shift (Day/Night): ");

        String passengerName = readNonEmpty("Passenger name: ");
        int age = readPositiveInt("Passenger age (>0): ");
        String gender = readGender("Passenger gender (Male/Female/Other): ");
        String contact = readNonEmpty("Passenger contact: ");

        String bookingDate = readNonEmpty("Booking date: ");
        String seatNumber = readNonEmpty("Seat number: ");
        String travelClass = readTravelClass("Travel class (Economy/Business/First): ");

        String paymentDate = readNonEmpty("Payment date: ");
        String paymentMethod = readNonEmpty("Payment method: ");
        double amountPaid = readPositiveDouble("Amount paid (>0): ");

        String ticketNumber = readNonEmpty("Ticket number: ");
        String issueDate = readNonEmpty("Issue date: ");

        return new Ticket(
                id, createdDate, updatedDate,
                airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid,
                ticketNumber, issueDate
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

    private static int readIntMin(String prompt, int min) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(SCANNER.nextLine().trim());
                if (value >= min) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Value must be >= " + min + ".");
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

    private static String readUppercaseCode(String prompt, int length) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim().toUpperCase();
            if (line.matches("[A-Z]{" + length + "}")) {
                return line;
            }
            System.out.println("Code must be exactly " + length + " uppercase letters.");
        }
    }

    private static String readAirlineCode(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.length() >= 2 && line.length() <= 4 && line.matches("[A-Za-z]+")) {
                return line;
            }
            System.out.println("Code must be 2-4 letters.");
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

    private static String readShift(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.equalsIgnoreCase("Day")) {
                return "Day";
            } else if (line.equalsIgnoreCase("Night")) {
                return "Night";
            }
            System.out.println("Shift must be 'Day' or 'Night'.");
        }
    }

    private static String readGender(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.equalsIgnoreCase("Male")) {
                return "Male";
            } else if (line.equalsIgnoreCase("Female")) {
                return "Female";
            } else if (line.equalsIgnoreCase("Other")) {
                return "Other";
            }
            System.out.println("Gender must be Male, Female, or Other.");
        }
    }

    private static String readTravelClass(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            if (line.equals("Economy") || line.equals("Business") || line.equals("First")) {
                return line;
            }
            System.out.println("Travel class must be Economy, Business, or First.");
        }
    }
}

