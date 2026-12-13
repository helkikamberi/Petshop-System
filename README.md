# Pawfect Match: Pet Shop System

Team: The Pawfect Four (Arlena, Ergisa, Helki, Elvi)

## What the program does
Pawfect Match is a console pet shop. It matches each visitor with a pet
that fits their home space and budget. The shop assistant can complete an
adoption with a certificate, book grooming or vet check-ups, and see how
much the shop earned.

## How to run
You need Java 17 or newer.

```
git clone https://github.com/helkikamberi/Petshop-System.git
cd Petshop-System
javac -d out src/petshop/*.java
java -cp out petshop.PetShopConsole
```

## Menu
```
1. Meet the pets: list all available pets
2. Find my pawfect match: enter home space and budget
3. Adopt a pet: check the budget and show the certificate
4. Book a service: grooming or vet checkup
5. Shop report: adoptions and income
0. Quit
```

## Class diagram
```mermaid
classDiagram
    class PetShop
    class Pet
    class Adopter
    class Adoption
    class Service {
        <<abstract>>
        +price() double
        +describe() String
    }
    class Grooming
    class VetCheckup
    class Species {
        <<enumeration>>
        DOG
        CAT
        RABBIT
        PARROT
    }
    PetShop o-- Pet
    PetShop o-- Adoption
    PetShop o-- Service
    Adoption --> Pet
    Adoption --> Adopter
    Service --> Pet
    Pet --> Species
    Service <|-- Grooming
    Service <|-- VetCheckup
```

## How we used AI tools
We used Claude to help us understand the sprint requirements, to learn Git
and VS Code, and to get help with some of our classes. We tested the code
ourselves and each member can explain all the classes.
        
