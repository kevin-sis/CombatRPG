import java.util.Random;

public class Enemy extends Character {

    public Enemy(String name, int health, int attack, int defense) {
        super(name, health, attack, defense);
    }

    //Enemy AI (basic)
    public void enemyTurn(Character player) {
        Random random = new Random();

        /*
        if their age is under 30
        30% chance of recovery
        */
        if (this.getHealth() < 30 && random.nextInt(100) < 30) {
            this.heal();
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
            int damageSec = numberRandom() + 20;
            player.takeDamage(damageSec);
            player.showInfo();
            return;
        }


        /*
        Normal flow of the fight
         */
        System.out.println(this.getName() + " attacked");
        player.takeDamage(numberRandom());
        player.showInfo();

    }
    public static int numberRandom() {
        Random random = new Random();
        return random.nextInt(20,71);
    }
}
