package edu.ucalgary.oop;

import java.util.*;

/**
 * Represents a location that can host disaster victims and supplies.
 */
public class Location {

    private String name;
    private String address;
    private final Set<DisasterVictim> occupants = new HashSet<>();
    private final Set<Supply> supplies = new HashSet<>();

    // Constructor
    public Location(String name, String address) {
        if (name == null) {
            throw new IllegalArgumentException("Location name cannot be null");
        }
        if (address == null) {
            throw new IllegalArgumentException("Location address cannot be null");
        }

        this.name = name;
        this.address = address;
    }
    private int locationId;

    public int getLocationId() {
        return locationId;
    }

    public void setLocationId(int locationId) {
        this.locationId = locationId;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public DisasterVictim[] getOccupants() {
        return occupants.toArray(new DisasterVictim[0]);
    }

    public Supply[] getSupplies() {
        return supplies.toArray(new Supply[0]);
    }

    // Setters
    public void setName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Location name cannot be null");
        }
        this.name = name;
    }

    public void setAddress(String address) {
        if (address == null) {
            throw new IllegalArgumentException("Location address cannot be null");
        }
        this.address = address;
    }

    // Occupant management
    public boolean addOccupant(DisasterVictim victim) {
        if (victim == null) {
            return false;
        }
        boolean added = occupants.add(victim);
        if (added) {
            victim.addLocation(this);
        }
        return added;
    }

    public boolean removeOccupant(DisasterVictim victim) {
        if (victim == null) {
            return false;
        }
        boolean removed = occupants.remove(victim);
        if (removed) {
            victim.removeLocation(this);
        }
        return removed;
    }

    // Supply management
    public boolean addSupply(Supply supply) {
        if (supply == null) {
            return false;
        }
        return supplies.add(supply);
    }

    public boolean removeSupply(Supply supply) {
        if (supply == null) {
            return false;
        }
        return supplies.remove(supply);
    }

    // equals and hashCode based on name and address
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Location)) return false;
        Location other = (Location) obj;
        return Objects.equals(this.name, other.name) &&
                Objects.equals(this.address, other.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address);
    }

    // toString
    @Override
    public String toString() {
        return "Location{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
