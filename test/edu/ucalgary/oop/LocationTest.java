package edu.ucalgary.oop;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for Location
 */
public class LocationTest {

    private Location location;
    private DisasterVictim victim1;
    private DisasterVictim victim2;
    private Supply supply1;
    private Supply supply2;

    private static final String NAME = "Shelter";
    private static final String ADDRESS = "123 Main St";

    @BeforeEach
    public void setUp() {
        // Create a location for testing
        location = new Location(NAME, ADDRESS);

        // Create test victims
        victim1 = new DisasterVictim(1, "John", "Doe");
        victim2 = new DisasterVictim(2, "Jane", "Smith");

        // Create test supplies
        supply1 = new Blanket(1, "blanket", 1);
        supply2 = new Water(2, "water", 1, "2025-01-01");
    }

    @Test
    public void testConstructorAndGetters() {
        // Test the constructor and basic getters
        assertEquals(NAME, location.getName());
        assertEquals(ADDRESS, location.getAddress());

        // Initially there should be no occupants
        DisasterVictim[] occupants = location.getOccupants();
        assertNotNull(occupants);
        assertEquals(0, occupants.length);

        // Initially there should be no supplies
        Supply[] supplies = location.getSupplies();
        assertNotNull(supplies);
        assertEquals(0, supplies.length);
    }

    @Test
    public void testSetters() {
        // Test all the setters
        String newName = "New Shelter";
        String newAddress = "456 Oak Ave";

        location.setName(newName);
        location.setAddress(newAddress);

        assertEquals(newName, location.getName());
        assertEquals(newAddress, location.getAddress());
    }

    @Test
    public void testAddOccupant() {
        // Add an occupant to the location
        boolean added = location.addOccupant(victim1);
        assertTrue(added);

        // Verify the occupant was added
        DisasterVictim[] occupants = location.getOccupants();
        assertEquals(1, occupants.length);
        assertEquals(victim1, occupants[0]);

        // Verify the location was added to the victim's locations
        Location[] victimLocations = victim1.getLocations();
        assertEquals(1, victimLocations.length);
        assertEquals(location, victimLocations[0]);
    }

    @Test
    public void testAddMultipleOccupants() {
        // Add multiple occupants
        location.addOccupant(victim1);
        location.addOccupant(victim2);

        // Verify occupants were added
        DisasterVictim[] occupants = location.getOccupants();
        assertEquals(2, occupants.length);

        // Occupants should include both added victims
        boolean foundVictim1 = false;
        boolean foundVictim2 = false;

        for (DisasterVictim occupant : occupants) {
            if (occupant.equals(victim1)) {
                foundVictim1 = true;
            }
            if (occupant.equals(victim2)) {
                foundVictim2 = true;
            }
        }

        assertTrue(foundVictim1);
        assertTrue(foundVictim2);
    }

    @Test
    public void testAddDuplicateOccupant() {
        // Add an occupant
        location.addOccupant(victim1);

        // Try to add the same occupant again
        boolean addedAgain = location.addOccupant(victim1);

        // Should return false since occupant is already at the location
        assertFalse(addedAgain);

        // Verify there's still only one occupant
        DisasterVictim[] occupants = location.getOccupants();
        assertEquals(1, occupants.length);
    }

    @Test
    public void testRemoveOccupant() {
        // Add occupants
        location.addOccupant(victim1);
        location.addOccupant(victim2);

        // Remove one occupant
        boolean removed = location.removeOccupant(victim1);
        assertTrue(removed);

        // Verify occupant was removed
        DisasterVictim[] occupants = location.getOccupants();
        assertEquals(1, occupants.length);
        assertEquals(victim2, occupants[0]);

        // Verify the location was removed from the victim's locations
        Location[] victimLocations = victim1.getLocations();
        assertEquals(0, victimLocations.length);
    }

    @Test
    public void testRemoveNonExistentOccupant() {
        // Add one occupant
        location.addOccupant(victim1);

        // Try to remove an occupant that's not at the location
        boolean removed = location.removeOccupant(victim2);

        // Should return false since occupant is not at the location
        assertFalse(removed);

        // Verify there's still one occupant
        DisasterVictim[] occupants = location.getOccupants();
        assertEquals(1, occupants.length);
    }

    @Test
    public void testAddSupply() {
        // Add a supply to the location
        boolean added = location.addSupply(supply1);
        assertTrue(added);

        // Verify the supply was added
        Supply[] supplies = location.getSupplies();
        assertEquals(1, supplies.length);
        assertEquals(supply1, supplies[0]);
    }

    @Test
    public void testAddMultipleSupplies() {
        // Add multiple supplies
        location.addSupply(supply1);
        location.addSupply(supply2);

        // Verify supplies were added
        Supply[] supplies = location.getSupplies();
        assertEquals(2, supplies.length);

        // Supplies should include both added supplies
        boolean foundSupply1 = false;
        boolean foundSupply2 = false;

        for (Supply supply : supplies) {
            if (supply.equals(supply1)) {
                foundSupply1 = true;
            }
            if (supply.equals(supply2)) {
                foundSupply2 = true;
            }
        }

        assertTrue(foundSupply1);
        assertTrue(foundSupply2);
    }

    @Test
    public void testAddDuplicateSupply() {
        // Add a supply
        location.addSupply(supply1);

        // Try to add the same supply again
        boolean addedAgain = location.addSupply(supply1);

        // Should return false since supply is already at the location
        assertFalse(addedAgain);

        // Verify there's still only one supply
        Supply[] supplies = location.getSupplies();
        assertEquals(1, supplies.length);
    }

    @Test
    public void testRemoveSupply() {
        // Add supplies
        location.addSupply(supply1);
        location.addSupply(supply2);

        // Remove one supply
        boolean removed = location.removeSupply(supply1);
        assertTrue(removed);

        // Verify supply was removed
        Supply[] supplies = location.getSupplies();
        assertEquals(1, supplies.length);
        assertEquals(supply2, supplies[0]);
    }

    @Test
    public void testRemoveNonExistentSupply() {
        // Add one supply
        location.addSupply(supply1);

        // Create a new supply that's not at the location
        Supply supply3 = new Cot(3, "cot", 1, "Room 101", "A5");

        // Try to remove a supply that's not at the location
        boolean removed = location.removeSupply(supply3);

        // Should return false since supply is not at the location
        assertFalse(removed);

        // Verify there's still one supply
        Supply[] supplies = location.getSupplies();
        assertEquals(1, supplies.length);
    }

    @Test
    public void testEqualsAndHashCode() {
        // Create two locations with same name and address
        Location loc1 = new Location(NAME, ADDRESS);
        Location loc2 = new Location(NAME, ADDRESS);
        Location loc3 = new Location("Different Shelter", ADDRESS);

        // Test equals
        assertEquals(loc1, loc2); // Same name and address means same location
        assertNotEquals(loc1, loc3); // Different name means different location

        // Test hash code
        assertEquals(loc1.hashCode(), loc2.hashCode());
        assertNotEquals(loc1.hashCode(), loc3.hashCode());
    }

    @Test
    public void testToString() {
        // Test the toString method
        String str = location.toString();

        assertTrue(str.contains(NAME));
        assertTrue(str.contains(ADDRESS));
    }

    @Test
    public void testNullNameOrAddress() {
        // Test constructor with null name
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            new Location(null, ADDRESS);
        });

        assertTrue(exception1.getMessage().contains("name"));

        // Test constructor with null address
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            new Location(NAME, null);
        });

        assertTrue(exception2.getMessage().contains("address"));

        // Test setters with null values
        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            location.setName(null);
        });

        assertTrue(exception3.getMessage().contains("name"));

        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            location.setAddress(null);
        });

        assertTrue(exception4.getMessage().contains("address"));
    }
}
