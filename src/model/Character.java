package model;

public class Character {
    private String name;
    private int health;
    private int attack;
    private int defense;

    public Character(String name, int health, int attack, int defense) {
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.defense = defense;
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

    public void setHealth(int newHealth) {
        if (newHealth >= 0) {
            this.health = newHealth;
        }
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


    public void showInfo() {
        System.out.println(name + "\nHealth: " + health + "\nDefense: " + defense);
    }


    public void takeDamage(int damOne) {
        /*
        if one;
        0 damage; does not execute
         */
        if (damOne <= 0) return;
        /*
        if tw;
        we capture the excess damage
        between damage and defense,
        we subtract the current health
         */
        if (damOne > defense) {
            int excessDamage = damOne - defense;
            this.health -= excessDamage;
            /*
            if three;
             */
            if (this.health < 0) {
                this.health = 0;
            }
        }
    }

    /*
    function toHeal;
    heals a specific amount without exceeding max health.
     */
    public void heal(int amount) {
        if (this.getHealth() > 0) {
            this.setHealth(Math.min(100, this.getHealth() + amount));
        }
    }
        /*
    All functions with benefits
    are governed by the rules of the game; they are modifiable
    in accordance with those rules.
     */
}
