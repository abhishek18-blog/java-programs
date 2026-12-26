# Cyber Security Monitor CLI Application

A Java console application demonstrating core Object-Oriented Programming (OOP) concepts through a cybersecurity and IT workforce scenario involving employees, system admins, network registrars, auditors, computer systems, and CEO oversight.

## OOP Concepts Demonstrated

- **Inheritance:** `SystemAdmin`, `NetworkRegistrar`, `Auditor`, and `Ceo` all extend the base `Employee` class.
- **Encapsulation & Access Modifiers:** `Employee` uses `private` (`Eid`), `protected` (`Dept`), and `public` fields with getter/setter methods (`NetworkRegistrar` and `Auditor`).
- **Method Overriding:** `SystemAdmin`, `NetworkRegistrar`, and `Auditor` override `work()` with role-specific behavior.
- **Method Overloading:** `ComputerSystem` overloads `Computer(String IPadress, String Computer)` and `Computer(String Computer, int quantity)`.
- **Multiple Interface Implementation:** `Ceo` extends `Employee` and implements both `InnerSysAdmin` and `InnerEmp`.
- **Interactive CLI Switch Menu:** `NetworkRegistrar.detailswitch()` prompts the user to choose:
  - `1`: Register IP Address
  - `2`: Delete IP Address
  - `3`: Display Computer Name

## Class Overview

| File | Description |
|---|---|
| `Main.java` | Entry point that creates sample objects and runs the CLI workflow |
| `Employee.java` | Base class holding name, ID, department, phone number, `displayEinfo()`, and `work()` |
| `SystemAdmin.java` | Subclass overriding `work()` for system administration |
| `NetworkRegistrar.java` | Subclass managing IP/computer assignment (`RegIP`, `RegIPWithoutComp`) and interactive `detailswitch()` |
| `Auditor.java` | Subclass with `auditArea`, overridden `work()`, and `performAudit()` |
| `Ceo.java` | Subclass implementing `InnerSysAdmin` and `InnerEmp` |
| `InnerEmp.java` | Interface defining `Employeework()` |
| `InnerSysAdmin.java` | Interface defining `Systemwork()` |
| `ComputerSystem.java` | Demonstrates constructor setup and overloaded `Computer(...)` methods |

## Project Structure

```text
Cyber-Security-Monitor-CLI-Application/
├── CybApp/
│   ├── Auditor.java
│   ├── Ceo.java
│   ├── ComputerSystem.java
│   ├── Employee.java
│   ├── InnerEmp.java
│   ├── InnerSysAdmin.java
│   ├── Main.java
│   ├── NetworkRegistrar.java
│   ├── SystemAdmin.java
│   └── Screenshot from 2025-09-03 19-45-28.png
├── .gitignore
└── README.md
```

## Prerequisites

- **JDK 8+** (no external dependencies)

## How to Run

```bash
cd CybApp
javac *.java
java Main
```

When prompted during execution, enter `1`, `2`, or `3` for the `NetworkRegistrar` menu.

## Sample Output

![Sample CLI output](CybApp/Screenshot%20from%202025-09-03%2019-45-28.png)
