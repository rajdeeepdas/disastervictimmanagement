package edu.ucalgary.oop;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Command-line user interface for the disaster management system.
 */
public class UserInterface {

    private final DatabaseManager dbManager;
    private final LanguageManager langManager;
    private final Scanner scanner = new Scanner(System.in);

    // Constructor
    public UserInterface(DatabaseManager dbManager, LanguageManager langManager) {
        this.dbManager = dbManager;
        this.langManager = langManager;
    }

    // Getters for test access
    public DatabaseManager getDbManager() {
        return dbManager;
    }

    public LanguageManager getLangManager() {
        return langManager;
    }

    // Main loop
    public void mainLoop() {
        List<DisasterVictim> victims = new java.util.ArrayList<>();
        List<Location> locations = new java.util.ArrayList<>();
        List<Supply> supplies = new java.util.ArrayList<>();

        dbManager.loadData(victims, locations, supplies);

        int choice;
        do {
            displayMenu();
            choice = getUserIntegerInput(langManager.getTranslation("prompt_select_option"), 0, 9);
            handleUserChoice(choice, victims, locations, supplies);
        } while (choice != 0);
    }

    public void displayMenu() {
        System.out.println(langManager.getTranslation("menu_title"));
        System.out.println("1. " + langManager.getTranslation("menu_option_1 :Manage Victims")); // Manage Victims
        System.out.println("2. " + langManager.getTranslation("menu_option_2:Manage Locations")); // Manage Locations
        System.out.println("3. " + langManager.getTranslation("menu_option_3:Manage Supplies")); // Manage Supplies
        System.out.println("4. " + langManager.getTranslation("menu_option_4:Log Inquiry")); // Log Inquiry
        System.out.println("5. " + langManager.getTranslation("menu_option_5:Change Language")); // Change Language
        System.out.println("0. " + langManager.getTranslation("menu_exit:Exit"));     // Exit
    }

    public void handleUserChoice(int choice, List<DisasterVictim> victims, List<Location> locations, List<Supply> supplies) {
        switch (choice) {
            case 1 -> {
                displayVictims(victims);
                addVictim(victims);
            }
            case 2 -> {
                displayLocations(locations);
                addLocation(locations);
            }
            case 3 -> {
                displaySupplies(supplies);
                addSupply(supplies);
                allocateSupply(victims, locations, supplies);
            }
            case 4 -> logInquiry(victims, locations);
            case 5 -> changeLanguage();
            case 0 -> System.out.println(langManager.getTranslation("exit_message"));
            default -> System.out.println(langManager.getTranslation("error_invalid_choice"));
        }
    }

    public void addVictim(List<DisasterVictim> victims) {
        String firstName = getUserInput("prompt_first_name");
        String lastName = getUserInput("prompt_last_name");
        LocalDate dob = getUserDateInput("prompt_dob");
        String gender = getUserInput("prompt_gender");
        String phone = getUserInput("prompt_phone");
        String comments = getUserInput("prompt_comments");

        DisasterVictim victim = new DisasterVictim(victims.size() + 1, firstName, lastName);
        victim.setDateOfBirth(dob);
        victim.setGender(gender);
        victim.setPhoneNumber(phone);
        victim.setComments(comments);

        victims.add(victim);
    }

    public void displayVictims(List<DisasterVictim> victims) {
        System.out.println(langManager.getTranslation("display_victims"));
        for (DisasterVictim v : victims) {
            System.out.println(v);
        }
    }

    public void addLocation(List<Location> locations) {
        String name = getUserInput("prompt_location_name");
        String address = getUserInput("prompt_location_address");
        locations.add(new Location(name, address));
    }

    public void displayLocations(List<Location> locations) {
        System.out.println(langManager.getTranslation("display_locations"));
        for (Location l : locations) {
            System.out.println(l);
        }
    }

    public void addSupply(List<Supply> supplies) {
        int choice = getUserIntegerInput("prompt_supply_type", 1, 4);
        switch (choice) {
            case 1 -> addPersonalBelonging(supplies);
            case 2 -> addCot(supplies);
            case 3 -> addWater(supplies);
            case 4 -> supplies.add(new Blanket(supplies.size() + 1, "blanket", getUserIntegerInput("prompt_quantity", 1, Integer.MAX_VALUE)));
        }
    }

    public void addPersonalBelonging(List<Supply> supplies) {
        String type = getUserInput("prompt_type");
        int quantity = getUserIntegerInput("prompt_quantity", 1, Integer.MAX_VALUE);
        String description = getUserInput("prompt_description");
        String comments = getUserInput("prompt_comments");

        supplies.add(new PersonalBelonging(supplies.size() + 1, type, quantity, description));
    }

    public void addCot(List<Supply> supplies) {
        String type = getUserInput("prompt_type");
        int quantity = getUserIntegerInput("prompt_quantity", 1, Integer.MAX_VALUE);
        String room = getUserInput("prompt_room_number");
        String grid = getUserInput("prompt_grid_location");
        String comments = getUserInput("prompt_comments");

        supplies.add(new Cot(supplies.size() + 1, type, quantity, room, grid));
    }

    public void addWater(List<Supply> supplies) {
        String type = getUserInput("prompt_type");
        int quantity = getUserIntegerInput("prompt_quantity", 1, Integer.MAX_VALUE);
        String date = getUserInput("prompt_allocation_date");
        String comments = getUserInput("prompt_comments");

        supplies.add(new Water(supplies.size() + 1, type, quantity, date));
    }

    public void displaySupplies(List<Supply> supplies) {
        System.out.println(langManager.getTranslation("display_supplies"));
        for (Supply s : supplies) {
            System.out.println(s);
        }
    }

    public void allocateSupply(List<DisasterVictim> victims, List<Location> locations, List<Supply> supplies) {
        int supplyIndex = getUserIntegerInput("prompt_supply_index", 1, supplies.size()) - 1;
        Supply supply = supplies.get(supplyIndex);

        int allocationChoice = getUserIntegerInput("prompt_allocate_to", 1, 2);
        if (allocationChoice == 1) {
            int victimIndex = getUserIntegerInput("prompt_victim_index", 1, victims.size()) - 1;
            supply.allocateToPerson(victims.get(victimIndex));
        } else {
            int locationIndex = getUserIntegerInput("prompt_location_index", 1, locations.size()) - 1;
            supply.allocateToLocation(locations.get(locationIndex));
        }
    }

    public void logInquiry(List<DisasterVictim> victims, List<Location> locations) {
        String firstName = getUserInput("prompt_first_name");
        String lastName = getUserInput("prompt_last_name");
        String relationship = getUserInput("prompt_relationship");
        int victimIndex = getUserIntegerInput("prompt_victim_index", 1, victims.size()) - 1;
        int locationIndex = getUserIntegerInput("prompt_location_index", 1, locations.size()) - 1;
        String info = getUserInput("prompt_info");

        Inquirer inquirer = new Inquirer(firstName, lastName, relationship);
        ReliefService.logInquiry(inquirer, victims.get(victimIndex), locations.get(locationIndex), info);
    }

    public void changeLanguage() {
        String[] languages = langManager.getSupportedLanguages();
        for (int i = 0; i < languages.length; i++) {
            System.out.println((i + 1) + ". " + languages[i]);
        }
        int choice = getUserIntegerInput("prompt_select_language", 1, languages.length);
        String[] parts = languages[choice - 1].split("-");
        langManager.changeLanguage(parts[0], parts[1]);
    }

    public String getUserInput(String prompt) {
        System.out.println(langManager.getTranslation(prompt));
        return scanner.nextLine().trim();
    }

    public int getUserIntegerInput(String prompt, int min, int max) {
        while (true) {
            System.out.println(langManager.getTranslation(prompt));
            try {
                int input = Integer.parseInt(scanner.nextLine().trim());
                if (input >= min && input <= max) return input;
                System.out.println(langManager.getTranslation("error_invalid_number"));
            } catch (NumberFormatException e) {
                System.out.println(langManager.getTranslation("error_invalid_number"));
            }
        }
    }

    public LocalDate getUserDateInput(String prompt) {
        while (true) {
            System.out.println(langManager.getTranslation(prompt));
            try {
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println(langManager.getTranslation("error_invalid_date"));
            }
        }
    }
}
