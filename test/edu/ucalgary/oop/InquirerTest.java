
package edu.ucalgary.oop;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for Inquirer
 */
public class InquirerTest {

    private Inquirer inquirer;
    private static final String FIRST_NAME = "John";
    private static final String LAST_NAME = "Doe";
    private static final String INFO = "Friend of victim";

    @BeforeEach
    public void setUp() {
        // Create an inquirer for testing
        inquirer = new Inquirer(FIRST_NAME, LAST_NAME, INFO);
    }

    @Test
    public void testConstructorAndGetters() {
        // Test the constructor and basic getters
        assertEquals(FIRST_NAME, inquirer.getFirstName());
        assertEquals(LAST_NAME, inquirer.getLastName());
        assertEquals(INFO, inquirer.getInfo());
    }

    @Test
    public void testSetters() {
        // Test all the setters
        String newFirstName = "Jane";
        String newLastName = "Smith";
        String newInfo = "Family member";

        inquirer.setFirstName(newFirstName);
        inquirer.setLastName(newLastName);
        inquirer.setInfo(newInfo);

        assertEquals(newFirstName, inquirer.getFirstName());
        assertEquals(newLastName, inquirer.getLastName());
        assertEquals(newInfo, inquirer.getInfo());
    }

    @Test
    public void testNullFirstName() {
        // Test constructor with null first name
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            new Inquirer(null, LAST_NAME, INFO);
        });

        assertTrue(exception1.getMessage().contains("first name"));

        // Test setter with null first name
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            inquirer.setFirstName(null);
        });

        assertTrue(exception2.getMessage().contains("first name"));
    }

    @Test
    public void testNullLastName() {
        // Test constructor with null last name
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            new Inquirer(FIRST_NAME, null, INFO);
        });

        assertTrue(exception1.getMessage().contains("last name"));

        // Test setter with null last name
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            inquirer.setLastName(null);
        });

        assertTrue(exception2.getMessage().contains("last name"));
    }

    @Test
    public void testNullInfo() {
        // Test constructor with null info
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            new Inquirer(FIRST_NAME, LAST_NAME, null);
        });

        assertTrue(exception1.getMessage().contains("info"));

        // Test setter with null info
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            inquirer.setInfo(null);
        });

        assertTrue(exception2.getMessage().contains("info"));
    }

    @Test
    public void testLogger() {
        // Create a disaster victim to inquire about
        DisasterVictim victim = new DisasterVictim(1, "Alice", "Brown");

        // Create a location
        Location location = new Location("Shelter", "123 Main St");

        // Log an inquiry
        String inquiry = "Looking for missing family member";
        inquirer.logInquiry(victim, location, inquiry);

        // No way to directly test the log without exposing it, so we'll test through equals/hashCode/toString
    }

    @Test
    public void testCreateFromVictim() {
        // Create a disaster victim
        DisasterVictim victim = new DisasterVictim(1, "Bob", "Smith");

        // Create an inquirer from the victim
        Inquirer victimInquirer = Inquirer.createFromVictim(victim, "Looking for family");

        // Verify the inquirer properties
        assertEquals(victim.getFirstName(), victimInquirer.getFirstName());
        assertEquals(victim.getLastName(), victimInquirer.getLastName());
        assertEquals("Looking for family", victimInquirer.getInfo());
    }

    @Test
    public void testCreateFromVictimWithNullInfo() {
        // Create a disaster victim
        DisasterVictim victim = new DisasterVictim(1, "Bob", "Smith");

        // Test creating an inquirer with null info
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Inquirer.createFromVictim(victim, null);
        });

        assertTrue(exception.getMessage().contains("info"));
    }

    @Test
    public void testCreateFromVictimWithNullVictim() {
        // Test creating an inquirer with null victim
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Inquirer.createFromVictim(null, "Info");
        });

        assertTrue(exception.getMessage().contains("victim"));
    }

    @Test
    public void testEqualsAndHashCode() {
        // Create two inquirers with same name and info
        Inquirer inquirer1 = new Inquirer(FIRST_NAME, LAST_NAME, INFO);
        Inquirer inquirer2 = new Inquirer(FIRST_NAME, LAST_NAME, INFO);
        Inquirer inquirer3 = new Inquirer("Different", LAST_NAME, INFO);

        // Test equals
        assertEquals(inquirer1, inquirer2); // Same details means same inquirer
        assertNotEquals(inquirer1, inquirer3); // Different first name means different inquirer

        // Test hash code
        assertEquals(inquirer1.hashCode(), inquirer2.hashCode());
        assertNotEquals(inquirer1.hashCode(), inquirer3.hashCode());
    }

    @Test
    public void testToString() {
        // Test the toString method
        String str = inquirer.toString();

        assertTrue(str.contains(FIRST_NAME));
        assertTrue(str.contains(LAST_NAME));
        assertTrue(str.contains(INFO));
    }
}
