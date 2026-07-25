# Pokémon Ga-Olé - OOP Console Game

## About The Project
This project is a Java-based application simulating the Pokémon Ga-Olé arcade game. It was developed as a group assignment for Object Oriented Programming Fundamentals course at Sunway University. The system is built utilizing core OOP concepts including inheritance, polymorphism, and abstraction to ensure modularity, maintainability, and code reusability.

## Features
* **Player Profile**: Tracks and displays the player's name, caught Pokémon, inventory items, and battle history to provide a sense of progression and enhance the interactive experience.
* **In-Game Items**: Includes a flexible item system utilizing an `Item` parent class to enable polymorphism and streamline inventory management.
* **Poké Balls**: Implemented for catching Pokémon during gameplay.
* **Stat Capsules**: Features `AttackCapsule` and `DefenseCapsule` subclasses that boost specific Pokémon attributes (e.g., `increaseAttack()` and `increaseDefence()`). This demonstrates the Open/Closed Principle, allowing new item types to be added without modifying the core logic.
* **Battle & Catch System**: Includes functional mechanics for capturing and battling Pokémon using dynamic stats and types.

## Tech Stack
* **Language**: Java.
* **Environment**: Eclipse IDE.

## How to Run
1. Clone this repository or download the source code.
2. Open your Java IDE (such as Eclipse IDE).
3. Import the project into your workspace.
4. Locate the `Main.java` file inside the `src/PK PokemonGaOle/` directory.
5. Run `Main.java` as a Java Application.

## Contributors
This project was developed by:
* Mabellyn Chan May Ji
* Kayxin Haydnsen Citro
* Reina Miyasako
* Vanice Chong Yun Ni
* Yohan Lim
