# Hospital Management CLI

A Java console project modeling hospital staff roles, doctor and nurse workstations, and IP/computer system registration using foundational Object-Oriented Programming (OOP) principles.

## OOP Concepts Demonstrated

- **Inheritance:**
  - `Person` → `Doctor`, `Nurse`, `HospitalDir`, `Systemadmin`
  - `ComputerSystem` → `Nursestat`
- **Multilevel Inheritance:** `Person` → `Doctor` → `DocWork`
- **Method Overloading:** `ComputerSystem` overloads `regIP(String Comp, String IP)` and `regIP(String Comp, int quantity)`
- **Method Overriding:** `HospitalDir`, `Nurse`, and `Systemadmin` override `monitor()` from `Person`
- **Encapsulation:** `private` identifiers (`Pid` in `Person`, `IP` in `ComputerSystem`) exposed via `getPid()` and `getIP()`

## Class Overview

| File | Description |
|---|---|
| `Main.java` | Main entry point demonstrating hospital roles, workstations, and IP registration |
| `Person.java` | Base class for hospital personnel (`Pname`, private `Pid`, `monitor()`) |
| `Doctor.java` | Extends `Person` with department `type` |
| `DocWork.java` | Extends `Doctor` to track the computer assigned to a doctor |
| `Nurse.java` | Extends `Person` and overrides `monitor()` (available standalone; not instantiated in `Main.java`) |
| `HospitalDir.java` | Extends `Person` and overrides `monitor()` for hospital director oversight |
| `Systemadmin.java` | Extends `Person` and overrides `monitor()` for workstation administration |
| `ComputerSystem.java` | Manages computer name/IP and overloaded `regIP(...)` methods |
| `Nursestat.java` | Extends `ComputerSystem` for tracking doses at a nurse station |
| `Main1.java` | Separate scratch menu snippet referencing an `Animal` class not included in this repository |

## Project Structure

```text
Hospital-Management-CLI/
├── ComputerSystem.java
├── DocWork.java
├── Doctor.java
├── HospitalDir.java
├── Main.java
├── Main1.java
├── Nurse.java
├── Nursestat.java
├── Person.java
├── Systemadmin.java
├── .gitignore
└── README.md
```

## Prerequisites

- **JDK 8+** (no external dependencies)

## How to Run

Compile and run `Main.java` (rather than `javac *.java`):

```bash
javac Main.java
java Main
```

> **Note:** Compile `Main.java` directly instead of `javac *.java`, because `Main1.java` references a missing `Animal` class that is not part of this repository.
