package edu.ucalgary.oop;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for Cot
 */
public class CotTest {

    private Cot cot;
    private static final int SUPPLY_ID = 1;
    private static final String TYPE = "cot";
    private static final int QUANTITY = 1;
    private static final String ROOM_NUMBER = "101";
    private static final String GRID_LOCATION = "B6";

    @BeforeEach
    public void setUp() {
        // Create a cot for testing
        cot = new Cot(SUPPLY_ID, TYPE, QUANTITY, ROOM_NUMBER, GRID_LOCATION);
    }

    @Test
    public void testConstructorAndGetters() {
        // Test the constructor and basic getters
        assertEquals(SUPPLY_ID, cot.getSupplyID());
        assertEquals(TYPE, cot.getType());
        assertEquals(QUANTITY, cot.getQuantity());
        assertEquals(ROOM_NUMBER, cot.getRoomNumber());
        assertEquals(GRID_LOCATION, cot.getGridLocation());
    }

    @Test
    public void testSetters() {
        // Test setting room number and grid location
        String newRoomNumber = "202";
        String newGridLocation = "C7";

        cot.setRoomNumber(newRoomNumber);
        cot.setGridLocation(newGridLocation);

        assertEquals(newRoomNumber, cot.getRoomNumber());
        assertEquals(newGridLocation, cot.getGridLocation());
    }

    @Test
    public void testNullRoomNumber() {
        // Test setting a null room number
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            cot.setRoomNumber(null);
        });

        assertTrue(exception.getMessage().contains("room number"));
    }

    @Test
    public void testNullGridLocation() {
        // Test setting a null grid location
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            cot.setGridLocation(null);
        });

        assertTrue(exception.getMessage().contains("grid location"));
    }

    @Test
    public void testInheritedMethods() {
        // Test that inherited methods work correctly
        String newType = "new cot";
        int newQuantity = 2;
        String comments = "Test comments";

        cot.setType(newType);
        cot.setQuantity(newQuantity);
        cot.setComments(comments);

        assertEquals(newType, cot.getType());
        assertEquals(newQuantity, cot.getQuantity());
        assertEquals(comments, cot.getComments());
    }

    @Test
    public void testAllocationToPerson() {
        // Create a person
        DisasterVictim person = new DisasterVictim(1, "John", "Doe");

        // Allocate to person
        cot.allocateToPerson(person);
        assertEquals(person, cot.getAllocatedPerson());
        assertNull(cot.getAllocatedLocation());

        // Verify person has the supply
        Supply[] supplies = person.getSupplies();
        boolean found = false;
        for (Supply supply : supplies) {
            if (supply.equals(cot)) {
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
        cot.allocateToLocation(location);
        assertEquals(location, cot.getAllocatedLocation());
        assertNull(cot.getAllocatedPerson());

        // Verify location has the supply
        Supply[] supplies = location.getSupplies();
        boolean found = false;
        for (Supply supply : supplies) {
            if (supply.equals(cot)) {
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
        cot.allocateToPerson(person);

        // Deallocate
        cot.deallocate();
        assertNull(cot.getAllocatedPerson());
        assertNull(cot.getAllocatedLocation());

        // Allocate to location
        cot.allocateToLocation(location);

        // Deallocate
        cot.deallocate();
        assertNull(cot.getAllocatedPerson());
        assertNull(cot.getAllocatedLocation());
    }

    @Test
    public void testEqualsAndHashCode() {
        // Create two cots with same ID but different room numbers
        Cot cot1 = new Cot(1, "cot", 1, "101", "B6");
        Cot cot2 = new Cot(1, "cot", 1, "202", "C7");
        Cot cot3 = new Cot(2, "cot", 1, "101", "B6");

        // Test equals
        assertEquals(cot1, cot2); // Same ID means same supply
        assertNotEquals(cot1, cot3); // Different ID means different supply

        // Test hash code
        assertEquals(cot1.hashCode(), cot2.hashCode());
        assertNotEquals(cot1.hashCode(), cot3.hashCode());
    }

    @Test
    public void testToString() {
        // Test the toString method
        String str = cot.toString();

        assertTrue(str.contains(Integer.toString(SUPPLY_ID)));
        assertTrue(str.contains(TYPE));
        assertTrue(str.contains(ROOM_NUMBER));
        assertTrue(str.contains(GRID_LOCATION));
    }
}
