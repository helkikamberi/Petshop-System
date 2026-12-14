package petshop;

public class Adopter {
    private final String name;
    private final int homeSpace;
    private final double budget;

    public Adopter(String name, int homeSpace, double budget) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Adopter name cannot be empty");
        }
        if (homeSpace < 1) {
            throw new IllegalArgumentException("Home space must be at least 1");
        }
        if (budget < 0) {
            throw new IllegalArgumentException("Budget cannot be negative");
        }
        this.name = name.trim();
        this.homeSpace = homeSpace;
        this.budget = budget;
    }

    public String getName() { return name; }
    public int getHomeSpace() { return homeSpace; }
    public double getBudget() { return budget; }

    // The adopter knows its own space, so it answers this question itself.
    public boolean hasSpaceFor(Species species) {
        return homeSpace >= species.getSpaceNeeded();
    }

    public boolean canAfford(double amount) {
        return amount <= budget;
    }

    // Text only; the console prints it.
    @Override
    public String toString() {
        return name + " (home space " + homeSpace
                + ", budget " + String.format("%.2f", budget) + ")";
    }
}
