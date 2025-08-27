package edu.ucalgary.oop;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Locale;

/**
 * Test class for LanguageManager
 */
public class LanguageManagerTest {

    private LanguageManager langManager;
    private static final String LANGUAGE_CODE = "en";
    private static final String COUNTRY_CODE = "CA";

    @TempDir
    Path tempDir;

    @BeforeEach
    public void setUp() throws IOException {
        // Create a test XML file
        File xmlFile = tempDir.resolve(LANGUAGE_CODE + "-" + COUNTRY_CODE + ".xml").toFile();
        FileWriter writer = new FileWriter(xmlFile);
        writer.write("<translation>\n");
        writer.write("  <key>test_key</key>\n");
        writer.write("  <value>Test Value</value>\n");
        writer.write("</translation>\n");
        writer.write("<translation>\n");
        writer.write("  <key>another_key</key>\n");
        writer.write("  <value>Another Value</value>\n");
        writer.write("</translation>\n");
        writer.close();

        // Create a language manager for testing
        langManager = new LanguageManager(LANGUAGE_CODE, COUNTRY_CODE, tempDir.toString());
    }

    @Test
    public void testConstructorAndGetters() {
        // Test the constructor and basic getters
        assertEquals(LANGUAGE_CODE, langManager.getLanguageCode());
        assertEquals(COUNTRY_CODE, langManager.getCountryCode());
        assertEquals(new Locale(LANGUAGE_CODE, COUNTRY_CODE), langManager.getLocale());
    }

    @Test
    public void testLoadTranslations() {
        // Test loading translations
        langManager.loadTranslations();

        // Verify translations were loaded
        assertEquals("Test Value", langManager.getTranslation("test_key"));
        assertEquals("Another Value", langManager.getTranslation("another_key"));
    }

    @Test
    public void testGetTranslation() {
        // Load translations
        langManager.loadTranslations();

        // Test getting a translation
        assertEquals("Test Value", langManager.getTranslation("test_key"));

        // Test getting a non-existent translation
        assertEquals("unknown_key", langManager.getTranslation("unknown_key"));
    }

    @Test
    public void testGetFormattedTranslation() {
        // Load translations
        langManager.loadTranslations();

        // Add a formatted translation
        File xmlFile = tempDir.resolve(LANGUAGE_CODE + "-" + COUNTRY_CODE + ".xml").toFile();
        try (FileWriter writer = new FileWriter(xmlFile, true)) {
            writer.write("<translation>\n");
            writer.write("  <key>formatted_key</key>\n");
            writer.write("  <value>Hello, %s!</value>\n");
            writer.write("</translation>\n");
        } catch (IOException e) {
            fail("Failed to add formatted translation: " + e.getMessage());
        }

        // Reload translations
        langManager.loadTranslations();

        // Test getting a formatted translation
        assertEquals("Hello, World!", langManager.getFormattedTranslation("formatted_key", "World"));
    }

    @Test
    public void testGetTranslationWithMissingKey() {
        // Load translations
        langManager.loadTranslations();

        // Test getting a translation for a missing key
        String result = langManager.getTranslation("missing_key");

        // Should return the key itself
        assertEquals("missing_key", result);
    }

    @Test
    public void testGetFormattedTranslationWithMissingKey() {
        // Load translations
        langManager.loadTranslations();

        // Test getting a formatted translation for a missing key
        String result = langManager.getFormattedTranslation("missing_key", "World");

        // Should return the key itself
        assertEquals("missing_key", result);
    }

    @Test
    public void testChangeLanguage() throws IOException {
        // Create a test XML file for a different language
        File xmlFile = tempDir.resolve("fr-FR.xml").toFile();
        FileWriter writer = new FileWriter(xmlFile);
        writer.write("<translation>\n");
        writer.write("  <key>test_key</key>\n");
        writer.write("  <value>Valeur de Test</value>\n");
        writer.write("</translation>\n");
        writer.close();

        // Load initial translations
        langManager.loadTranslations();
        assertEquals("Test Value", langManager.getTranslation("test_key"));

        // Change language
        langManager.changeLanguage("fr", "FR");

        // Verify translations were updated
        assertEquals("Valeur de Test", langManager.getTranslation("test_key"));
    }

    @Test
    public void testChangeLanguageWithInvalidFile() {
        // Load initial translations
        langManager.loadTranslations();

        // Change to a non-existent language
        Exception exception = assertThrows(RuntimeException.class, () -> {
            langManager.changeLanguage("xx", "XX");
        });

        // Verify an exception was thrown
        assertTrue(exception.getMessage().contains("Language file not found"));
    }

    @Test
    public void testInvalidXmlFile() throws IOException {
        // Create an invalid XML file
        File xmlFile = tempDir.resolve("invalid.xml").toFile();
        FileWriter writer = new FileWriter(xmlFile);
        writer.write("This is not XML");
        writer.close();

        // Try to load translations from the invalid file
        LanguageManager invalidManager = new LanguageManager("invalid", "", tempDir.toString());

        // Should throw an exception
        Exception exception = assertThrows(RuntimeException.class, () -> {
            invalidManager.loadTranslations();
        });

        // Verify an exception was thrown
        assertTrue(exception.getMessage().contains("Failed to parse"));
    }

    @Test
    public void testSupportedLanguages() {
        // Create additional test XML files
        try {
            File frFile = tempDir.resolve("fr-FR.xml").toFile();
            frFile.createNewFile();

            File esFile = tempDir.resolve("es-ES.xml").toFile();
            esFile.createNewFile();
        } catch (IOException e) {
            fail("Failed to create language files: " + e.getMessage());
        }

        // Get supported languages
        String[] languages = langManager.getSupportedLanguages();

        // Verify at least the expected languages are supported
        assertTrue(languages.length >= 3); // en-CA, fr-FR, es-ES
        boolean foundEn = false;
        boolean foundFr = false;
        boolean foundEs = false;

        for (String lang : languages) {
            if (lang.equals("en-CA")) foundEn = true;
            if (lang.equals("fr-FR")) foundFr = true;
            if (lang.equals("es-ES")) foundEs = true;
        }

        assertTrue(foundEn);
        assertTrue(foundFr);
        assertTrue(foundEs);
    }

    @Test
    public void testValidateLanguageCode() {
        // Test valid language code
        assertTrue(langManager.validateLanguageCode("en"));
        assertTrue(langManager.validateLanguageCode("fr"));
        assertTrue(langManager.validateLanguageCode("es"));

        // Test invalid language code
        assertFalse(langManager.validateLanguageCode(""));
        assertFalse(langManager.validateLanguageCode("123"));
        assertFalse(langManager.validateLanguageCode("eng"));
    }

    @Test
    public void testValidateCountryCode() {
        // Test valid country code
        assertTrue(langManager.validateCountryCode("CA"));
        assertTrue(langManager.validateCountryCode("US"));
        assertTrue(langManager.validateCountryCode("FR"));

        // Test invalid country code
        assertFalse(langManager.validateCountryCode(""));
        assertFalse(langManager.validateCountryCode("123"));
        assertFalse(langManager.validateCountryCode("USA"));
        assertFalse(langManager.validateCountryCode("ca")); // Should be uppercase
    }
}
