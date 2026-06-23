package domain;

/**
 * Represents a hotel employee.
 */
public class Employee extends Person {

    private String role;

    public Employee(
            String id,
            String fullName,
            String role) {

        super(id, fullName);
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String getDescription() {
        return "Employee: " + getFullName();
    }

    @Override
    public String toString() {
        return "ID: " + getId() +
                " | Name: " + getFullName() +
                " | Role: " + role;
    }
}