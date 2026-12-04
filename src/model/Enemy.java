package model;

import java.util.Random;

public class Enemy extends Character {
    private int level;

    public Enemy(String name, int health, int attack, int defense, int level) {
        super(name, health, attack, defense);
        this.level = level;
    }

    //Scar King AI (basic)
    public void scarKingAI(Character player) {
        Random random = new Random();

        /*
        if their age is under 30
        30% chance of recovery
        */
        if (this.getHealth() < 30 && random.nextInt(100) < 30) {
            this.heal(20);
            System.out.println("The enemy healed! +20 HP");
            System.out.println("The enemy uses its turn to heal itself.");
            this.showInfo();
            return;
        }

        /*
        if the player's health
        is less than 20, attack;
        otherwise, think again
         */
        if (player.getHealth() < 20) {
            System.out.println("The enemy smells blood and attacks with greater force.");
            int damageSec = numberRandomForEnemy(1) + 20;
            player.takeDamage(damageSec);
            player.showInfo();
            return;
        }

        /*
        Normal flow of the fight
         */
        System.out.println(this.getName() + " attacked");
        player.takeDamage(numberRandomForEnemy(1));
        player.showInfo();
    }

    //Wolfis AI (basic)
    public void wolfisAI (Character player) {
        Random random = new Random();

        // if the player's health is under 30hp, we deal a massive hit with 45% chance.
        if (player.getHealth() < 30 && random.nextInt(100) < 45) {
            System.out.println("Wolfis aggressive");
            int damageTree = numberRandomForEnemy(2) + 40;
            player.takeDamage(damageTree);
            player.showInfo();
            return;
        }

        // if its own health is under 40, it heals more than usual.
        if (this.getHealth() < 40) {
            this.heal(50);
            System.out.println("Wolfis recovered quickly");
            this.showInfo();
            return;
        }

        /*
        If he has less than 20 health and the player has less than 40,
        the main player will be finished off by a direct
        attack of 45 damage.
         */
        if (this.getHealth() < 21 && player.getHealth() < 41) {
            player.takeDamage(45);
            System.out.println("Wolfis secured the game");
            return;
        }

        /*
        normal flow of the fight
         */
        System.out.println(this.getName() + " attacked");
        player.takeDamage(numberRandomForEnemy(2));
        player.showInfo();
    }

    //Zarathos AI (The Final Boss)
    public void zarathosAI(Character player) {
        Random random = new Random();

        // Zarathos has a 40% chance to use a dark strike that ignores defense.
        if (random.nextInt(100) < 40) {
            System.out.println("Zarathos uses a dark strike that pierces your defense!");
            int darkDamage = numberRandomForEnemy(3) + 30;
            // We apply damage directly to health to ignore defense
            player.setHealth(player.getHealth() - darkDamage);
            player.showInfo();
            return;
        }

        // Normal attack
        System.out.println(this.getName() + " attacked");
        player.takeDamage(numberRandomForEnemy(3));
        player.showInfo();
    }

    /*
    random numbers based on level
     */
    public static int numberRandomForEnemy(int level) {
        if (level == 1) {
            Random random = new Random();
            return random.nextInt(20,71);
        } else if (level == 2) {
            Random random = new Random();
            return random.nextInt(70,151);
        } else if (level == 3) {
            Random random = new Random();
            return random.nextInt(120,211);
        }
        return level;
    }
}
