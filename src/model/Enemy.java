package model;

import java.util.Random;

public class Enemy extends Character {

    public Enemy(String name, int health, int attack, int defense, int level, int maxHealth) {
        super(name, health, attack, defense,maxHealth);
    }

    //Scar King AI (basic)
    public void scarKingAI(Character player) {
        Random random = new Random();

        /*
        If its health is under 20, 30% chance of recovery.
        */
        if (getHealth() < 20 && random.nextInt(100) < 30) {
            heal(20);
            System.out.println("""
                    The enemy healed! +20 HP
                    The enemy uses its turn to heal itself.""");
            showInfo();
            return;
        }

        /*
        if the player's health
        is less than 40, attack;
        otherwise, think again
         */
        if (player.getHealth() < 40) {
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

        // if the player's health is under 60hp, we deal a massive hit with 45% chance.
        if (player.getHealth() < 60 && random.nextInt(100) < 30) {
            System.out.println("Wolfis aggressive");
            int damageTree = numberRandomForEnemy(2) + 30;
            player.takeDamage(damageTree);
            player.showInfo();
            return;
        }

        // if its own health is under 100, it heals more than usual.
        if (getHealth() < 100) {
            heal(50);
            System.out.println("Wolfis recovered quickly");
            showInfo();
            return;
        }

        /*
        If he has less than 31 health and the player has less than 40,
        the main player will be finished off by a direct
        attack of 45 damage.
         */
        if (getHealth() < 31 && player.getHealth() < 41) {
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

        // Zarathos has a 30% chance to use a dark strike that ignores defense.
        if (random.nextInt(100) < 30) {
            System.out.println("Zarathos uses a dark strike that pierces your defense!");
            int darkDamage = numberRandomForEnemy(3) + 10;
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
        Random random = new Random();

        if (level == 1) { return random.nextInt(20,71);
        } else if (level == 2) { return random.nextInt(70,151);
        } else if (level == 3) { return random.nextInt(120,211); }
        return level;
    }
}
