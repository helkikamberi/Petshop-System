package petshop;

public class Dog extends Pet {
    private static final double VACCINATION_FEE = 30.0;
    private static final double LICENSE_FEE = 20.0;

    public Dog(String name, int age, double basePrice, Breed breed) {
        super(name, age, basePrice, breed);
    }

    @Override
    public double finalPrice() {
        return getBasePrice() + getBreed().getExtraPrice() + VACCINATION_FEE + LICENSE_FEE;
    }
}
