package edu.ucalgary.oop;

import java.util.Objects;

/**
 * Abstract base class for supply items.
 */
public abstract class Supply {

    private final int supplyID;
    private String type;
    private int quantity;
    private String comments;

    private DisasterVictim allocatedPerson;
    private Location allocatedLocation;

    // Constructor
    public Supply(int supplyID, String type, int quantity) {
        if (type == null) {
            throw new IllegalArgumentException("Supply type cannot be null");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Supply quantity cannot be negative");
        }

        this.supplyID = supplyID;
        this.type = type;
        this.quantity = quantity;
    }

    // Getters
    public int getSupplyID() {
        return supplyID;
    }

    public String getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getComments() {
        return comments;
    }

    public DisasterVictim getAllocatedPerson() {
        return allocatedPerson;
    }

    public Location getAllocatedLocation() {
        return allocatedLocation;
    }

    // Setters
    public void setType(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Supply type cannot be null");
        }
        this.type = type;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Supply quantity cannot be negative");
        }
        this.quantity = quantity;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    // Allocation methods
    public void allocateToPerson(DisasterVictim person) {
        this.allocatedPerson = person;
        this.allocatedLocation = null; // Clear location allocation
    }

    public void allocateToLocation(Location location) {
        this.allocatedLocation = location;
        this.allocatedPerson = null; // Clear person allocation
    }

    public void deallocate() {
        this.allocatedPerson = null;
        this.allocatedLocation = null;
    }

    // Equality and hashcode (based on supplyID)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Supply)) return false;
        Supply other = (Supply) obj;
        return this.supplyID == other.supplyID;
    }

    @Override
    public int hashCode() {
        return Objects.hash(supplyID);
    }

    // toString method
    @Override
    public String toString() {
        return "Supply{" +
                "supplyID=" + supplyID +
                ", type='" + type + '\'' +
                ", quantity=" + quantity +
                ", comments='" + comments + '\'' +
                '}';
    }
}
