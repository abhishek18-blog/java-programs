# Zoo Management System

A Maven-based JavaFX desktop application backed by MongoDB for managing zoo cage entries, alongside object-oriented domain models for animals, mammals, reptiles, cages, and staff.

## Tech Stack

- **Java 21** (`maven.compiler.release=21`)
- **JavaFX 19.0.2.1** (`javafx-controls`, `javafx-fxml`)
- **MongoDB Sync Driver 4.10.2** (`org.mongodb:mongodb-driver-sync`)
- **Logging:** SLF4J `2.0.7` & Logback Classic `1.4.7`
- **Build Tool:** Apache Maven (`javafx-maven-plugin` `0.0.8`)

## Class Overview

All sources live under `ZooManagementSystem/src/main/java/com/mycompany/zoomanagementsystem/`:

| File | Description |
|---|---|
| `ZooManagementSystem.java` | JavaFX `Application` entry point displaying the **Cage Entry** form and saving documents to MongoDB (`zooDB.cage`) |
| `Cage.java` | Cage model with ID, size, type, capacity, occupancy, location description, animal ID list helpers, and `toDocument()` BSON converter |
| `Animal.java` | Base animal model with getters/setters for `AnimalID` and `cageID`, `displayAnimalDtl()`, and `healthstatus()` |
| `Mammal.java` | Subclass extending `Animal` |
| `Reptile.java` | Subclass extending `Animal` |
| `Staff.java` | Staff model with name, role, contact info, assigned animals, work shifts, and `staffID` getter/setter |

## Project Structure

```text
Zoo-Management-System/
├── ZooManagementSystem/
│   ├── pom.xml
│   └── src/main/java/com/mycompany/zoomanagementsystem/
│       ├── Animal.java
│       ├── Cage.java
│       ├── Mammal.java
│       ├── Reptile.java
│       ├── Staff.java
│       └── ZooManagementSystem.java
├── .gitignore
└── README.md
```

## Prerequisites

- **JDK 21**
- **Apache Maven 3.8+**
- **MongoDB** running locally at `mongodb://localhost:27017`

## How to Run

1. Make sure your local MongoDB server is running on `localhost:27017`.
2. From the `ZooManagementSystem` directory (where `pom.xml` is located), compile and launch the JavaFX app:

```bash
cd ZooManagementSystem
mvn clean compile
mvn javafx:run
```

3. Fill in the **Cage Entry** form (`Cage ID`, `Size`, `Type`, `Capacity`, `Current Occupancy`, `Location Desc`) and click **Save Cage**. Records are inserted into the `cage` collection of the `zooDB` database.

## Notes

- The current GUI implements the **Cage Entry** workflow; `Animal`, `Mammal`, `Reptile`, and `Staff` classes provide the foundation for expanding the application to additional management screens.
- MongoDB connection URI (`mongodb://localhost:27017`), database (`zooDB`), and collection (`cage`) are currently configured directly in `ZooManagementSystem.java`.
