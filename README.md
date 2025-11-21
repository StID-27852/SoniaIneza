# InezaSonia Real Estate & Hospital Management Systems

## Project Overview

This project contains multiple Java-based management systems for educational purposes. It is structured into packages and sub-packages, each representing a different system, including:

1. **Hospital Management System**

    * Handles hospital operations like patient management, staff scheduling, appointments, billing, etc.
    * Package: `s27852.q1`

2. **Real Estate Management System**

    * Manages properties, clients, rentals, and purchases.
    * Package: `s27852.q7`

## Project Structure

```
InezaSonia/
│
├─ src/
│   ├─ s27852/q1/  -> Hospital System classes
│   ├─ s27852/q7/  -> Real Estate System classes
│   └─ ...         -> Other packages or systems if needed
│
├─ README.md      -> Project description
└─ .gitignore     -> To ignore compiled files
```

## Features

### Hospital Management System

* Add and manage patients, doctors, nurses, and staff.
* Schedule appointments.
* Manage billing and records.
* Simple single-file implementation per system for beginner-friendly usage.

### Real Estate Management System

* Add/list properties and clients.
* Rent or buy properties.
* Track availability.
* Beginner-friendly single-file implementation with multiple classes.

## How to Run

1. Navigate to the package folder (e.g., `s27852/q7`) in terminal.
2. Compile the Java file:

   ```
   javac RealEstateSystem.java
   ```
3. Run the program:

   ```
   java RealEstateSystem
   ```

> Repeat similar steps for the Hospital Management System (`HospitalSystem.java`) in its package.

## Notes

* Each system is implemented in a single `.java` file but includes multiple classes.
* Only one public class per file (`RealEstateSystem` or `HospitalSystem`).
* Package-private classes handle supporting entities (e.g., `Client`, `Property`, `Patient`, `Doctor`).
* Suitable for learning object-oriented programming and small project management.

## GitHub Repository

* Ensure the folder `InezaSonia` is the root when pushing to GitHub to maintain package structure.
* Recommended `.gitignore` entries:

```
*.class
*.log
.idea/
.vscode/
```

## Author

**Ineza Sonia** - Student / Developer
