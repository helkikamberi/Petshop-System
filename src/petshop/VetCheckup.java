package petshop;

public class VetCheckup extends Service {
    private static final double YOUNG_FEE = 20.0;   // age 0 to 1
    private static final double ADULT_FEE = 30.0;   // age 2 to 7
    private static final double SENIOR_FEE = 45.0;  // age 8 and over
    private static final double VACCINATION_FEE = 25.0;

    private final boolean vaccination;

    public VetCheckup(Pet pet, boolean vaccination) {
        super(pet);
        this.vaccination = vaccination;
    }

    public boolean includesVaccination() {
        return vaccination;
    }

    // The base price depends on the age of the pet.
    private double basePrice() {
        int age = getPet().getAge();
        if (age <= 1) {
            return YOUNG_FEE;
        } else if (age < 8) {
            return ADULT_FEE;
        }
        return SENIOR_FEE;
    }

    @Override
    public double price() {
        double total = basePrice();
        if (vaccination) {
            total += VACCINATION_FEE;
        }
        return total;
    }

    @Override
    public String describe() {
        String text = "Vet checkup for " + getPet().getName()
                + " (" + getPet().getAge() + " yrs)";
        if (vaccination) {
            text += " + vaccination";
        }
        return text;
    }
}
