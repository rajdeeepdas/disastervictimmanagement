package edu.ucalgary.oop;

/**
 * Represents a Cot supply item.
 */
public class Cot extends Supply {

    private String roomNumber;
    private String gridLocation;

    // Constructor
    public Cot(int supplyID, String type, int quantity, String roomNumber, String gridLocation) {
        super(supplyID, type, quantity);

        if (roomNumber == null) {
            throw new IllegalArgumentException("Cot room number cannot be null");
        }
        if (gridLocation == null) {
            throw new IllegalArgumentException("Cot grid location cannot be null");
        }

        this.roomNumber = roomNumber;
        this.gridLocation = gridLocation;
    }

    // Getters
    public String getRoomNumber() {
        return roomNumber;
    }

    public String getGridLocation() {
        return gridLocation;
    }

    // Setters
    public void setRoomNumber(String roomNumber) {
        if (roomNumber == null) {
            throw new IllegalArgumentException("Cot room number cannot be null");
        }
        this.roomNumber = roomNumber;
    }

    public void setGridLocation(String gridLocation) {
        if (gridLocation == null) {
            throw new IllegalArgumentException("Cot grid location cannot be null");
        }
        this.gridLocation = gridLocation;
    }

    // Allocation to person
    @Override
    public void allocateToPerson(DisasterVictim person) {
        super.allocateToPerson(person);
        if (person != null && !personHasSupply(person)) {
            person.addSupply(this);
        }
    }

    // Allocation to location
    @Override
    public void allocateToLocation(Location location) {
        super.allocateToLocation(location);
        if (location != null && !locationHasSupply(location)) {
            location.addSupply(this);
        }
    }

    // Deallocate from both person and location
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

    // Check if already in person's supplies
    private boolean personHasSupply(DisasterVictim person) {
        for (Supply supply : person.getSupplies()) {
            if (this.equals(supply)) {
                return true;
            }
        }
        return false;
    }

    // Check if already in location's supplies
    private boolean locationHasSupply(Location location) {
        for (Supply supply : location.getSupplies()) {
            if (this.equals(supply)) {
                return true;
            }
        }
        return false;
    }

    // toString
    @Override
    public String toString() {
        return "Cot{" +
                "supplyID=" + getSupplyID() +
                ", type='" + getType() + '\'' +
                ", quantity=" + getQuantity() +
                ", roomNumber='" + roomNumber + '\'' +
                ", gridLocation='" + gridLocation + '\'' +
                ", comments='" + getComments() + '\'' +
                '}';
    }
}
