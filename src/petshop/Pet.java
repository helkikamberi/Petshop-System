package petshop;

public class Pet {
    private final String id;
    private final String name;
    private final Species species;
    private int age;
    private double price;
    private boolean adopted;

    public Pet(String id, String name, int age, Species species, double price) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Pet id cannot be empty");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Pet name cannot be empty");
        }
        if (species == null) {
            throw new IllegalArgumentException("Pet species cannot be null");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.species = species;
        setAge(age);
        setPrice(price);
        this.adopted = false;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Species getSpecies() { return species; }
    public int getAge() { return age; }
    public double getPrice() { return price; }
    public boolean isAdopted() { return adopted; }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        this.age = age;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    public void markAdopted() {
        if (adopted) {
            throw new IllegalStateException(name + " is already adopted");
        }
        this.adopted = true;
    }

    // Two pets are the same pet if they have the same id.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pet other = (Pet) o;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    // Text only; the console prints it.
    @Override
    public String toString() {
        return species.getEmoji() + " " + name + " (" + id + "), "
                + species.getLabel() + ", age " + age + ", price " + price;
    }
}