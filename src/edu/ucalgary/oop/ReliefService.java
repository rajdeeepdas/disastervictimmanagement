package edu.ucalgary.oop;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

/**
 * Represents an inquiry logged through the ReliefService.
 */
public class ReliefService {

    private String inquiryId;
    private LocalDate dateOfInquiry;
    private String infoProvided;
    private Inquirer inquirer;
    private DisasterVictim seekingVictim;

    // Constructor
    public ReliefService(String inquiryId, LocalDate dateOfInquiry, String infoProvided, Inquirer inquirer, DisasterVictim seekingVictim) {
        if (inquiryId == null) {
            throw new IllegalArgumentException("inquiry ID cannot be null");
        }
        if (dateOfInquiry == null) {
            throw new IllegalArgumentException("date of inquiry cannot be null");
        }
        if (infoProvided == null) {
            throw new IllegalArgumentException("info provided cannot be null");
        }
        if (inquirer == null) {
            throw new IllegalArgumentException("inquirer cannot be null");
        }
        if (seekingVictim == null) {
            throw new IllegalArgumentException("seeking victim cannot be null");
        }

        this.inquiryId = inquiryId;
        this.dateOfInquiry = dateOfInquiry;
        this.infoProvided = infoProvided;
        this.inquirer = inquirer;
        this.seekingVictim = seekingVictim;
    }

    // Getters
    public String getInquiryId() {
        return inquiryId;
    }

    public LocalDate getDateOfInquiry() {
        return dateOfInquiry;
    }

    public String getInfoProvided() {
        return infoProvided;
    }

    public Inquirer getInquirer() {
        return inquirer;
    }

    public DisasterVictim getSeekingVictim() {
        return seekingVictim;
    }

    // Setters
    public void setInquiryId(String inquiryId) {
        if (inquiryId == null) {
            throw new IllegalArgumentException("inquiry ID cannot be null");
        }
        this.inquiryId = inquiryId;
    }

    public void setDateOfInquiry(LocalDate dateOfInquiry) {
        if (dateOfInquiry == null) {
            throw new IllegalArgumentException("date of inquiry cannot be null");
        }
        this.dateOfInquiry = dateOfInquiry;
    }

    public void setInfoProvided(String infoProvided) {
        if (infoProvided == null) {
            throw new IllegalArgumentException("info provided cannot be null");
        }
        this.infoProvided = infoProvided;
    }

    public void setInquirer(Inquirer inquirer) {
        if (inquirer == null) {
            throw new IllegalArgumentException("inquirer cannot be null");
        }
        this.inquirer = inquirer;
    }

    public void setSeekingVictim(DisasterVictim seekingVictim) {
        if (seekingVictim == null) {
            throw new IllegalArgumentException("seeking victim cannot be null");
        }
        this.seekingVictim = seekingVictim;
    }

    // Static method to log inquiry
    public static ReliefService logInquiry(Inquirer inquirer, DisasterVictim victim, Location location, String infoProvided) {
        if (inquirer == null) {
            throw new IllegalArgumentException("inquirer cannot be null");
        }
        if (victim == null) {
            throw new IllegalArgumentException("seeking victim cannot be null");
        }
        if (location == null) {
            throw new IllegalArgumentException("location cannot be null");
        }
        if (infoProvided == null) {
            throw new IllegalArgumentException("info provided cannot be null");
        }

        // Log inquiry via Inquirer (method exists in Inquirer class)
        inquirer.logInquiry(victim, location, infoProvided);

        // Generate unique inquiry ID (UUID shortened for readability)
        String inquiryId = "INQ-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // Create and return new ReliefService instance
        return new ReliefService(inquiryId, LocalDate.now(), infoProvided, inquirer, victim);
    }

    // Equals and hashCode based on inquiryId
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ReliefService)) return false;
        ReliefService other = (ReliefService) obj;
        return Objects.equals(this.inquiryId, other.inquiryId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(inquiryId);
    }

    // toString
    @Override
    public String toString() {
        return "ReliefService{" +
                "inquiryId='" + inquiryId + '\'' +
                ", dateOfInquiry=" + dateOfInquiry +
                ", infoProvided='" + infoProvided + '\'' +
                ", inquirer=" + inquirer.getFirstName() + " " + inquirer.getLastName() +
                ", seekingVictim=" + seekingVictim.getFirstName() + " " + seekingVictim.getLastName() +
                '}';
    }
}
