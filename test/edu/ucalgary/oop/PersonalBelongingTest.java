package edu.ucalgary.oop;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for PersonalBelonging
 */
public class PersonalBelongingTest {

    private PersonalBelonging belonging;
    private static final int SUPPLY_ID = 1;
    private static final String TYPE = "personal item";
    private static final int QUANTITY = 1;
    private static final String DESCRIPTION = "Green leather suitcase";

    @BeforeEach
    public void setUp() {
        // Create a personal belonging for testing
        belonging = new PersonalBelonging(SUPPLY_ID, TYPE, QUANTITY, DESCRIPTION);
    }

    @Test
    public void testConstructorAndGetters() {
        // Test the constructor and basic getters
        assertEquals(SUPPLY_ID, belonging.getSupplyID());
        assertEquals(TYPE, belonging.getType());
        assertEquals(QUANTITY, belonging.getQuantity());
        assertEquals(DESCRIPTION, belonging.getDescription());
    }

    @Test
    public void testSetDescription() {
        // Test setting the description
        String newDescription = "Red backpack";
        belonging.setDescription(newDescription);
        assertEquals(newDescription, belonging.getDescription());
    }

    @Test
    public void testNullDescription() {
        // Test setting a null description
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            belonging.setDescription(null);
        });

        assertTrue(exception.getMessage().contains("description"));
    }

    @Test
    public void testInheritedMethods() {
        // Test that inherited methods work correctly
        String newType = "personal belonging";
        int newQuantity = 2;
        String comments = "Test comments";

        belonging.setType(newType);
        belonging.setQuantity(newQuantity);
        belonging.setComments(comments);

        assertEquals(newType, belonging.getType());
        assertEquals(newQuantity, belonging.getQuantity());
        assertEquals(comments, belonging.getComments());
    }

    @Test
    public void testAllocationToPerson() {
        // Create a person
        DisasterVictim person = new DisasterVictim(1, "John", "Doe");

        // Allocate to person
        belonging.allocateToPerson(person);
        assertEquals(person, belonging.getAllocatedPerson());
        assertNull(belonging.getAllocatedLocation());
    }

    @Test
    public void testAllocationToLocation() {
        // Create a location
        Location location = new Location("Shelter", "123 Main St");

        // Attempt to allocate to location - should throw exception for personal belongings
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            belonging.allocateToLocation(location);
        });

        assertTrue(exception.getMessage().contains("personal belonging"));

        // Verify allocation state is unchanged
        assertNull(belonging.getAllocatedPerson());
        assertNull(belonging.getAllocatedLocation());
    }

    @Test
    public void testDeallocate() {
        // Create a person
        DisasterVictim person = new DisasterVictim(1, "John", "Doe");

        // Allocate to person
        belonging.allocateToPerson(person);

        // Deallocate
        belonging.deallocate();
        assertNull(belonging.getAllocatedPerson());
        assertNull(belonging.getAllocatedLocation());
    }

    @Test
    public void testEqualsAndHashCode() {
        // Create two personal belongings with same ID but different descriptions
        PersonalBelonging belonging1 = new PersonalBelonging(1, "item", 1, "Green suitcase");
        PersonalBelonging belonging2 = new PersonalBelonging(1, "item", 1, "Red backpack");
        PersonalBelonging belonging3 = new PersonalBelonging(2, "item", 1, "Green suitcase");

        // Test equals
        assertEquals(belonging1, belonging2); // Same ID means same supply
        assertNotEquals(belonging1, belonging3); // Different ID means different supply

        // Test hash code
        assertEquals(belonging1.hashCode(), belonging2.hashCode());
        assertNotEquals(belonging1.hashCode(), belonging3.hashCode());
    }

    @Test
    public void testToString() {
        // Test the toString method
        String str = belonging.toString();

        assertTrue(str.contains(Integer.toString(SUPPLY_ID)));
        assertTrue(str.contains(TYPE));
        assertTrue(str.contains(DESCRIPTION));
    }
}
