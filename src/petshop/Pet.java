package petshop;

public abstract class Pet {
    private final String name;
    private final int age;
    private final double basePrice;
    private final Breed breed;
    private Status status;

    protected Pet(String name, int age, double basePrice, Breed breed) {
        this.name = name;
        this.age = age;
        this.basePrice = basePrice;
        this.breed = breed;
        this.status = Status.AVAILABLE;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public Breed getBreed() {
        return breed;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    // Each subclass adds its own fees.
    public abstract double finalPrice();

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + name + " (" + breed.getName()
                + ", " + age + " yrs, " + status.getLabel() + ", " + finalPrice() + ")";
    }
}
