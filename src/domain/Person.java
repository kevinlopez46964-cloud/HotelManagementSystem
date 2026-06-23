package domain;

import java.io.Serializable;

/**
 * Abstract class that represents a person.
 */
public abstract class Person implements Serializable {

    private String id;
    private String fullName;

    public Person(String id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    
    public abstract String getDescription();
}