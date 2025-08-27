package edu.ucalgary.oop;

public class Main {

    public static void main(String[] args) {
        String languageCode = "en-CA"; // default
        if (args.length > 0 && args[0].matches("[a-z]{2}-[A-Z]{2}")) {
            languageCode = args[0];
        } else {
            System.out.println("No valid language argument provided. Defaulting to 'en-CA'.");
        }

        try {
            DatabaseManager dbManager = new DatabaseManager("jdbc:postgresql://localhost:5432/ensf380project");
            dbManager.connect();

            String[] languageParts = languageCode.split("-");
            String language = languageParts[0];
            String country = languageParts[1];
            String directoryPath = "C:/Users/Rizam Goyal/OneDrive - University of Calgary/Desktop/30184852/data";

            LanguageManager langManager = new LanguageManager(language, country, directoryPath);

            UserInterface ui = new UserInterface(dbManager, langManager);
            ui.mainLoop();

            dbManager.disconnect();

        } catch (Exception e) {
            System.err.println("Critical error during application startup: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
