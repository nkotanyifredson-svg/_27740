package ID27740.Q2;

public class FlightAirline extends airport {
    private String airlineName;
    private String airlineCode;
    private String contactEmail;

    public FlightAirline(int id, String createdDate, String updatedDate,
                         String airportName, String code, String location,
                         String airlineName, String airlineCode, String contactEmail) {
        super(id, createdDate, updatedDate, airportName, code, location);
        setAirlineName(airlineName);
        setAirlineCode(airlineCode);
        setContactEmail(contactEmail);
    }

    public String getAirlineName() {
        return airlineName;
    }

    public void setAirlineName(String airlineName) {
        if (airlineName == null || airlineName.trim().isEmpty()) {
            throw new IllegalArgumentException("Airline name cannot be empty");
        }
        this.airlineName = airlineName;
    }

    public String getAirlineCode() {
        return airlineCode;
    }

    public void setAirlineCode(String airlineCode) {
        if (airlineCode == null || airlineCode.length() < 2 || airlineCode.length() > 4) {
            throw new IllegalArgumentException("Airline code must be 2-4 letters");
        }
        this.airlineCode = airlineCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        if (contactEmail == null || !contactEmail.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        this.contactEmail = contactEmail;
    }
}

