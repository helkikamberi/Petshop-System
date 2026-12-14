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
}
