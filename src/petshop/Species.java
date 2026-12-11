package petshop;

public class species {/**
 * The kinds of pets the shop sells.
 * Each species carries an emoji, a label, a daily care cost and the
 * space it needs at home.
 */
public enum Species {
    DOG("🐶", "Dog", 4.00, 3),
    CAT("🐱", "Cat", 3.00, 2),
    RABBIT("🐰", "Rabbit", 2.00, 1),
    PARROT("🦜", "Parrot", 2.50, 1);

    private final String emoji;
    private final String label;
    private final double dailyCareCost;
    private final int spaceNeeded;

    Species(String emoji, String label, double dailyCareCost, int spaceNeeded) {
        this.emoji = emoji;
        this.label = label;
        this.dailyCareCost = dailyCareCost;
        this.spaceNeeded = spaceNeeded;
    }

    public String getEmoji() {
        return emoji;
    }

    public String getLabel() {
        return label;
    }

    public double getDailyCareCost() {
        return dailyCareCost;
    }

    /** Cost of caring for this species for 30 days (used by the matching rule). */
    public double getMonthlyCareCost() {
        return dailyCareCost * 30;
    }

    public int getSpaceNeeded() {
        return spaceNeeded;
    }

    @Override
    public String toString() {
        return emoji + " " + label;
    }
}
    
}
