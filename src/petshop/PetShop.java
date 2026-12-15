package petshop;

import java.util.ArrayList;
import java.util.List;

public class PetShop {

    private final List<Pet> pets = new ArrayList<>();
    private final List<Adoption> adoptions = new ArrayList<>();
    private final List<Service> services = new ArrayList<>();

    public void addPet(Pet pet) {
        if (pet == null) {
            throw new IllegalArgumentException("Pet cannot be null");
        }
        if (pets.contains(pet)) {
            throw new IllegalArgumentException("A pet with id " + pet.getId() + " already exists");
        }
        pets.add(pet);
    }

    public Pet findPetById(String id) {
        for (Pet pet : pets) {
            if (pet.getId().equals(id)) {
                return pet;
            }
        }
        throw new IllegalArgumentException("No pet with id " + id);
    }

    public List<Pet> getAvailablePets() {
        List<Pet> available = new ArrayList<>();
        for (Pet pet : pets) {
            if (!pet.isAdopted()) {
                available.add(pet);
            }
        }
        return available;
    }

    private double firstMonthCost(Pet pet) {
        return pet.getPrice() + pet.getSpecies().getMonthlyCareCost();
    }

    public List<Pet> findMatches(Adopter adopter) {
        if (adopter == null) {
            throw new IllegalArgumentException("Adopter cannot be null");
        }
        List<Pet> matches = new ArrayList<>();
        for (Pet pet : getAvailablePets()) {
            if (adopter.hasSpaceFor(pet.getSpecies()) && adopter.canAfford(firstMonthCost(pet))) {
                matches.add(pet);
            }
        }
        matches.sort((a, b) -> Double.compare(a.getPrice(), b.getPrice()));
        return matches;
    }

    public Adoption adopt(String petId, Adopter adopter) {
        if (adopter == null) {
            throw new IllegalArgumentException("Adopter cannot be empty.");
        }
        Pet pet = findPetById(petId);
        if (pet.isAdopted()) {
            throw new IllegalStateException(pet.getName() + " is already adopted.");
        }
        if (!adopter.hasSpaceFor(pet.getSpecies())) {
            throw new IllegalStateException(adopter.getName() + " does not have enough space for " + pet.getName());
        }
        if (!adopter.canAfford(firstMonthCost(pet))) {
            throw new IllegalStateException(adopter.getName() + " cannot afford " + pet.getName());
        }
        pet.markAdopted();
        Adoption adoption = new Adoption(pet, adopter);
        adoptions.add(adoption);
        return adoption;
    }

    public void bookService(Service service) {
        if (service == null) {
            throw new IllegalArgumentException("Service cannot be empty.");
        }
        if (!pets.contains(service.getPet())) {
            throw new IllegalArgumentException(service.getPet().getName() + " is not a pet of this shop.");
        }
        services.add(service);
    }

    public List<Adoption> getAdoptions() {
        return List.copyOf(adoptions);
    }

    public List<Service> getServices() {
        return List.copyOf(services);
    }

    public double adoptionIncome() {
        double total = 0;
        for (Adoption adoption : adoptions) {
            total += adoption.getPrice();
        }
        return total;
    }

    public double serviceIncome() {
        double total = 0;
        for (Service service : services) {
            total += service.price();
        }
        return total;
    }

    public double totalIncome() {
        return adoptionIncome() + serviceIncome();
    }
}
