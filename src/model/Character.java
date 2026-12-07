package model;

public class Character {
    private String name;
    private int health;
    private int attack;
    private int defense;
    private final int maxHealth;

    public Character(String name, int health, int attack, int defense, int maxHealth) {
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.defense = defense;
        this.maxHealth = maxHealth;
    }

    public String getName() {
        return name;
    }
    public int getHealth() {
        return health;
    }
    public int getAttack() {
        return attack;
    }
    public int getDefense() {
        return defense;
    }
    public int getMaxHealth() {
        return maxHealth;
    }

    public void setHealth(int newHealth) {
        this.health = Math.clamp(newHealth, 0, maxHealth);
    }
    public void setAttack(int newStroke) {
        if (newStroke > 0) {
            this.attack = newStroke;
        }
    }
    public void setDefense(int newDefense) {
        if (newDefense > 0) {
            this.defense = newDefense;
        }
    }
    public void setName(String newName) {
        if (newName == null || newName.isBlank()) {
            System.out.println("The name cannot be blank");
            return;
        }
        this.name = newName;
    }

    /*
    info player function
     */
    public void showInfo() {
        System.out.println(name + "\nHealth: " + health + "\nDefense: " + defense);
    }

    public void takeDamage(int damOne) {
        /*
        if the parameter is 0
        the function does not execute
         */
        if (damOne <= 0) return;
        /*
        If the parameter is greater
        than the defense, we capture the excess
        and subtract it from the life.
         */
        if (damOne > defense) {
            int excessDamage = damOne - defense;
            setHealth(getHealth() - excessDamage);
        }
    }

    /*
    If health is greater than 0 and the healing parameter is also greater than 0,
    we add the parameter to the current health value.
     */
    public void heal(int amount) {
        if (health > 0 && amount > 0) {
            setHealth(health + amount);
        }
    }
        /*
    All functions with benefits
    are governed by the rules of the game; they are modifiable
    in accordance with those rules.
     */
}
