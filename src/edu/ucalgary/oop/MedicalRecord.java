package edu.ucalgary.oop;

import java.util.Objects;

/**
 * Represents a medical record associated with a disaster victim.
 */
public class MedicalRecord {

    private Location location;
    private String treatmentDetails;
    private String dateOfTreatment;

    // Constructor
    public MedicalRecord(Location location, String treatmentDetails, String dateOfTreatment) {
        if (location == null) {
            throw new IllegalArgumentException("location cannot be null");
        }
        if (treatmentDetails == null) {
            throw new IllegalArgumentException("treatment details cannot be null");
        }
        if (dateOfTreatment == null) {
            throw new IllegalArgumentException("date of treatment cannot be null");
        }

        this.location = location;
        this.treatmentDetails = treatmentDetails;
        this.dateOfTreatment = dateOfTreatment;
    }

    // Getters
    public Location getLocation() {
        return location;
    }




    public String getTreatmentDetails() {
        return treatmentDetails;
    }

    public String getDateOfTreatment() {
        return dateOfTreatment;
    }

    // Setters
    public void setLocation(Location location) {
        if (location == null) {
            throw new IllegalArgumentException("location cannot be null");
        }
        this.location = location;
    }

    public void setTreatmentDetails(String treatmentDetails) {
        if (treatmentDetails == null) {
            throw new IllegalArgumentException("treatment details cannot be null");
        }
        this.treatmentDetails = treatmentDetails;
    }

    public void setDateOfTreatment(String dateOfTreatment) {
        if (dateOfTreatment == null) {
            throw new IllegalArgumentException("date of treatment cannot be null");
        }
        this.dateOfTreatment = dateOfTreatment;
    }

    // equals and hashCode
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MedicalRecord)) return false;
        MedicalRecord other = (MedicalRecord) obj;
        return Objects.equals(this.location, other.location) &&
                Objects.equals(this.treatmentDetails, other.treatmentDetails) &&
                Objects.equals(this.dateOfTreatment, other.dateOfTreatment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(location, treatmentDetails, dateOfTreatment);
    }

    // toString
    @Override
    public String toString() {
        return "MedicalRecord{" +
                "location=" + location.getName() +
                ", treatmentDetails='" + treatmentDetails + '\'' +
                ", dateOfTreatment='" + dateOfTreatment + '\'' +
                '}';
    }
}
