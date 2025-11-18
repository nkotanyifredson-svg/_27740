package ID27740.Q2;

public class airport extends FlightEntity {
    private String airportName;
    private String code;
    private String location;

    public airport(int id, String createdDate, String updatedDate,
                         String airportName, String code, String location) {
        super(id, createdDate, updatedDate);
        setAirportName(airportName);
        setCode(code);
        setLocation(location);
    }

    public String getAirportName() {
        return airportName;
    }

    public void setAirportName(String airportName) {
        if (airportName == null || airportName.trim().isEmpty()) {
            throw new IllegalArgumentException("Airport name cannot be empty");
        }
        this.airportName = airportName;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code == null || !code.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("Code must be 3 uppercase letters");
        }
        this.code = code;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Location cannot be empty");
        }
        this.location = location;
    }
}


