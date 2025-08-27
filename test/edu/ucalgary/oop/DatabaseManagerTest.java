package edu.ucalgary.oop;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Test class for DatabaseManager
 */
@ExtendWith(MockitoExtension.class)
public class DatabaseManagerTest {

    @Mock
    private Connection mockConnection;

    @Mock
    private Statement mockStatement;

    @Mock
    private PreparedStatement mockPreparedStatement;

    @Mock
    private ResultSet mockResultSet;

    private DatabaseManager dbManager;
    private static final String CONNECTION_URL = "jdbc:postgresql://localhost:5432/ensf380project";

    @BeforeEach
    public void setUp() throws SQLException {
        // Create a database manager for testing
        dbManager = new DatabaseManager(CONNECTION_URL);

        // Set up the mocks
        when(mockConnection.createStatement()).thenReturn(mockStatement);
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
        when(mockStatement.executeQuery(anyString())).thenReturn(mockResultSet);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

        // Set the mocked connection
        dbManager.setConnection(mockConnection);
    }

    @Test
    public void testConstructor() {
        // Test the constructor
        assertEquals(CONNECTION_URL, dbManager.getConnectionURL());
    }

    @Test
    public void testConnect() throws SQLException {
        // Test connecting to the database
        dbManager.connect();

        // Verify the connection was opened
        verify(mockConnection, times(0)).close(); // Connection should not be closed
    }

    @Test
    public void testDisconnect() throws SQLException {
        // Test disconnecting from the database
        dbManager.disconnect();

        // Verify the connection was closed
        verify(mockConnection).close();
    }

    @Test
    public void testLoadData() throws SQLException {
        // Set up mock return values for loading persons
        when(mockResultSet.next()).thenReturn(true, true, false); // Two rows, then no more
        when(mockResultSet.getInt("person_id")).thenReturn(1, 2);
        when(mockResultSet.getString("first_name")).thenReturn("John", "Jane");
        when(mockResultSet.getString("last_name")).thenReturn("Doe", "Smith");
        when(mockResultSet.getString("date_of_birth")).thenReturn("1990-01-01", "1995-05-15");
        when(mockResultSet.getString("gender")).thenReturn("Man", "Woman");
        when(mockResultSet.getString("comments")).thenReturn("Comment 1", "Comment 2");
        when(mockResultSet.getString("phone_number")).thenReturn("555-1234", "555-5678");
        when(mockResultSet.getInt("family_group")).thenReturn(1, 1);

        // Test loading data
        List<DisasterVictim> victims = new ArrayList<>();
        List<Location> locations = new ArrayList<>();
        List<Supply> supplies = new ArrayList<>();

        dbManager.loadData(victims, locations, supplies);

        // Verify that queries were executed
        verify(mockStatement, atLeastOnce()).executeQuery(anyString());

        // Verify that data was loaded
        assertEquals(2, victims.size());
        assertEquals("John", victims.get(0).getFirstName());
        assertEquals("Jane", victims.get(1).getFirstName());
    }

    @Test
    public void testSaveVictim() throws SQLException {
        // Create a victim to save
        DisasterVictim victim = new DisasterVictim(1, "John", "Doe");
        victim.setDateOfBirth(LocalDate.of(1990, 1, 1));
        victim.setGender("Man");
        victim.setComments("Test comments");
        victim.setPhoneNumber("555-1234");

        // Set up mock to return generated key
        when(mockPreparedStatement.getGeneratedKeys()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(true);
        when(mockResultSet.getInt(1)).thenReturn(1);

        // Test saving a victim
        int id = dbManager.saveVictim(victim);

        // Verify that prepared statement was executed
        verify(mockPreparedStatement).executeUpdate();

        // Verify that the ID was returned
        assertEquals(1, id);
    }

    @Test
    public void testSaveLocation() throws SQLException {
        // Create a location to save
        Location location = new Location("Shelter", "123 Main St");

        // Set up mock to return generated key
        when(mockPreparedStatement.getGeneratedKeys()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(true);
        when(mockResultSet.getInt(1)).thenReturn(1);

        // Test saving a location
        int id = dbManager.saveLocation(location);

        // Verify that prepared statement was executed
        verify(mockPreparedStatement).executeUpdate();

        // Verify that the ID was returned
        assertEquals(1, id);
    }

    @Test
    public void testSaveSupply() throws SQLException {
        // Create a supply to save
        Supply supply = new Blanket(1, "blanket", 5);

        // Set up mock to return generated key
        when(mockPreparedStatement.getGeneratedKeys()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(true);
        when(mockResultSet.getInt(1)).thenReturn(1);

        // Test saving a supply
        int id = dbManager.saveSupply(supply);

        // Verify that prepared statement was executed
        verify(mockPreparedStatement).executeUpdate();

        // Verify that the ID was returned
        assertEquals(1, id);
    }

    @Test
    public void testSaveMedicalRecord() throws SQLException {
        // Create a medical record to save
        Location location = new Location("Hospital", "456 Oak Ave");
        DisasterVictim victim = new DisasterVictim(1, "John", "Doe");
        MedicalRecord record = new MedicalRecord(location, "Broken arm", "2025-01-05");

        // Set up mock to return generated key
        when(mockPreparedStatement.getGeneratedKeys()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(true);
        when(mockResultSet.getInt(1)).thenReturn(1);

        // Test saving a medical record
        int id = dbManager.saveMedicalRecord(record, victim);

        // Verify that prepared statement was executed
        verify(mockPreparedStatement).executeUpdate();

        // Verify that the ID was returned
        assertEquals(1, id);
    }

    @Test
    public void testSaveInquiry() throws SQLException {
        // Create an inquiry to save
        Inquirer inquirer = new Inquirer("John", "Doe", "Friend");
        DisasterVictim victim = new DisasterVictim(1, "Jane", "Smith");
        Location location = new Location("Shelter", "123 Main St");

        // Set up mock to return generated key
        when(mockPreparedStatement.getGeneratedKeys()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(true);
        when(mockResultSet.getInt(1)).thenReturn(1);

        // Test saving an inquiry
        int id = dbManager.saveInquiry(inquirer, victim, location, "Looking for family member");

        // Verify that prepared statement was executed
        verify(mockPreparedStatement).executeUpdate();

        // Verify that the ID was returned
        assertEquals(1, id);
    }

    @Test
    public void testUpdateVictim() throws SQLException {
        // Create a victim to update
        DisasterVictim victim = new DisasterVictim(1, "John", "Doe");
        victim.setDateOfBirth(LocalDate.of(1990, 1, 1));
        victim.setGender("Man");
        victim.setComments("Updated comments");
        victim.setPhoneNumber("555-9876");

        // Test updating a victim
        boolean success = dbManager.updateVictim(victim);

        // Verify that prepared statement was executed
        verify(mockPreparedStatement).executeUpdate();

        // Verify that the update was successful
        assertTrue(success);
    }

    @Test
    public void testUpdateLocation() throws SQLException {
        // Create a location to update
        Location location = new Location("Updated Shelter", "456 New St");

        // Test updating a location
        boolean success = dbManager.updateLocation(location);

        // Verify that prepared statement was executed
        verify(mockPreparedStatement).executeUpdate();

        // Verify that the update was successful
        assertTrue(success);
    }

    @Test
    public void testUpdateSupply() throws SQLException {
        // Create a supply to update
        Supply supply = new Blanket(1, "updated blanket", 10);

        // Test updating a supply
        boolean success = dbManager.updateSupply(supply);

        // Verify that prepared statement was executed
        verify(mockPreparedStatement).executeUpdate();

        // Verify that the update was successful
        assertTrue(success);
    }

    @Test
    public void testHandleSQLException() {
        // Create a SQL exception
        SQLException exception = new SQLException("Test exception");

        // Test handling a SQL exception
        Exception result = assertThrows(RuntimeException.class, () -> {
            dbManager.handleSQLException(exception);
        });

        // Verify that the exception was wrapped properly
        assertTrue(result.getMessage().contains("SQL error"));
        assertTrue(result.getCause() instanceof SQLException);
    }
}
