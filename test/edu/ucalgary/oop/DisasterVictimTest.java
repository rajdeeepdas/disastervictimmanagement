package edu.ucalgary.oop;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Test class for DisasterVictim
 */
public class DisasterVictimTest {

    private DisasterVictim victim;
    private static final int VICTIM_ID = 1;
    private static final String FIRST_NAME = "John";
    private static final String LAST_NAME = "Doe";
    private static final String GENDER = "Man";
    private static final String PHONE = "555-1234";
    private static final String COMMENTS = "Test comments";
    private static final LocalDate DOB = LocalDate.of(1990, 1, 1);

    @BeforeEach
    public void setUp() {
        // Create a new disaster victim for each test
        victim = new DisasterVictim(VICTIM_ID, FIRST_NAME, LAST_NAME);
        victim.setDateOfBirth(DOB);
        victim.setGender(GENDER);
        victim.setPhoneNumber(PHONE);
        victim.setComments(COMMENTS);
    }

    @Test
    public void testConstructorAndGetters() {
        // Test the constructor and basic getters
        assertEquals(VICTIM_ID, victim.getVictimID());
        assertEquals(FIRST_NAME, victim.getFirstName());
        assertEquals(LAST_NAME, victim.getLastName());
        assertEquals(DOB, victim.getDateOfBirth());
        assertEquals(GENDER, victim.getGender());
        assertEquals(PHONE, victim.getPhoneNumber());
        assertEquals(COMMENTS, victim.getComments());
    }

    @Test
    public void testSetters() {
        // Test all the setters
        String newFirstName = "Jane";
        String newLastName = "Smith";
        LocalDate newDOB = LocalDate.of(1995, 5, 15);
        String newGender = "Woman";
        String newPhone = "555-5678";
        String newComments = "Updated comments";

        victim.setFirstName(newFirstName);
        victim.setLastName(newLastName);
        victim.setDateOfBirth(newDOB);
        victim.setGender(newGender);
        victim.setPhoneNumber(newPhone);
        victim.setComments(newComments);

        assertEquals(newFirstName, victim.getFirstName());
        assertEquals(newLastName, victim.getLastName());
        assertEquals(newDOB, victim.getDateOfBirth());
        assertEquals(newGender, victim.getGender());
        assertEquals(newPhone, victim.getPhoneNumber());
        assertEquals(newComments, victim.getComments());
    }

    @Test
    public void testValidGender() {
        // Test that valid gender values are accepted
        victim.setGender("Man");
        assertEquals("Man", victim.getGender());

        victim.setGender("Woman");
        assertEquals("Woman", victim.getGender());

        victim.setGender("Non-binary person");
        assertEquals("Non-binary person", victim.getGender());

        // Set to null should be allowed (for unknown gender)
        victim.setGender(null);
        assertNull(victim.getGender());
    }

    @Test
    public void testInvalidGender() {
        // Test that invalid gender values throw an exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            victim.setGender("Invalid");
        });

        assertTrue(exception.getMessage().contains("gender"));
    }

    @Test
    public void testAddAndGetMedicalRecord() {
        // Create a medical record
        Location location = new Location("Hospital", "123 Main St");
        MedicalRecord record = new MedicalRecord(location, "Treatment details", "2025-01-05");

        // Add the record
        victim.addMedicalRecord(record);

        // Verify it was added
        MedicalRecord[] records = victim.getMedicalRecords();
        assertEquals(1, records.length);
        assertEquals(record, records[0]);
    }

    @Test
    public void testAddMultipleMedicalRecords() {
        // Create medical records
        Location location1 = new Location("Hospital A", "123 Main St");
        Location location2 = new Location("Hospital B", "456 Side St");
        MedicalRecord record1 = new MedicalRecord(location1, "Treatment A", "2025-01-05");
        MedicalRecord record2 = new MedicalRecord(location2, "Treatment B", "2025-01-06");

        // Add the records
        victim.addMedicalRecord(record1);
        victim.addMedicalRecord(record2);

        // Verify they were added
        MedicalRecord[] records = victim.getMedicalRecords();
        assertEquals(2, records.length);
        assertArrayEquals(new MedicalRecord[]{record1, record2}, records);
    }

    @Test
    public void testNullMedicalRecord() {
        // Test adding a null medical record
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            victim.addMedicalRecord(null);
        });

        assertTrue(exception.getMessage().contains("medical record"));
    }

    @Test
    public void testFamilyGroup() {
        // Create a family group
        FamilyGroup family = new FamilyGroup(1);

        // Set and get the family group
        victim.setFamilyGroup(family);
        assertEquals(family, victim.getFamilyGroup());

        // Set to null should be allowed (for no family group)
        victim.setFamilyGroup(null);
        assertNull(victim.getFamilyGroup());
    }

    @Test
    public void testLocationAssociation() {
        // Create a location
        Location location = new Location("Shelter", "789 Oak St");

        // Test that a victim can be associated with a location
        boolean added = victim.addLocation(location);
        assertTrue(added);

        // Verify the location was added
        Location[] locations = victim.getLocations();
        assertEquals(1, locations.length);
        assertEquals(location, locations[0]);

        // Test removing location
        boolean removed = victim.removeLocation(location);
        assertTrue(removed);

        // Verify the location was removed
        locations = victim.getLocations();
        assertEquals(0, locations.length);
    }

    @Test
    public void testSupplyAllocation() {
        // Create supplies
        Supply blanket = new Blanket(1, "blanket", 1);
        Supply water = new Water(2, "water", 1, LocalDate.now().toString());

        // Add supplies to victim
        boolean added1 = victim.addSupply(blanket);
        boolean added2 = victim.addSupply(water);
        assertTrue(added1);
        assertTrue(added2);

        // Verify supplies were added
        Supply[] supplies = victim.getSupplies();
        assertEquals(2, supplies.length);

        // Test removing supplies
        boolean removed = victim.removeSupply(blanket);
        assertTrue(removed);

        // Verify the supply was removed
        supplies = victim.getSupplies();
        assertEquals(1, supplies.length);
        assertEquals(water, supplies[0]);
    }

    @Test
    public void testEqualsAndHashCode() {
        // Create two victims with same ID but different names
        DisasterVictim victim1 = new DisasterVictim(1, "John", "Doe");
        DisasterVictim victim2 = new DisasterVictim(1, "Jane", "Smith");
        DisasterVictim victim3 = new DisasterVictim(2, "John", "Doe");

        // Test equals
        assertEquals(victim1, victim2); // Same ID means same victim
        assertNotEquals(victim1, victim3); // Different ID means different victim

        // Test hash code
        assertEquals(victim1.hashCode(), victim2.hashCode());
        assertNotEquals(victim1.hashCode(), victim3.hashCode());
    }

    @Test
    public void testToString() {
        // Test the toString method
        String str = victim.toString();

        assertTrue(str.contains(Integer.toString(VICTIM_ID)));
        assertTrue(str.contains(FIRST_NAME));
        assertTrue(str.contains(LAST_NAME));
    }
}
