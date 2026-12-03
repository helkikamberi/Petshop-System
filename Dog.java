package petshop;

public class Dog extends Pet {
    public Dog(String name, int age, double basePrice, Breed breed) {
        super(name, age, basePrice, breed);
    }

    @Override
    public double finalPrice() {
        return getBasePrice() + 50.0; // vaccination + license fee
    }
}
