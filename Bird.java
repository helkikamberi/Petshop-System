package petshop;

public class Bird extends Pet {
    public Bird(String name, int age, double basePrice, Breed breed) {
        super(name, age, basePrice, breed);
    }

    @Override
    public double finalPrice() {
        return getBasePrice() + 40.0; // cage price
    }
}
