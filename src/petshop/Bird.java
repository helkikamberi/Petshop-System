package petshop;

public class Bird extends Pet {
    private static final double CAGE_PRICE = 40.0;

    public Bird(String name, int age, double basePrice, Breed breed) {
        super(name, age, basePrice, breed);
    }

    @Override
    public double finalPrice() {
        return getBasePrice() + getBreed().getExtraPrice() + CAGE_PRICE;
    }
}
