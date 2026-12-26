# Java Practice

A collection of hands-on Java exercises, notes, and mini-projects covering core language features, Object-Oriented Programming (OOP), exception handling, serialization, lambdas, records, and multithreading.

## Contents

| Directory | Topic | Entry Point / Notes |
|---|---|---|
| `cricApp/` | **Cricket Tournament Manager** mini-app (OOP, custom exceptions, sorting, serialization, multithreading) | `cricApp/Main.java` |
| `enum/` | Enum constants with fields, constructors, getters/setters, and `values()` | `enum/Laptop.java` |
| `exception/` | `try` with multiple `catch` blocks | `exception/MultipleCatch.java` |
| `initBlock/` | Instance initializer blocks for shared constructor setup (auto ID & university) | `initBlock/Student.java` |
| `interface/` | Study notes on Normal, Functional (SAM), and Marker interfaces | `interface/interfaceTypes.txt` |
| `lambdaExpression/` | `@FunctionalInterface` implemented with a lambda expression | `lambdaExpression/Demo.java` |
| `records/` | Java `record` (`Alien`) demo for immutable data carriers | `records/records/Projects.java` |
| `staticvsdynamic/` | Placeholder/uninitialized folder (currently empty) | — |

## Featured Mini-Project: Cricket Tournament Manager (`cricApp`)

An interactive console application built around a `Goa Strikers` team:

- **Menu Options:**
  1. Add Player (name & runs)
  2. View Team Members
  3. Sort & Display Players by Runs (descending via `Comparator`)
  4. Simulate Matches (1–5 concurrent threads)
  5. Save Team State (Java serialization to `team_state.ser`)
  6. Load Team State (deserialization from `team_state.ser`)
  7. Display Team Statistics (via inner class `Team.TeamStats`)
  8. Exit
- **Concepts Used:**
  - Static initializer block (`Main`)
  - Abstract class (`models.Player`) & inheritance/polymorphism (`models.Batsman`)
  - Inner class (`models.Team.TeamStats`)
  - Custom checked exception (`exceptions.InvalidPlayerException`)
  - Object serialization with `finally` and try-with-resources (`services.DataManager`)
  - Multithreading with `Runnable` and `static synchronized` shared tournament totals (`services.MatchSimulator`)

## Prerequisites

- **JDK 16+** (required for `record` in `records/records/Projects.java`; JDK 8+ suffices for the other examples)

## How to Run Each Example

### Cricket Tournament Manager (`cricApp`)

```bash
cd cricApp
javac Main.java exceptions/*.java models/*.java services/*.java
java Main
```

### Enum (`enum/Laptop.java`)

```bash
cd enum
javac Laptop.java
java Laptop
```

### Multiple Catch (`exception/MultipleCatch.java`)

Run from the repository root (uses `package exception;`):

```bash
javac exception/MultipleCatch.java
java exception.MultipleCatch
```

### Instance Initializer Block (`initBlock/Student.java`)

Run from the repository root (uses `package initBlock;`):

```bash
javac initBlock/Student.java
java initBlock.Student
```

### Lambda Expression (`lambdaExpression/Demo.java`)

```bash
cd lambdaExpression
javac Demo.java
java Demo
```

### Records (`records/records/Projects.java`)

Run from `records/` (uses `package records;`):

```bash
cd records
javac records/Projects.java
java records.Projects
```
