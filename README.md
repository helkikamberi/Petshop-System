# Pawfect Match: Pet Shop System

Team: The Pawfect Four (Arlena, Ergisa, Helki, Elvi)

## What the program does

Pawfect Match is a console pet shop for puppies, kittens, rabbits and parrots.
It matches each visitor with a pet that fits their home space and budget.
The shop assistant can complete an adoption with a certificate, book grooming
or vet check-ups for the pets, and see how much the shop has earned.

## How to run

You need Java 17 or newer.

```
git clone https://github.com/helkikamberi/Petshop-System.git
cd Petshop-System
javac -encoding UTF-8 -d out src/petshop/*.java
java -cp out petshop.PetShopConsole
```

Or, on Mac, Linux or Git Bash on Windows, compile and run with a coloured
console in one step: `./run.sh`

In Eclipse: import the project, make sure the text file encoding is UTF-8
(so the emojis show), then run `PetShopConsole` as a Java Application.

Some sample pets are created when the program starts, so there is something
to see straight away.

## Menu

```
1. Meet the pets: list all available pets
2. Find my pawfect match: enter home space and budget
3. Adopt a pet: check the budget and show the certificate
4. Book a service: grooming or vet checkup
5. Shop report: adoptions and income
0. Quit
```

Wrong input (a letter where a number belongs, or an option that does not
exist) prints a message instead of crashing.

## Matching rule

A pet fits a visitor when:

- the visitor's home space is at least the space the species needs, and
- the pet's price plus one month of its care cost is within the visitor's budget.

Matches are shown cheapest first.

## Classes

| Class        | Responsibility |
|--------------|----------------|
| `PetShop`    | Keeps the pets, adoptions and booked services, finds matches, decides whether an adoption can go ahead, and adds up the income |
| `Pet`        | Keeps a pet's id, name, age, species, price and adopted status, and refuses invalid values |
| `Adopter`    | Keeps a visitor's name, home space and budget, and answers whether they have space and can afford a pet |
| `Adoption`   | Records which pet went home with which adopter and for what price, and builds the certificate text |
| `Service`    | Abstract class for a service booked for one pet; each subclass works out its own price |
| `Grooming`   | Price depends on the pet's species and optional extras: a bubble bath and a nail trim |
| `VetCheckup` | Price depends on the pet's age and on whether a vaccination is included |
| `Species`    | Enum of the kinds of pets; each constant carries an emoji, a label, a daily care cost and the space needed |
| `PetShopConsole` | The only class that reads input and prints; it contains `main` |

## Design decisions

- **Encapsulation:** every field is `private`, and `final` where it never changes.
  Constructors throw `IllegalArgumentException` on invalid values, so no object
  can exist in a broken state.
- **Inheritance and polymorphism:** `Service` is abstract with two subclasses,
  `Grooming` and `VetCheckup`. Each overrides `price()` and `describe()`, and the
  shop report loops over a `List<Service>` without any `instanceof`.
- **Ownership:** `PetShop` is the only class that adds to its lists, and its
  getters return copies, never the real lists.
- **Equality:** `Pet` overrides `equals` and `hashCode`, using its id.
- **Enum:** each `Species` constant carries values, and `getMonthlyCareCost()`
  lives in the enum because the species knows its own care cost.
- **Model and user interface:** the model classes contain no `System.out`.
  `Adoption.certificate()` returns a `String` and the console prints it.

## Class diagram

```mermaid
classDiagram
    direction TB

    class PetShop {
        -List~Pet~ pets
        -List~Adoption~ adoptions
        -List~Service~ services
        +addPet(pet)
        +findPetById(id) Pet
        +getAvailablePets() List~Pet~
        +findMatches(adopter) List~Pet~
        +adopt(petId, adopter) Adoption
        +bookService(service)
        +getAdoptions() List~Adoption~
        +getServices() List~Service~
        +adoptionIncome() double
        +serviceIncome() double
        +totalIncome() double
    }

    class Pet {
        -String id
        -String name
        -Species species
        -int age
        -double price
        -boolean adopted
        +setAge(age)
        +setPrice(price)
        +markAdopted()
        +equals(o) boolean
        +hashCode() int
        +toString() String
    }

    class Adopter {
        -String name
        -int homeSpace
        -double budget
        +hasSpaceFor(species) boolean
        +canAfford(amount) boolean
    }

    class Adoption {
        -Pet pet
        -Adopter adopter
        -double price
        +certificate() String
    }

    class Service {
        <<abstract>>
        -Pet pet
        +price() double
        +describe() String
    }

    class Grooming {
        -boolean bubbleBath
        -boolean nailTrim
        +price() double
        +describe() String
    }

    class VetCheckup {
        -boolean vaccination
        +price() double
        +describe() String
    }

    class Species {
        <<enumeration>>
        DOG
        CAT
        RABBIT
        PARROT
        -String emoji
        -String label
        -double dailyCareCost
        -int spaceNeeded
        +getMonthlyCareCost() double
    }

    class PetShopConsole {
        -PetShop shop
        +main(args)
    }

    PetShop "1" *-- "*" Pet : keeps
    PetShop "1" *-- "*" Adoption : records
    PetShop "1" *-- "*" Service : books
    Adoption "*" --> "1" Pet : of
    Adoption "*" --> "1" Adopter : by
    Service "*" --> "1" Pet : for
    Pet "*" --> "1" Species : is a
    Adopter ..> Species : checks space for
    Service <|-- Grooming
    Service <|-- VetCheckup
    PetShopConsole ..> PetShop : uses
```

## Who built what

| Member | Part |
|--------|------|
| Ergisa | `Species`, `Adopter`, menu action 1 (meet the pets) |
| Arlena | `Pet`, `Adoption`, menu action 3 (adopt a pet) |
| Helki  | `Service`, `Grooming`, `VetCheckup`, menu action 4 (book a service) |
| Elvi   | `PetShop`, menu actions 2 and 5 (find a match, shop report) |

## How we used AI tools

We used Claude to help us understand the sprint requirements, to learn Git
and VS Code, and to help write and test the classes. We read the code, ran
the program, tested wrong inputs, and each member can explain all the classes.

## Sprint 2

Adoptions and bookings get real dates, pets grow older over time, and staff
use a window instead of the console.
