package edu.ucalgary.oop;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for Supply (base class)
 */
public class SupplyTest {

    private Supply supply;
    private static final int SUPPLY_ID = 1;
    private static final String TYPE = "generic";
    private static final int QUANTITY = 5;

    @BeforeEach
    public void setUp() {
        // Create a supply for testing using an anonymous class since Supply is abstract
        supply = new Supply(SUPPLY_ID, TYPE, QUANTITY) {
            // No need to add methods as we're just testing the base class functionality
        };
    }

    @Test
    public void testConstructorAndGetters() {
        // Test the constructor and basic getters
        assertEquals(SUPPLY_ID, supply.getSupplyID());
        assertEquals(TYPE, supply.getType());
        assertEquals(QUANTITY, supply.getQuantity());
    }

    @Test
    public void testSetters() {
        // Test the setters
        String newType = "new type";
        int newQuantity = 10;

        supply.setType(newType);
        supply.setQuantity(newQuantity);

        assertEquals(newType, supply.getType());
        assertEquals(newQuantity, supply.getQuantity());
    }

    @Test
    public void testInvalidQuantity() {
        // Test setting an invalid quantity (negative)
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            supply.setQuantity(-1);
        });

        assertTrue(exception.getMessage().contains("quantity"));
    }

    @Test
    public void testNullType() {
        // Test setting a null type
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            supply.setType(null);
        });

        assertTrue(exception.getMessage().contains("type"));
    }

    @Test
    public void testEqualsAndHashCode() {
        // Create two supplies with same ID but different types
        Supply supply1 = new Supply(1, "type1", 1) {};
        Supply supply2 = new Supply(1, "type2", 2) {};
        Supply supply3 = new Supply(2, "type1", 1) {};

        // Test equals
        assertEquals(supply1, supply2); // Same ID means same supply
        assertNotEquals(supply1, supply3); // Different ID means different supply

        // Test hash code
        assertEquals(supply1.hashCode(), supply2.hashCode());
        assertNotEquals(supply1.hashCode(), supply3.hashCode());
    }

    @Test
    public void testToString() {
        // Test the toString method
        String str = supply.toString();

        assertTrue(str.contains(Integer.toString(SUPPLY_ID)));
        assertTrue(str.contains(TYPE));
        assertTrue(str.contains(Integer.toString(QUANTITY)));
    }

    @Test
    public void testComments() {
        // Test setting and getting comments
        String comments = "Test comments";
        supply.setComments(comments);
        assertEquals(comments, supply.getComments());

        // Test setting comments to null (should be allowed)
        supply.setComments(null);
        assertNull(supply.getComments());
    }

    @Test
    public void testAllocation() {
        // Test that a supply is not allocated by default
        assertNull(supply.getAllocatedPerson());
        assertNull(supply.getAllocatedLocation());

        // Create a person and a location
        DisasterVictim person = new DisasterVictim(1, "John", "Doe");
        Location location = new Location("Shelter", "123 Main St");

        // Allocate to person
        supply.allocateToPerson(person);
        assertEquals(person, supply.getAllocatedPerson());
        assertNull(supply.getAllocatedLocation());

        // Allocate to location
        supply.allocateToLocation(location);
        assertEquals(location, supply.getAllocatedLocation());
        assertNull(supply.getAllocatedPerson());
    }

    @Test
    public void testDeallocate() {
        // Create a person and a location
        DisasterVictim person = new DisasterVictim(1, "John", "Doe");
        Location location = new Location("Shelter", "123 Main St");

        // Allocate to person
        supply.allocateToPerson(person);

        // Deallocate
        supply.deallocate();
        assertNull(supply.getAllocatedPerson());
        assertNull(supply.getAllocatedLocation());

        // Allocate to location
        supply.allocateToLocation(location);

        // Deallocate
        supply.deallocate();
        assertNull(supply.getAllocatedPerson());
        assertNull(supply.getAllocatedLocation());
    }
}
