

package ID27740.Q3;

public class TaxEntity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public TaxEntity(int id, String createdDate, String updatedDate) {
        setId(id);
        setCreatedDate(createdDate);
        setUpdatedDate(updatedDate);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new TaxDataException("ID must be > 0");
        }
        this.id = id;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        if (createdDate == null || createdDate.trim().isEmpty()) {
            throw new TaxDataException("Created date cannot be empty");
        }
        this.createdDate = createdDate;
    }

    public String getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(String updatedDate) {
        if (updatedDate == null || updatedDate.trim().isEmpty()) {
            throw new TaxDataException("Updated date cannot be empty");
        }
        this.updatedDate = updatedDate;
    }
}


