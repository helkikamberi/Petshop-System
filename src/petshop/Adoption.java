package petshop;

public class Adoption {
    private final Pet pet;
    private final Adopter adopter;
    private final double price;

    public Adoption(Pet pet, Adopter adopter) {
        if (pet == null) {
            throw new IllegalArgumentException("Pet cannot be null");
        }
        if (adopter == null) {
            throw new IllegalArgumentException("Adopter cannot be null");
        }
        this.pet = pet;
        this.adopter = adopter;
        this.price = pet.getPrice(); // the price at the moment of adoption
    }

    public Pet getPet() { return pet; }
    public Adopter getAdopter() { return adopter; }
    public double getPrice() { return price; }

    // Builds the text only; the console prints it.
    public String certificate() {
        return "==============================\n"
             + "      ADOPTION CERTIFICATE\n"
             + "==============================\n"
             + "Pet:     " + pet.getSpecies().getEmoji() + " " + pet.getName()
             + " (" + pet.getSpecies().getLabel() + ", age " + pet.getAge() + ")\n"
             + "Adopter: " + adopter.getName() + "\n"
             + "Price: " + String.format("%.2f", price) + "\n"
             + "Congratulations on your new family member!\n"
             + "==============================";
    }
}
