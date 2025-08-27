package edu.ucalgary.oop;

/**
 * Represents a personal belonging supply item.
 */
public class PersonalBelonging extends Supply {

    private String description;

    // Constructor
    public PersonalBelonging(int supplyID, String type, int quantity, String description) {
        super(supplyID, type, quantity);

        if (description == null) {
            throw new IllegalArgumentException("Personal belonging description cannot be null");
        }

        this.description = description;
    }

    // Getter
    public String getDescription() {
        return description;
    }

    // Setter
    public void setDescription(String description) {
        if (description == null) {
            throw new IllegalArgumentException("Personal belonging description cannot be null");
        }
        this.description = description;
    }

    // Allocate to person
    @Override
    public void allocateToPerson(DisasterVictim person) {
        super.allocateToPerson(person);
        if (person != null && !personHasSupply(person)) {
            person.addSupply(this);
        }
    }

    // Prohibit allocation to location
    @Override
    public void allocateToLocation(Location location) {
        throw new IllegalArgumentException("Cannot allocate personal belonging to a location");
    }

    // Deallocate
    @Override
    public void deallocate() {
        DisasterVictim person = getAllocatedPerson();
        if (person != null) {
            person.removeSupply(this);
        }

        super.deallocate();
    }

    // Helper: Check if person already has this supply
    private boolean personHasSupply(DisasterVictim person) {
        for (Supply supply : person.getSupplies()) {
            if (this.equals(supply)) {
                return true;
            }
        }
        return false;
    }

    // toString
    @Override
    public String toString() {
        return "PersonalBelonging{" +
                "supplyID=" + getSupplyID() +
                ", type='" + getType() + '\'' +
                ", quantity=" + getQuantity() +
                ", description='" + description + '\'' +
                ", comments='" + getComments() + '\'' +
                '}';
    }
}
