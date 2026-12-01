# ⚔️ Java RPG Combat - Arena

A turn-based RPG combat game developed in Java for the console. Face off against enemies with basic AI that makes real-time decisions.

## 🚀 Features
*   **Turn-based combat:** The player chooses to attack, heal, or flee.
*   **Enemy AI:** The enemy decides whether to attack or heal based on its health and the player's health.
*   **Randomized damage:** Each attack has a variable damage range.
*   **Input validation:** The system handles invalid inputs gracefully without crashing.

## 🛠️ Architecture (OOP)
*   `Character.java`: Base class with health, attack, defense, and damage logic.
*   `Enemy.java`: Inherits from `Character` and adds the "brain" (AI) for its turns.
*   `Combat.java`: Manages the combat loop and the interactive menu.
*   `Main.java`: Game entry point.

## 🏃‍♂️ How to run
1. Clone the repository.
2. Open the project in your IDE (IntelliJ, Eclipse, etc.).
3. Run the `Main.java` class.

---
*Developed by Kevin*
