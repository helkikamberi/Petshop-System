package petshop;

public abstract class Service {
    private final Pet pet;

    protected Service(Pet pet) {
        if (pet == null) {
            throw new IllegalArgumentException("A service needs a pet.");
        }
        this.pet = pet;
    }

    public Pet getPet() {
        return pet;
    }

    // Each kind of service works out its own price.
    public abstract double price();

    // Each kind of service describes itself in one line.
    public abstract String describe();
}
