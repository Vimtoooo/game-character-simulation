# Game Character Development

## Overview

This repository was created to promote and demonstrate my learning skills with Object-Oriented Programming (OOP) concepts within Java. The project implements a game character simulation that utilizes commonly seen software engineering methods and strict encapsulation for the protection of data.

## Key Concepts

-   **Object-Oriented Design**: Utilizes classes and objects to model game entities.
-   **Encapsulation**: Attributes like health, mana, and stats are protected, ensuring data integrity through controlled access methods.
-   **Inheritance & Polymorphism**: Specialized classes (`Warrior`, `Mage`, `Rogue`) inherit from a base `Character` class, overriding methods like `attack()` and `levelUp()` to provide unique behaviors.
-   **Exception Handling**: Robust error checking for invalid levels or character types.

## Usage

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/yourusername/gameCharacterDevelopment.git
    ```

2.  **Navigate to the directory:**
    ```bash
    cd gameCharacterDevelopment
    ```

3.  **Compile and run:**
    ```bash
    javac Main.java
    java Main
    ```