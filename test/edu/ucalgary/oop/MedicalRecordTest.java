
package edu.ucalgary.oop;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for MedicalRecord
 */
public class MedicalRecordTest {

    private MedicalRecord record;
    private Location location;
    private static final String TREATMENT_DETAILS = "Broken arm";
    private static final String DATE_OF_TREATMENT = "2025-01-05";

    @BeforeEach
    public void setUp() {
        // Create a location for testing
        location = new Location("Hospital", "123 Main St");

        // Create a medical record for testing
        record = new MedicalRecord(location, TREATMENT_DETAILS, DATE_OF_TREATMENT);
    }

    @Test
    public void testConstructorAndGetters() {
        // Test the constructor and basic getters
        assertEquals(location, record.getLocation());
        assertEquals(TREATMENT_DETAILS, record.getTreatmentDetails());
        assertEquals(DATE_OF_TREATMENT, record.getDateOfTreatment());
    }

    @Test
    public void testSetters() {
        // Test all the setters
        Location newLocation = new Location("Clinic", "456 Oak Ave");
        String newTreatmentDetails = "Dehydration";
        String newDateOfTreatment = "2025-01-06";

        record.setLocation(newLocation);
        record.setTreatmentDetails(newTreatmentDetails);
        record.setDateOfTreatment(newDateOfTreatment);

        assertEquals(newLocation, record.getLocation());
        assertEquals(newTreatmentDetails, record.getTreatmentDetails());
        assertEquals(newDateOfTreatment, record.getDateOfTreatment());
    }

    @Test
    public void testNullLocation() {
        // Test constructor with null location
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            new MedicalRecord(null, TREATMENT_DETAILS, DATE_OF_TREATMENT);
        });

        assertTrue(exception1.getMessage().contains("location"));

        // Test setter with null location
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            record.setLocation(null);
        });

        assertTrue(exception2.getMessage().contains("location"));
    }

    @Test
    public void testNullTreatmentDetails() {
        // Test constructor with null treatment details
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            new MedicalRecord(location, null, DATE_OF_TREATMENT);
        });

        assertTrue(exception1.getMessage().contains("treatment details"));

        // Test setter with null treatment details
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            record.setTreatmentDetails(null);
        });

        assertTrue(exception2.getMessage().contains("treatment details"));
    }

    @Test
    public void testNullDateOfTreatment() {
        // Test constructor with null date of treatment
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            new MedicalRecord(location, TREATMENT_DETAILS, null);
        });

        assertTrue(exception1.getMessage().contains("date of treatment"));

        // Test setter with null date of treatment
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            record.setDateOfTreatment(null);
        });

        assertTrue(exception2.getMessage().contains("date of treatment"));
    }

    @Test
    public void testEqualsAndHashCode() {
        // Create two medical records with same location, treatment details and date
        MedicalRecord record1 = new MedicalRecord(location, TREATMENT_DETAILS, DATE_OF_TREATMENT);
        MedicalRecord record2 = new MedicalRecord(location, TREATMENT_DETAILS, DATE_OF_TREATMENT);
        Location otherLocation = new Location("Clinic", "456 Oak Ave");
        MedicalRecord record3 = new MedicalRecord(otherLocation, TREATMENT_DETAILS, DATE_OF_TREATMENT);

        // Test equals
        assertEquals(record1, record2); // Same details means same record
        assertNotEquals(record1, record3); // Different location means different record

        // Test hash code
        assertEquals(record1.hashCode(), record2.hashCode());
        assertNotEquals(record1.hashCode(), record3.hashCode());
    }

    @Test
    public void testToString() {
        // Test the toString method
        String str = record.toString();

        assertTrue(str.contains(location.getName()));
        assertTrue(str.contains(TREATMENT_DETAILS));
        assertTrue(str.contains(DATE_OF_TREATMENT));
    }
}
