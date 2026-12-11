package petshop;

public class Grooming extends Service {
    private static final double BUBBLE_BATH_FEE = 8.0;
    private static final double NAIL_TRIM_FEE = 5.0;

    private final boolean bubbleBath;
    private final boolean nailTrim;

    public Grooming(Pet pet, boolean bubbleBath, boolean nailTrim) {
        super(pet);
        this.bubbleBath = bubbleBath;
        this.nailTrim = nailTrim;
    }

    public boolean hasBubbleBath() {
        return bubbleBath;
    }

    public boolean hasNailTrim() {
        return nailTrim;
    }

    // The base price depends on the species of the pet.
    private double basePrice() {
        return switch (getPet().getSpecies()) {
            case DOG -> 25.0;
            case CAT -> 20.0;
            case RABBIT -> 15.0;
            case PARROT -> 12.0;
        };
    }

    @Override
    public double price() {
        double total = basePrice();
        if (bubbleBath) {
            total += BUBBLE_BATH_FEE;
        }
        if (nailTrim) {
            total += NAIL_TRIM_FEE;
        }
        return total;
    }

    @Override
    public String describe() {
        String text = "Grooming for " + getPet().getName()
                + " (" + getPet().getSpecies().getLabel() + ")";
        if (bubbleBath) {
            text += " + bubble bath";
        }
        if (nailTrim) {
            text += " + nail trim";
        }
        return text;
    }
}
