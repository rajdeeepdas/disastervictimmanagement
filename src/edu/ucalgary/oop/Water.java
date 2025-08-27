package edu.ucalgary.oop;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents water supply with expiry logic based on allocation date.
 */
public class Water extends Supply {

    private String allocationDate;

    // Constructor
    public Water(int supplyID, String type, int quantity, String allocationDate) {
        super(supplyID, type, quantity);
        if (allocationDate == null) {
            throw new IllegalArgumentException("allocation date cannot be null");
        }
        this.allocationDate = allocationDate;
    }

    // Getter
    public String getAllocationDate() {
        return allocationDate;
    }

    // Setter
    public void setAllocationDate(String allocationDate) {
        if (allocationDate == null) {
            throw new IllegalArgumentException("allocation date cannot be null");
        }
        this.allocationDate = allocationDate;
    }

    // Check if expired
    public boolean isExpired() {
        DisasterVictim person = getAllocatedPerson();
        if (person != null) {
            LocalDate allocation = LocalDate.parse(allocationDate);
            return allocation.isBefore(LocalDate.now());
        }
        return false; // Not expired if allocated to location
    }

    // Override allocate to person
    @Override
    public void allocateToPerson(DisasterVictim person) {
        super.allocateToPerson(person);
        if (person != null && !personHasSupply(person)) {
            person.addSupply(this);
        }
    }

    // Override allocate to location
    @Override
    public void allocateToLocation(Location location) {
        super.allocateToLocation(location);
        if (location != null && !locationHasSupply(location)) {
            location.addSupply(this);
        }
    }

    // Deallocate
    @Override
    public void deallocate() {
        DisasterVictim person = getAllocatedPerson();
        if (person != null) {
            person.removeSupply(this);
        }

        Location location = getAllocatedLocation();
        if (location != null) {
            location.removeSupply(this);
        }

        super.deallocate();
    }

    // Helper: check if person already has this supply
    private boolean personHasSupply(DisasterVictim person) {
        for (Supply supply : person.getSupplies()) {
            if (this.equals(supply)) {
                return true;
            }
        }
        return false;
    }

    // Helper: check if location already has this supply
    private boolean locationHasSupply(Location location) {
        for (Supply supply : location.getSupplies()) {
            if (this.equals(supply)) {
                return true;
            }
        }
        return false;
    }

    // equals and hashCode based on supplyID
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Water)) return false;
        Water other = (Water) obj;
        return this.getSupplyID() == other.getSupplyID();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getSupplyID());
    }

    // toString
    @Override
    public String toString() {
        return "Water{" +
                "supplyID=" + getSupplyID() +
                ", type='" + getType() + '\'' +
                ", quantity=" + getQuantity() +
                ", allocationDate='" + allocationDate + '\'' +
                ", comments='" + getComments() + '\'' +
                '}';
    }
}
