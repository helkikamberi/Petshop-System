package petshop;

public class Cat extends Pet {
    public Cat(String name, int age, double basePrice, Breed breed) {
        super(name, age, basePrice, breed);
    }

    @Override
    public double finalPrice() {
        return getBasePrice() + 25.0; // vaccination fee
    }
}
