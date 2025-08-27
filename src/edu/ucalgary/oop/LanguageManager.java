package edu.ucalgary.oop;

import java.io.File;
import java.io.IOException;
import java.util.*;
import javax.xml.parsers.*;

import org.w3c.dom.*;
import org.xml.sax.SAXException;

/**
 * Manages language translations for the application.
 */
public class LanguageManager {

    private String languageCode;
    private String countryCode;
    private final String directoryPath;
    private Locale locale;
    private Map<String, String> translations;

    // Constructor
    public LanguageManager(String languageCode, String countryCode, String directoryPath) {
        this.languageCode = languageCode;
        this.countryCode = countryCode;
        this.directoryPath = directoryPath;
        this.locale = new Locale(languageCode, countryCode);
        this.translations = new HashMap<>();
    }

    // Basic getters
    public String getLanguageCode() {
        return languageCode;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public Locale getLocale() {
        return locale;
    }

    // Load translations from XML file
    public void loadTranslations() {
        translations.clear();
        String filename = directoryPath + File.separator + languageCode + "-" + countryCode + ".xml";
        File file = new File(filename);

        if (!file.exists()) {
            throw new RuntimeException("Language file not found: " + filename);
        }

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);

            NodeList translationNodes = doc.getElementsByTagName("translation");
            for (int i = 0; i < translationNodes.getLength(); i++) {
                Node translationNode = translationNodes.item(i);
                if (translationNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element translationElement = (Element) translationNode;
                    String key = translationElement.getElementsByTagName("key").item(0).getTextContent();
                    String value = translationElement.getElementsByTagName("value").item(0).getTextContent();
                    translations.put(key, value);
                }
            }

        } catch (ParserConfigurationException | SAXException | IOException e) {
            throw new RuntimeException("Failed to parse language file: " + e.getMessage(), e);
        }
    }

    // Get translation for key
    public String getTranslation(String key) {
        return translations.getOrDefault(key, key);
    }

    // Get formatted translation
    public String getFormattedTranslation(String key, Object... args) {
        String template = translations.getOrDefault(key, key);
        return String.format(template, args);
    }

    // Change language
    public void changeLanguage(String newLanguageCode, String newCountryCode) {
        this.languageCode = newLanguageCode;
        this.countryCode = newCountryCode;
        this.locale = new Locale(newLanguageCode, newCountryCode);
        loadTranslations();
    }

    // Get supported languages
    public String[] getSupportedLanguages() {
        File directory = new File(directoryPath);
        File[] files = directory.listFiles((dir, name) -> name.endsWith(".xml"));

        if (files == null) {
            return new String[0];
        }

        List<String> languages = new ArrayList<>();
        for (File file : files) {
            String filename = file.getName();
            String language = filename.replace(".xml", "");
            languages.add(language);
        }

        return languages.toArray(new String[0]);
    }

    // Validate language code (two lowercase letters)
    public boolean validateLanguageCode(String code) {
        return code != null && code.matches("^[a-z]{2}$");
    }

    // Validate country code (two uppercase letters)
    public boolean validateCountryCode(String code) {
        return code != null && code.matches("^[A-Z]{2}$");
    }
}
