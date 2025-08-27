
package edu.ucalgary.oop;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

/**
 * Test class for ReliefService
 */
public class ReliefServiceTest {

    private ReliefService service;
    private Inquirer inquirer;
    private DisasterVictim seekingVictim;
    private static final String INQUIRY_ID = "INQ-001";
    private static final LocalDate DATE_OF_INQUIRY = LocalDate.now();
    private static final String INFO_PROVIDED = "Looking for family member";

    @BeforeEach
    public void setUp() {
        // Create an inquirer and victim for testing
        inquirer = new Inquirer("John", "Doe", "Friend of victim");
        seekingVictim = new DisasterVictim(1, "Alice", "Brown");

        // Create a relief service for testing
        service = new ReliefService(INQUIRY_ID, DATE_OF_INQUIRY, INFO_PROVIDED, inquirer, seekingVictim);
    }

    @Test
    public void testConstructorAndGetters() {
        // Test the constructor and basic getters
        assertEquals(INQUIRY_ID, service.getInquiryId());
        assertEquals(DATE_OF_INQUIRY, service.getDateOfInquiry());
        assertEquals(INFO_PROVIDED, service.getInfoProvided());
        assertEquals(inquirer, service.getInquirer());
        assertEquals(seekingVictim, service.getSeekingVictim());
    }

    @Test
    public void testSetters() {
        // Test all the setters
        String newInquiryId = "INQ-002";
        LocalDate newDateOfInquiry = LocalDate.now().plusDays(1);
        String newInfoProvided = "Updated information";
        Inquirer newInquirer = new Inquirer("Jane", "Smith", "Relative");
        DisasterVictim newSeekingVictim = new DisasterVictim(2, "Bob", "Jones");

        service.setInquiryId(newInquiryId);
        service.setDateOfInquiry(newDateOfInquiry);
        service.setInfoProvided(newInfoProvided);
        service.setInquirer(newInquirer);
        service.setSeekingVictim(newSeekingVictim);

        assertEquals(newInquiryId, service.getInquiryId());
        assertEquals(newDateOfInquiry, service.getDateOfInquiry());
        assertEquals(newInfoProvided, service.getInfoProvided());
        assertEquals(newInquirer, service.getInquirer());
        assertEquals(newSeekingVictim, service.getSeekingVictim());
    }

    @Test
    public void testNullInquiryId() {
        // Test constructor with null inquiry ID
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            new ReliefService(null, DATE_OF_INQUIRY, INFO_PROVIDED, inquirer, seekingVictim);
        });

        assertTrue(exception1.getMessage().contains("inquiry ID"));

        // Test setter with null inquiry ID
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            service.setInquiryId(null);
        });

        assertTrue(exception2.getMessage().contains("inquiry ID"));
    }

    @Test
    public void testNullDateOfInquiry() {
        // Test constructor with null date of inquiry
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            new ReliefService(INQUIRY_ID, null, INFO_PROVIDED, inquirer, seekingVictim);
        });

        assertTrue(exception1.getMessage().contains("date of inquiry"));

        // Test setter with null date of inquiry
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            service.setDateOfInquiry(null);
        });

        assertTrue(exception2.getMessage().contains("date of inquiry"));
    }

    @Test
    public void testNullInfoProvided() {
        // Test constructor with null info provided
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            new ReliefService(INQUIRY_ID, DATE_OF_INQUIRY, null, inquirer, seekingVictim);
        });

        assertTrue(exception1.getMessage().contains("info provided"));

        // Test setter with null info provided
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            service.setInfoProvided(null);
        });

        assertTrue(exception2.getMessage().contains("info provided"));
    }

    @Test
    public void testNullInquirer() {
        // Test constructor with null inquirer
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            new ReliefService(INQUIRY_ID, DATE_OF_INQUIRY, INFO_PROVIDED, null, seekingVictim);
        });

        assertTrue(exception1.getMessage().contains("inquirer"));

        // Test setter with null inquirer
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            service.setInquirer(null);
        });

        assertTrue(exception2.getMessage().contains("inquirer"));
    }

    @Test
    public void testNullSeekingVictim() {
        // Test constructor with null seeking victim
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            new ReliefService(INQUIRY_ID, DATE_OF_INQUIRY, INFO_PROVIDED, inquirer, null);
        });

        assertTrue(exception1.getMessage().contains("seeking victim"));

        // Test setter with null seeking victim
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            service.setSeekingVictim(null);
        });

        assertTrue(exception2.getMessage().contains("seeking victim"));
    }

    @Test
    public void testLogInquiry() {
        // Create a new location
        Location location = new Location("Shelter", "123 Main St");

        // Log an inquiry
        ReliefService loggedService = ReliefService.logInquiry(inquirer, seekingVictim, location, INFO_PROVIDED);

        // Check that the inquiry was logged correctly
        assertNotNull(loggedService);
        assertEquals(inquirer, loggedService.getInquirer());
        assertEquals(seekingVictim, loggedService.getSeekingVictim());
        assertEquals(INFO_PROVIDED, loggedService.getInfoProvided());
        assertNotNull(loggedService.getInquiryId());
        assertNotNull(loggedService.getDateOfInquiry());
    }

    @Test
    public void testLogInquiryWithNullParams() {
        // Create a new location
        Location location = new Location("Shelter", "123 Main St");

        // Test with null inquirer
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            ReliefService.logInquiry(null, seekingVictim, location, INFO_PROVIDED);
        });

        assertTrue(exception1.getMessage().contains("inquirer"));

        // Test with null seeking victim
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            ReliefService.logInquiry(inquirer, null, location, INFO_PROVIDED);
        });

        assertTrue(exception2.getMessage().contains("seeking victim"));

        // Test with null location
        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            ReliefService.logInquiry(inquirer, seekingVictim, null, INFO_PROVIDED);
        });

        assertTrue(exception3.getMessage().contains("location"));

        // Test with null info provided
        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            ReliefService.logInquiry(inquirer, seekingVictim, location, null);
        });

        assertTrue(exception4.getMessage().contains("info provided"));
    }

    @Test
    public void testEqualsAndHashCode() {
        // Create two relief services with same inquiry ID
        ReliefService service1 = new ReliefService(INQUIRY_ID, DATE_OF_INQUIRY, INFO_PROVIDED, inquirer, seekingVictim);
        ReliefService service2 = new ReliefService(INQUIRY_ID, DATE_OF_INQUIRY.plusDays(1), "Different info", inquirer, seekingVictim);
        ReliefService service3 = new ReliefService("INQ-002", DATE_OF_INQUIRY, INFO_PROVIDED, inquirer, seekingVictim);

        // Test equals
        assertEquals(service1, service2); // Same inquiry ID means same service
        assertNotEquals(service1, service3); // Different inquiry ID means different service

        // Test hash code
        assertEquals(service1.hashCode(), service2.hashCode());
        assertNotEquals(service1.hashCode(), service3.hashCode());
    }

    @Test
    public void testToString() {
        // Test the toString method
        String str = service.toString();

        assertTrue(str.contains(INQUIRY_ID));
        assertTrue(str.contains(DATE_OF_INQUIRY.toString()));
        assertTrue(str.contains(INFO_PROVIDED));
        assertTrue(str.contains(inquirer.getFirstName()));
        assertTrue(str.contains(seekingVictim.getFirstName()));
    }
}
