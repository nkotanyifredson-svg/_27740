package ID27740.Q3;

public class TaxAuthority extends TaxEntity {
    private String authorityName;
    private String region;
    private String email;

    public TaxAuthority(int id, String createdDate, String updatedDate,
                        String authorityName, String region, String email) {
        super(id, createdDate, updatedDate);
        setAuthorityName(authorityName);
        setRegion(region);
        setEmail(email);
    }

    public String getAuthorityName() {
        return authorityName;
    }

    public void setAuthorityName(String authorityName) {
        if (authorityName == null || authorityName.trim().isEmpty()) {
            throw new TaxDataException("Authority name cannot be empty");
        }
        this.authorityName = authorityName;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        if (region == null || region.trim().isEmpty()) {
            throw new TaxDataException("Region cannot be empty");
        }
        this.region = region;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new TaxDataException("Invalid email format");
        }
        this.email = email;
    }
}

