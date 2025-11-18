package ID27740.Q2;

public final class Ticket extends Payment {
    private String ticketNumber;
    private String issueDate;

    public Ticket(int id, String createdDate, String updatedDate,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender, String contact,
                  String bookingDate, String seatNumber, String travelClass,
                  String paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber, String issueDate) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid);
        setTicketNumber(ticketNumber);
        setIssueDate(issueDate);
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public void setTicketNumber(String ticketNumber) {
        if (ticketNumber == null || ticketNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Ticket number cannot be empty");
        }
        this.ticketNumber = ticketNumber;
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

    public double calculateFare() {
        double baseFare = getBaseFare();
        double taxes = baseFare * 0.15; // 15% tax
        double discounts = 0.0;

        // Apply discounts based on travel class
        if (getTravelClass().equals("Business")) {
            discounts = baseFare * 0.05; // 5% discount for Business
        } else if (getTravelClass().equals("First")) {
            discounts = baseFare * 0.10; // 10% discount for First
        }

        return baseFare + taxes - discounts;
    }
}

