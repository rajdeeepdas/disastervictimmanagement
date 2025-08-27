package edu.ucalgary.oop;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

/**
 * Test class for Water
 */
public class WaterTest {

    private Water water;
    private static final int SUPPLY_ID = 1;
    private static final String TYPE = "water";
    private static final int QUANTITY = 5;
    private static final String ALLOCATION_DATE = LocalDate.now().toString();

    @BeforeEach
    public void setUp() {
        // Create a water supply for testing
        water = new Water(SUPPLY_ID, TYPE, QUANTITY, ALLOCATION_DATE);
    }

    @Test
    public void testConstructorAndGetters() {
        // Test the constructor and basic getters
        assertEquals(SUPPLY_ID, water.getSupplyID());
        assertEquals(TYPE, water.getType());
        assertEquals(QUANTITY, water.getQuantity());
        assertEquals(ALLOCATION_DATE, water.getAllocationDate());
    }

    @Test
    public void testSetAllocationDate() {
        // Test setting the allocation date
        String newDate = LocalDate.now().plusDays(1).toString();
        water.setAllocationDate(newDate);
        assertEquals(newDate, water.getAllocationDate());
    }

    @Test
    public void testNullAllocationDate() {
        // Test setting a null allocation date
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            water.setAllocationDate(null);
        });

        assertTrue(exception.getMessage().contains("allocation date"));
    }

    @Test
    public void testIsExpired() {
        // Test with today's date (not expired)
        water.setAllocationDate(LocalDate.now().toString());
        assertFalse(water.isExpired());

        // Test with yesterday's date (expired)
        water.setAllocationDate(LocalDate.now().minusDays(1).toString());
        assertTrue(water.isExpired());

        // Test with tomorrow's date (not expired)
        water.setAllocationDate(LocalDate.now().plusDays(1).toString());
        assertFalse(water.isExpired());
    }

    @Test
    public void testInheritedMethods() {
        // Test that inherited methods work correctly
        String newType = "bottled water";
        int newQuantity = 10;
        String comments = "Test comments";

        water.setType(newType);
        water.setQuantity(newQuantity);
        water.setComments(comments);

        assertEquals(newType, water.getType());
        assertEquals(newQuantity, water.getQuantity());
        assertEquals(comments, water.getComments());
    }

    @Test
    public void testAllocationToPerson() {
        // Create a person
        DisasterVictim person = new DisasterVictim(1, "John", "Doe");

        // Allocate to person
        water.allocateToPerson(person);
        assertEquals(person, water.getAllocatedPerson());
        assertNull(water.getAllocatedLocation());

        // Verify person has the supply
        Supply[] supplies = person.getSupplies();
        boolean found = false;
        for (Supply supply : supplies) {
            if (supply.equals(water)) {
                found = true;
                break;
            }
        }
        assertTrue(found);
    }

    @Test
    public void testAllocationToLocation() {
        // Create a location
        Location location = new Location("Shelter", "123 Main St");

        // Allocate to location
        water.allocateToLocation(location);
        assertEquals(location, water.getAllocatedLocation());
        assertNull(water.getAllocatedPerson());

        // Verify location has the supply
        Supply[] supplies = location.getSupplies();
        boolean found = false;
        for (Supply supply : supplies) {
            if (supply.equals(water)) {
                found = true;
                break;
            }
        }
        assertTrue(found);
    }

    @Test
    public void testDeallocate() {
        // Create a person and a location
        DisasterVictim person = new DisasterVictim(1, "John", "Doe");
        Location location = new Location("Shelter", "123 Main St");

        // Allocate to person
        water.allocateToPerson(person);

        // Deallocate
        water.deallocate();
        assertNull(water.getAllocatedPerson());
        assertNull(water.getAllocatedLocation());

        // Allocate to location
        water.allocateToLocation(location);

        // Deallocate
        water.deallocate();
        assertNull(water.getAllocatedPerson());
        assertNull(water.getAllocatedLocation());
    }

    @Test
    public void testEqualsAndHashCode() {
        // Create two water supplies with same ID but different allocation dates
        Water water1 = new Water(1, "water", 1, LocalDate.now().toString());
        Water water2 = new Water(1, "water", 1, LocalDate.now().plusDays(1).toString());
        Water water3 = new Water(2, "water", 1, LocalDate.now().toString());

        // Test equals
        assertEquals(water1, water2); // Same ID means same supply
        assertNotEquals(water1, water3); // Different ID means different supply

        // Test hash code
        assertEquals(water1.hashCode(), water2.hashCode());
        assertNotEquals(water1.hashCode(), water3.hashCode());
    }

    @Test
    public void testToString() {
        // Test the toString method
        String str = water.toString();

        assertTrue(str.contains(Integer.toString(SUPPLY_ID)));
        assertTrue(str.contains(TYPE));
        assertTrue(str.contains(ALLOCATION_DATE));
    }

    @Test
    public void testWaterExpiryForLocation() {
        // Create a location
        Location location = new Location("Shelter", "123 Main St");

        // Create water supply allocated yesterday (expired)
        Water expiredWater = new Water(2, "water", 1, LocalDate.now().minusDays(1).toString());

        // Allocate to location
        expiredWater.allocateToLocation(location);

        // Water should not expire when allocated to a location
        assertFalse(expiredWater.isExpired());
    }

    @Test
    public void testWaterExpiryForPerson() {
        // Create a person
        DisasterVictim person = new DisasterVictim(1, "John", "Doe");

        // Create water supply allocated yesterday (expired)
        Water expiredWater = new Water(2, "water", 1, LocalDate.now().minusDays(1).toString());

        // Allocate to person
        expiredWater.allocateToPerson(person);

        // Water should expire when allocated to a person
        assertTrue(expiredWater.isExpired());
    }
}
