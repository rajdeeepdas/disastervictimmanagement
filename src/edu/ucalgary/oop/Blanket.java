package edu.ucalgary.oop;

/**
 * Represents a Blanket supply item.
 */
public class Blanket extends Supply {

    // Constructor
    public Blanket(int supplyID, String type, int quantity) {
        super(supplyID, type, quantity);
    }

    // Override allocation to person to ensure bidirectional linking
    @Override
    public void allocateToPerson(DisasterVictim person) {
        super.allocateToPerson(person);
        if (person != null && !personHasSupply(person)) {
            person.addSupply(this);
        }
    }

    // Override allocation to location to ensure bidirectional linking
    @Override
    public void allocateToLocation(Location location) {
        super.allocateToLocation(location);
        if (location != null && !locationHasSupply(location)) {
            location.addSupply(this);
        }
    }

    // Override deallocate to remove from both person and location supplies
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

    // Helper to check if the supply is already in person's supplies
    private boolean personHasSupply(DisasterVictim person) {
        for (Supply supply : person.getSupplies()) {
            if (this.equals(supply)) {
                return true;
            }
        }
        return false;
    }

    // Helper to check if the supply is already in location's supplies
    private boolean locationHasSupply(Location location) {
        for (Supply supply : location.getSupplies()) {
            if (this.equals(supply)) {
                return true;
            }
        }
        return false;
    }
}
