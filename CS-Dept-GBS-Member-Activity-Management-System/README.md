# CST GBS: Member & Activity Management System

A menu-driven Java console application modeling the organizational structure of a college department—connecting members (Students, Teaching Staff, Non-Teaching Staff) with Academic and Non-Academic activities.

## Features & Menu Options

| Option | Action |
|---|---|
| `1` | Display details for Students, Teaching Staff, and Non-Teaching Staff |
| `2` | List all Academic activities (including a specialized `Workshop` demo) |
| `3` | List all Non-Academic activities (with `Display` output for `CULTURAL_NIGHT`) |
| `4` | Display offered programs/courses (`BSC_CS`, `MSC_AI`, `MCA`, `MSC_DS`, `DIPLOMA_IT`) |
| `5` | Demonstrate the `Workshop` feature |
| `6` | Demonstrate the `CULTURAL_NIGHT` feature |
| `7` | Show the total number of created members (`memberCount`) |
| `8` | Demonstrate Java object referencing side effects |
| `9` | Exit the application |

## Architecture & OOP Concepts

The entire application lives in `CSTGBS.java` and showcases core Java OOP principles:

1. **Inheritance Hierarchy & Access Modifiers**
   - `Member` (base class): stores `protected int id`, `public String role`, and `private String name` (accessed via `getName()`).
   - `Student` (extends `Member`): adds `course` and `year`, with overloaded constructors using `this(...)` and `super(...)`.
   - `TeachingStaff` (extends `Member`): adds `subject`.
   - `NonTeachingStaff` (extends `Member`): adds `protected String department`.
   - Each subclass overrides `getDetails()` for polymorphic output.

2. **Abstraction vs. Interface**
   - `Activity` (abstract class): defines shared state (`name`) and an abstract `perform()` method.
   - `Display` (interface): defines `displayInfo()`, accepted by `processDisplay(Display d)` to demonstrate interface-based message passing.
   - `Academic` and `NonAcademic` extend `Activity` and implement `Display`.
   - `Workshop` extends `Academic` to override both `perform()` and `displayInfo()`.

3. **Enums**
   - `AcademicActivity`: `ISA`, `SEA`, `STUDY_TOUR`, `PLACEMENTS`, `WORKSHOP`, `SEMINAR`
   - `NonAcademicActivity`: `INFOFEST`, `PLATEAUNIA`, `PLAY_ON`, `SPORTS_DAY`, `CULTURAL_NIGHT`
   - `Program`: `BSC_CS`, `MSC_AI`, `MCA`, `MSC_DS`, `DIPLOMA_IT`

4. **Static vs. Instance State**
   - `static int memberCount` tracks the total number of `Member` instances created across the system, exposed via `displayMemberCount()`.

## Project Structure

```text
CS-Dept-GBS-Member-Activity-Management-System/
├── CSTGBS.java
├── .gitignore
└── README.md
```

## Prerequisites

- **JDK 8+** (standard `java.util.Scanner`, no external dependencies)

## How to Run

Compile and run from the repository root:

```bash
javac CSTGBS.java
java CSTGBS
```

> **Note:** Menu input expects an integer (`1`–`9`). Entering non-numeric input will raise an `InputMismatchException`.
