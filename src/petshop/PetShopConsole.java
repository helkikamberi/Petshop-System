package petshop;

import java.util.List;
import java.util.Scanner;

/**
 * The only class that reads input and prints.
 * All the rules live in the model classes; this class asks and reports.
 */
public class PetShopConsole {

    private final PetShop shop = new PetShop();
    private final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        new PetShopConsole().run();
    }

    private void run() {
        addSampleData();
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> meetThePets();
                case 2 -> findMatch();
                case 3 -> adoptPet();
                case 4 -> bookService();
                case 5 -> shopReport();
                case 0 -> running = false;
                default -> System.out.println("That option does not exist. Choose 0 to 5.");
            }
        }
        System.out.println("Goodbye!");
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== Pawfect Match ===");
        System.out.println("1. Meet the pets");
        System.out.println("2. Find my pawfect match");
        System.out.println("3. Adopt a pet");
        System.out.println("4. Book a service");
        System.out.println("5. Shop report");
        System.out.println("0. Quit");
    }

    private void addSampleData() {
        shop.addPet(new Pet("D1", "Max", 2, Species.DOG, 120));
        shop.addPet(new Pet("D2", "Luna", 1, Species.DOG, 150));
        shop.addPet(new Pet("C1", "Mimi", 3, Species.CAT, 80));
        shop.addPet(new Pet("C2", "Tom", 1, Species.CAT, 95));
        shop.addPet(new Pet("R1", "Snowy", 1, Species.RABBIT, 40));
        shop.addPet(new Pet("P1", "Kiwi", 4, Species.PARROT, 110));
    }

    // ---------- safe input helpers ----------

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please type a whole number.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please type a number.");
            }
        }
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    private boolean readYesNo(String prompt) {
        while (true) {
            String answer = readText(prompt + " (y/n): ").toLowerCase();
            if (answer.equals("y") || answer.equals("yes")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no")) {
                return false;
            }
            System.out.println("Please type y or n.");
        }
    }

    private String money(double amount) {
        return String.format("%.2f", amount);
    }

    // ---------- option 1: meet the pets ----------

    private void meetThePets() {
        List<Pet> available = shop.getAvailablePets();
        if (available.isEmpty()) {
            System.out.println("No pets are available right now.");
            return;
        }
        System.out.println("--- Available pets ---");
        for (Pet pet : available) {
            System.out.println(pet);
        }
    }

    // ---------- option 2: find my pawfect match ----------

    private void findMatch() {
        String name = readText("Your name: ");
        int space = readInt("Your home space (1 = small, 3 = big): ");
        double budget = readDouble("Your budget: ");
        try {
            Adopter adopter = new Adopter(name, space, budget);
            List<Pet> matches = shop.findMatches(adopter);
            if (matches.isEmpty()) {
                System.out.println("No pet fits " + adopter.getName()
                        + " right now. Try a bigger budget or more space.");
                return;
            }
            System.out.println("--- Pawfect matches for " + adopter.getName() + " (cheapest first) ---");
            for (Pet pet : matches) {
                double firstMonth = pet.getPrice() + pet.getSpecies().getMonthlyCareCost();
                System.out.println(pet + "  | first month: " + money(firstMonth));
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Could not search: " + e.getMessage());
        }
    }

    // ---------- option 3: adopt a pet ----------

    private void adoptPet() {
        meetThePets();
        if (shop.getAvailablePets().isEmpty()) {
            return;
        }
        String petId = readText("Id of the pet to adopt: ");
        String name = readText("Your name: ");
        int space = readInt("Your home space: ");
        double budget = readDouble("Your budget: ");
        try {
            Adopter adopter = new Adopter(name, space, budget);
            Adoption adoption = shop.adopt(petId, adopter);
            System.out.println();
            System.out.println(adoption.certificate());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Could not adopt: " + e.getMessage());
        }
    }

    // ---------- option 4: book a service ----------

    private void bookService() {
        List<Pet> pets = shop.getAvailablePets();
        if (pets.isEmpty()) {
            System.out.println("No pets are available right now.");
            return;
        }
        meetThePets();
        String petId = readText("Id of the pet: ");
        try {
            Pet pet = shop.findPetById(petId);
            System.out.println("1. Grooming");
            System.out.println("2. Vet checkup");
            int kind = readInt("Choose a service: ");
            Service service;
            if (kind == 1) {
                boolean bubbleBath = readYesNo("Add a bubble bath?");
                boolean nailTrim = readYesNo("Add a nail trim?");
                service = new Grooming(pet, bubbleBath, nailTrim);
            } else if (kind == 2) {
                boolean vaccination = readYesNo("Include a vaccination?");
                service = new VetCheckup(pet, vaccination);
            } else {
                System.out.println("That service does not exist. Choose 1 or 2.");
                return;
            }
            shop.bookService(service);
            System.out.println("Booked: " + service.describe());
            System.out.println("Price: " + money(service.price()));
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Could not book: " + e.getMessage());
        }
    }

    // ---------- option 5: shop report ----------

    private void shopReport() {
        System.out.println("=== Shop report ===");

        List<Adoption> adoptions = shop.getAdoptions();
        System.out.println("Adoptions: " + adoptions.size());
        for (Adoption adoption : adoptions) {
            System.out.println("  " + adoption.getPet().getName() + " -> "
                    + adoption.getAdopter().getName() + "  " + money(adoption.getPrice()));
        }

        List<Service> services = shop.getServices();
        System.out.println("Services booked: " + services.size());
        for (Service service : services) {
            System.out.println("  " + service.describe() + "  " + money(service.price()));
        }

        System.out.println("Income from pets:     " + money(shop.adoptionIncome()));
        System.out.println("Income from services: " + money(shop.serviceIncome()));
        System.out.println("Total income:         " + money(shop.totalIncome()));
    }
}
