# Project card

### 🐾 Pawfect Match: a pet shop that matches every visitor with a pet that fits their home

## Team

Team name: The Pawfect Four

| Name    | GitHub username |
|---------|-----------------|
| Ergisa  | ergisa07        |
| Arlena  | arla777         |
| Helki   | helkikamberi    |
| Elvi    | ezekaj          |

Repository: https://github.com/helkikamberi/Petshop-System

## The idea

What the program does, in two sentences:

Pawfect Match is a pet shop for real cute pets (puppies, kittens, rabbits and parrots) where the program matches each visitor with a pet that fits their home and budget. Staff can complete an adoption with a certificate and book grooming or vet check-ups for the pets.

Who uses it, and what they want to get done:

The shop assistant uses it while helping visitors. They want to see which pets are available, find the best pet for a visitor, complete the adoption, book services, and see how much the shop earned.

## Classes

Eight classes (the console class and main are left out).

| Class        | What it is responsible for, in one sentence |
|--------------|---------------------------------------------|
| `PetShop`    | Keeps the pets, the adoptions and the booked services, finds matches for a visitor, and decides whether an adoption can go ahead |
| `Pet`        | Keeps a pet's name, age, species, price and whether it is adopted, and refuses invalid changes |
| `Adopter`    | Keeps a visitor's name, home space and budget |
| `Adoption`   | Records which pet went home with which adopter and for what price, and builds the text of the adoption certificate (the console prints it) |
| `Service`    | Abstract class for a service booked for one pet, which must work out its own price |
| `Grooming`   | A service whose price depends on the pet's species and on optional extras like a bubble bath |
| `VetCheckup` | A service whose price depends on the pet's age and on whether a vaccination is included |
| `Species`    | Enum for the kinds of pets the shop sells |

## Relationships

- Hierarchy: abstract class `Service` with subclasses `Grooming` and `VetCheckup`.
  The method each subclass does differently: `price()`. Grooming charges by species and extras, a vet checkup charges by age and vaccination. Each also has its own `describe()` text.
- Owns a list: `PetShop` holds a list of `Pet`, a list of `Adoption` and a list of booked `Service`, and is the only class that adds to or removes from them.
- Enum: `Species` with the constants `DOG`, `CAT`, `RABBIT`, `PARROT`, each carrying an emoji, a label, a daily care cost and the space it needs at home.

## Menu

At least four actions:

1. Meet the pets: list all available pets with their emoji, age and price.
2. Find my pawfect match: enter a visitor's home space and budget, and see the pets that fit, cheapest first. A pet fits when its price plus a month of its care cost is within the budget.
3. Adopt a pet: check the budget, create the adoption and show the certificate.
4. Book a service: pick a pet and a grooming or vet service, and see the price.
5. Shop report: show the adoptions so far and the income from pets and from services.

## Sprint 2

What the finished program will do that this version will not, in one sentence:

Adoptions and bookings get real dates, pets grow older over time, and staff use a window instead of the console.

## Who builds what first

| Member                | The part they build first |
|-----------------------|---------------------------|
| Ergisa                | `Species` and `Adopter`, plus menu action 1 (meet the pets) |
| Arlena                | `Pet` and `Adoption`, plus menu action 3 (adopt a pet) |
| Helki                 | `Service`, `Grooming` and `VetCheckup`, plus menu action 4 (book a service) |
| Elvi                  | `PetShop` (the lists, the matching and the adoption rules), plus menu actions 2 and 5 |
