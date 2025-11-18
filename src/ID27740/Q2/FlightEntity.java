package ID27740.Q2;

public class FlightEntity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public FlightEntity(int id, String createdDate, String updatedDate) {
        setId(this.id);
        setCreatedDate(this.createdDate);
        setUpdatedDate(this.updatedDate);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be > 0");
        }
        this.id = id;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        if (createdDate == null || createdDate.trim().isEmpty()) {
            throw new IllegalArgumentException("Created date cannot be empty");
        }
        this.createdDate = createdDate;
    }

    public String getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(String updatedDate) {
        if (updatedDate == null || updatedDate.trim().isEmpty()) {
            throw new IllegalArgumentException("Updated date cannot be empty");
        }
        this.updatedDate = updatedDate;
    }
}

