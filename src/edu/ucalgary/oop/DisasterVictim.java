package edu.ucalgary.oop;

import java.time.LocalDate;
import java.util.*;

/**
 * Represents a disaster victim with personal details, medical records,
 * family group, associated locations, and allocated supplies.
 */
public class DisasterVictim {
    private final int victimID;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String gender;
    private String phoneNumber;
    private String comments;

    private final List<MedicalRecord> medicalRecords = new ArrayList<>();
    private FamilyGroup familyGroup;
    private final Set<Location> locations = new HashSet<>();
    private final Set<Supply> supplies = new HashSet<>();

    // Allowed gender options
    private static final Set<String> ALLOWED_GENDERS = Set.of("Man", "Woman", "Non-binary person");

    // Constructor
    public DisasterVictim(int victimID, String firstName, String lastName) {
        this.victimID = victimID;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Getters
    public int getVictimID() {
        return victimID;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getComments() {
        return comments;
    }

    public MedicalRecord[] getMedicalRecords() {
        return medicalRecords.toArray(new MedicalRecord[0]);
    }

    public FamilyGroup getFamilyGroup() {
        return familyGroup;
    }

    public Location[] getLocations() {
        return locations.toArray(new Location[0]);
    }

    public Supply[] getSupplies() {
        return supplies.toArray(new Supply[0]);
    }

    // Setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setGender(String gender) {
        if (gender != null && !ALLOWED_GENDERS.contains(gender)) {
            throw new IllegalArgumentException("Invalid gender option: " + gender);
        }
        this.gender = gender;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public void setFamilyGroup(FamilyGroup familyGroup) {
        this.familyGroup = familyGroup;
    }

    // Medical Records
    public void addMedicalRecord(MedicalRecord record) {
        if (record == null) {
            throw new IllegalArgumentException("Cannot add null medical record");
        }
        medicalRecords.add(record);
    }

    // Locations
    public boolean addLocation(Location location) {
        if (location == null) return false;
        return locations.add(location);
    }

    public boolean removeLocation(Location location) {
        return locations.remove(location);
    }

    // Supplies
    public boolean addSupply(Supply supply) {
        if (supply == null) return false;
        return supplies.add(supply);
    }

    public boolean removeSupply(Supply supply) {
        return supplies.remove(supply);
    }

    // Equals and hashCode (based on victimID)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof DisasterVictim)) return false;
        DisasterVictim other = (DisasterVictim) obj;
        return this.victimID == other.victimID;
    }

    @Override
    public int hashCode() {
        return Objects.hash(victimID);
    }

    // toString
    @Override
    public String toString() {
        return "DisasterVictim{" +
                "victimID=" + victimID +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", gender='" + gender + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", comments='" + comments + '\'' +
                '}';
    }
}
