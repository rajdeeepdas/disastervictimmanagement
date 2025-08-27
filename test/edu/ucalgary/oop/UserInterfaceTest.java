
package edu.ucalgary.oop;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Test class for UserInterface
 */
@ExtendWith(MockitoExtension.class)
public class UserInterfaceTest {

    @Mock
    private DatabaseManager mockDbManager;

    @Mock
    private LanguageManager mockLangManager;

    private UserInterface ui;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;

    @BeforeEach
    public void setUp() {
        // Redirect stdout
        System.setOut(new PrintStream(outContent));

        // Set up mocks
        when(mockLangManager.getTranslation(anyString())).thenAnswer(i -> i.getArgument(0));
        when(mockLangManager.getFormattedTranslation(anyString(), any())).thenAnswer(i -> {
            String key = i.getArgument(0);
            Object[] args = i.getArgument(1, Object[].class);
            return key + ": " + String.join(", ", (String[])args);
        });

        // Create a user interface for testing
        ui = new UserInterface(mockDbManager, mockLangManager);
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }

    @Test
    public void testConstructor() {
        // Test the constructor
        assertNotNull(ui);
        assertEquals(mockDbManager, ui.getDbManager());
        assertEquals(mockLangManager, ui.getLangManager());
    }

    @Test
    public void testDisplayMenu() {
        // Test displaying the menu
        ui.displayMenu();

        // Verify menu was displayed
        String output = outContent.toString();
        assertTrue(output.contains("menu_title"));
        assertTrue(output.contains("menu_option_1"));
        assertTrue(output.contains("menu_option_2"));
        assertTrue(output.contains("menu_exit"));
    }

    @Test
    public void testHandleUserChoice() {
        // Set up test data
        List<DisasterVictim> victims = new ArrayList<>();
        victims.add(new DisasterVictim(1, "John", "Doe"));

        List<Location> locations = new ArrayList<>();
        locations.add(new Location("Shelter", "123 Main St"));

        List<Supply> supplies = new ArrayList<>();
        supplies.add(new Blanket(1, "blanket", 5));

        // Provide user input for various scenarios
        // Mock user input for victim information
        String victimsInput = "1\nJane\nSmith\n1990-01-01\nWoman\n555-1234\nTest comments\n0\n";
        System.setIn(new ByteArrayInputStream(victimsInput.getBytes()));

        // Test handling victim information
        ui.handleUserChoice(1, victims, locations, supplies);

        // Verify victim was added
        assertEquals(2, victims.size());
        assertEquals("Jane", victims.get(1).getFirstName());

        // Mock user input for location information
        String locationInput = "1\nNew Shelter\n456 Oak Ave\n0\n";
        System.setIn(new ByteArrayInputStream(locationInput.getBytes()));

        // Test handling location information
        ui.handleUserChoice(2, victims, locations, supplies);

        // Verify location was added
        assertEquals(2, locations.size());
        assertEquals("New Shelter", locations.get(1).getName());
    }

    @Test
    public void testAddVictim() {
        // Set up test data
        List<DisasterVictim> victims = new ArrayList<>();

        // Mock user input for adding a victim
        String input = "John\nDoe\n1990-01-01\nMan\n555-1234\nTest comments\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Test adding a victim
        ui.addVictim(victims);

        // Verify victim was added
        assertEquals(1, victims.size());
        assertEquals("John", victims.get(0).getFirstName());
        assertEquals("Doe", victims.get(0).getLastName());
        assertEquals(LocalDate.of(1990, 1, 1), victims.get(0).getDateOfBirth());
        assertEquals("Man", victims.get(0).getGender());
        assertEquals("555-1234", victims.get(0).getPhoneNumber());
        assertEquals("Test comments", victims.get(0).getComments());
    }

    @Test
    public void testDisplayVictims() {
        // Set up test data
        List<DisasterVictim> victims = new ArrayList<>();
        victims.add(new DisasterVictim(1, "John", "Doe"));
        victims.add(new DisasterVictim(2, "Jane", "Smith"));

        // Test displaying victims
        ui.displayVictims(victims);

        // Verify victims were displayed
        String output = outContent.toString();
        assertTrue(output.contains("John"));
        assertTrue(output.contains("Doe"));
        assertTrue(output.contains("Jane"));
        assertTrue(output.contains("Smith"));
    }

    @Test
    public void testAddLocation() {
        // Set up test data
        List<Location> locations = new ArrayList<>();

        // Mock user input for adding a location
        String input = "Shelter\n123 Main St\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Test adding a location
        ui.addLocation(locations);

        // Verify location was added
        assertEquals(1, locations.size());
        assertEquals("Shelter", locations.get(0).getName());
        assertEquals("123 Main St", locations.get(0).getAddress());
    }

    @Test
    public void testDisplayLocations() {
        // Set up test data
        List<Location> locations = new ArrayList<>();
        locations.add(new Location("Shelter", "123 Main St"));
        locations.add(new Location("Hospital", "456 Oak Ave"));

        // Test displaying locations
        ui.displayLocations(locations);

        // Verify locations were displayed
        String output = outContent.toString();
        assertTrue(output.contains("Shelter"));
        assertTrue(output.contains("123 Main St"));
        assertTrue(output.contains("Hospital"));
        assertTrue(output.contains("456 Oak Ave"));
    }

    @Test
    public void testAddSupply() {
        // Set up test data
        List<Supply> supplies = new ArrayList<>();

        // Mock user input for adding a blanket
        String input = "1\nblanket\n5\nTest comments\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Test adding a supply
        ui.addSupply(supplies);

        // Verify supply was added
        assertEquals(1, supplies.size());
        assertEquals("blanket", supplies.get(0).getType());
        assertEquals(5, supplies.get(0).getQuantity());
        assertEquals("Test comments", supplies.get(0).getComments());
    }

    @Test
    public void testAddPersonalBelonging() {
        // Set up test data
        List<Supply> supplies = new ArrayList<>();

        // Mock user input for adding a personal belonging
        String input = "personal item\n1\nGreen leather suitcase\nTest comments\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Test adding a personal belonging
        ui.addPersonalBelonging(supplies);

        // Verify personal belonging was added
        assertEquals(1, supplies.size());
        assertTrue(supplies.get(0) instanceof PersonalBelonging);
        assertEquals("personal item", supplies.get(0).getType());
        assertEquals(1, supplies.get(0).getQuantity());
        assertEquals("Green leather suitcase", ((PersonalBelonging)supplies.get(0)).getDescription());
        assertEquals("Test comments", supplies.get(0).getComments());
    }

    @Test
    public void testAddCot() {
        // Set up test data
        List<Supply> supplies = new ArrayList<>();

        // Mock user input for adding a cot
        String input = "cot\n1\n101\nB6\nTest comments\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Test adding a cot
        ui.addCot(supplies);

        // Verify cot was added
        assertEquals(1, supplies.size());
        assertTrue(supplies.get(0) instanceof Cot);
        assertEquals("cot", supplies.get(0).getType());
        assertEquals(1, supplies.get(0).getQuantity());
        assertEquals("101", ((Cot)supplies.get(0)).getRoomNumber());
        assertEquals("B6", ((Cot)supplies.get(0)).getGridLocation());
        assertEquals("Test comments", supplies.get(0).getComments());
    }

    @Test
    public void testAddWater() {
        // Set up test data
        List<Supply> supplies = new ArrayList<>();

        // Mock user input for adding water
        String input = "water\n5\n" + LocalDate.now() + "\nTest comments\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Test adding water
        ui.addWater(supplies);

        // Verify water was added
        assertEquals(1, supplies.size());
        assertTrue(supplies.get(0) instanceof Water);
        assertEquals("water", supplies.get(0).getType());
        assertEquals(5, supplies.get(0).getQuantity());
        assertEquals(LocalDate.now().toString(), ((Water)supplies.get(0)).getAllocationDate());
        assertEquals("Test comments", supplies.get(0).getComments());
    }

    @Test
    public void testDisplaySupplies() {
        // Set up test data
        List<Supply> supplies = new ArrayList<>();
        supplies.add(new Blanket(1, "blanket", 5));
        supplies.add(new Water(2, "water", 10, LocalDate.now().toString()));

        // Test displaying supplies
        ui.displaySupplies(supplies);

        // Verify supplies were displayed
        String output = outContent.toString();
        assertTrue(output.contains("blanket"));
        assertTrue(output.contains("water"));
    }

    @Test
    public void testLoggingInquiry() {
        // Set up test data
        List<DisasterVictim> victims = new ArrayList<>();
        victims.add(new DisasterVictim(1, "John", "Doe"));

        List<Location> locations = new ArrayList<>();
        locations.add(new Location("Shelter", "123 Main St"));

        // Mock user input for logging an inquiry
        String input = "1\nJane\nSmith\nFriend\n1\n1\nLooking for family member\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Test logging an inquiry
        ui.logInquiry(victims, locations);

        // Verify that methods were called (can't directly test ReliefService creation)
        verify(mockLangManager, atLeastOnce()).getTranslation(anyString());
    }

    @Test
    public void testChangingLanguage() {
        // Set up mocks
        when(mockLangManager.getSupportedLanguages()).thenReturn(new String[]{"en-CA", "fr-FR"});
        doNothing().when(mockLangManager).changeLanguage(anyString(), anyString());

        // Mock user input for changing language
        String input = "2\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Test changing language
        ui.changeLanguage();

        // Verify language was changed
        verify(mockLangManager).changeLanguage("fr", "FR");
    }

    @Test
    public void testGetUserInput() {
        // Mock user input
        String input = "Test input\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Test getting user input
        String result = ui.getUserInput("prompt");

        // Verify prompt was displayed and input was read
        assertEquals("Test input", result);
        assertTrue(outContent.toString().contains("prompt"));
    }

    @Test
    public void testGetUserIntegerInput() {
        // Mock user input - first invalid, then valid
        String input = "not a number\n42\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Test getting user integer input
        int result = ui.getUserIntegerInput("prompt", 1, 100);

        // Verify prompt was displayed and input was read
        assertEquals(42, result);
        assertTrue(outContent.toString().contains("prompt"));
        assertTrue(outContent.toString().contains("error_invalid_number"));
    }

    @Test
    public void testGetUserDateInput() {
        // Mock user input - first invalid, then valid
        String input = "not a date\n2025-01-01\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Test getting user date input
        LocalDate result = ui.getUserDateInput("prompt");

        // Verify prompt was displayed and input was read
        assertEquals(LocalDate.of(2025, 1, 1), result);
        assertTrue(outContent.toString().contains("prompt"));
        assertTrue(outContent.toString().contains("error_invalid_date"));
    }

    @Test
    public void testAllocateSupply() {
        // Set up test data
        List<DisasterVictim> victims = new ArrayList<>();
        victims.add(new DisasterVictim(1, "John", "Doe"));

        List<Location> locations = new ArrayList<>();
        locations.add(new Location("Shelter", "123 Main St"));

        List<Supply> supplies = new ArrayList<>();
        supplies.add(new Blanket(1, "blanket", 5));

        // Mock user input for allocating a supply to a person
        String input = "1\n1\n1\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Test allocating a supply
        ui.allocateSupply(victims, locations, supplies);

        // Verify supply was allocated
        Supply supply = supplies.get(0);
        DisasterVictim victim = victims.get(0);
        assertEquals(victim, supply.getAllocatedPerson());
        assertNull(supply.getAllocatedLocation());
    }

    @Test
    public void testMainLoop() {
        // Mock user input for the main loop - exit on first iteration
        String input = "0\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Test main loop
        ui.mainLoop();

        // Verify menu was displayed
        assertTrue(outContent.toString().contains("menu_title"));
    }
}
