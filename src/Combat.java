import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Combat {


    public Combat(String fight) {
    }

    public void normalCombat(Character character, Enemy enemy, Scanner sc, int level) throws InterruptedException {
        while (character.getHealth() > 0 && enemy.getHealth() > 0) {
            int option = 0;

            System.out.println("""
                    ---Your turn---
                     1. Attack
                     2. To heal
                     3. Flee
                     Take option:""");
            try {
                option = sc.nextInt();
                sc.nextLine();

                if (!(option >= 1 && option <= 3)) {
                    System.out.println("Error: Please enter a valid number.");
                    option = 0;
                }
            } catch (Exception e) {
                System.out.println("Error: That is not an option.");
                sc.nextLine();
                option = 0;
            }

            time(2);

            if (option == 1) {
                // Player attacks
                enemy.takeDamage(numberRandomForPlayer(level));
                System.out.println(character.getName() + " Attacked");
                enemy.showInfo();
                if (live(enemy)) break;

                time(2);

                // Enemy attacks based on level
                if (level == 1) enemy.scarKingAI(character);
                else if (level == 2) enemy.wolfisAI(character);
                else if (level == 3) enemy.zarathosAI(character);

                if (live(character)) break;
                time(2);

            } else if (option == 2) {
                // Player heals based on level
                if (level == 1) character.heal(20);
                else if (level == 2) character.heal(50);
                else if (level == 3) character.heal(70);

                System.out.println("You healed!");
                character.showInfo();
                time(2);

                // Enemy attacks based on level
                if (level == 1) enemy.scarKingAI(character);
                else if (level == 2) enemy.wolfisAI(character);
                else if (level == 3) enemy.zarathosAI(character);

                if (live(character)) break;
                time(2);

            } else if (option == 3) {
                System.out.println("You fled like a coward.");
                time(2);
                break;
            }
        }
    }

    /*
    function numberRandom;
    Generates x number
    using (Random), level dependency
     */
    public static int numberRandomForPlayer(int level) {
        if (level == 1) {
            Random random = new Random();
            return random.nextInt(20,71);
        } else if (level == 2) {
            Random random = new Random();
            return random.nextInt(70,121);
        } else if (level == 3) {
            Random random = new Random();
            return random.nextInt(120,191);
        }
        return 0;
    }

    /*
    live function;
    checks for life
    determines its "death"
    returns true
     */
    public static boolean live(Character character) {
        if (character.getHealth() <= 0) {
            System.out.println(character.getName() + " died");
            return true;
        }
        return false;
    }

    /*
    time function;
    we receive an int
    we declare it as seconds
     */
    public static void time(int seconds) throws InterruptedException{
        TimeUnit.SECONDS.sleep(seconds);
    }
}
