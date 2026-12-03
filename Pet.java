package petshop;

public abstract class Pet {
    private String name;
    private int age;
    private double basePrice;
    private Breed breed;
    private Status status;

    public Pet(String name, int age, double basePrice, Breed breed) {
        this.name = name;
        this.age = age;
        this.basePrice = basePrice;
        this.breed = breed;
        this.status = Status.AVAILABLE;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public double getBasePrice() { return basePrice; }
    public Breed getBreed() { return breed; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public abstract double finalPrice();
}
