package edu.ucalgary.oop;

import java.util.Objects;

/**
 * Represents an inquirer looking for a disaster victim.
 */
public class Inquirer {

    private String firstName;
    private String lastName;
    private String info;

    // Constructor
    public Inquirer(String firstName, String lastName, String info) {
        if (firstName == null) {
            throw new IllegalArgumentException("Inquirer first name cannot be null");
        }
        if (lastName == null) {
            throw new IllegalArgumentException("Inquirer last name cannot be null");
        }
        if (info == null) {
            throw new IllegalArgumentException("Inquirer info cannot be null");
        }

        this.firstName = firstName;
        this.lastName = lastName;
        this.info = info;
    }

    // Getters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getInfo() {
        return info;
    }

    // Setters
    public void setFirstName(String firstName) {
        if (firstName == null) {
            throw new IllegalArgumentException("Inquirer first name cannot be null");
        }
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        if (lastName == null) {
            throw new IllegalArgumentException("Inquirer last name cannot be null");
        }
        this.lastName = lastName;
    }

    public void setInfo(String info) {
        if (info == null) {
            throw new IllegalArgumentException("Inquirer info cannot be null");
        }
        this.info = info;
    }

    // Factory method to create from DisasterVictim
    public static Inquirer createFromVictim(DisasterVictim victim, String info) {
        if (victim == null) {
            throw new IllegalArgumentException("Victim cannot be null");
        }
        if (info == null) {
            throw new IllegalArgumentException("Inquirer info cannot be null");
        }

        return new Inquirer(victim.getFirstName(), victim.getLastName(), info);
    }

    // Log inquiry (dummy method, no actual logging to file, just method presence)
    public void logInquiry(DisasterVictim victim, Location location, String inquiry) {
        // Placeholder for future logging logic.
        System.out.println("Inquiry logged: " + this + ", Victim: " + victim + ", Location: " + location + ", Inquiry: " + inquiry);
    }

    // Equals and hashCode
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Inquirer)) return false;
        Inquirer other = (Inquirer) obj;
        return Objects.equals(firstName, other.firstName)
                && Objects.equals(lastName, other.lastName)
                && Objects.equals(info, other.info);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, info);
    }

    // toString
    @Override
    public String toString() {
        return "Inquirer{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", info='" + info + '\'' +
                '}';
    }
}
