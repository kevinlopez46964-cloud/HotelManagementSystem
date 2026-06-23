package domain;

/**
 * Represents a hotel guest.
 */
public class Guest extends Person {

    private String phone;
    private String email;

    public Guest(
            String id,
            String fullName,
            String phone,
            String email) {

        super(id, fullName);

        this.phone = phone;
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String getDescription() {
        return "Guest: " + getFullName();
    }

    @Override
    public String toString() {
        return "ID: " + getId() +
                " | Name: " + getFullName() +
                " | Phone: " + phone +
                " | Email: " + email;
    }
}