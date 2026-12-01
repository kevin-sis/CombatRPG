import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Combat {


    public Combat(String fight) {
    }

    public void normalCombat(Character character, Enemy enemy, Scanner sc) throws InterruptedException {
        while (character.getHealth() > 0 && enemy.getHealth() > 0) {

            int option = 0;

            System.out.println("""
                    ---Your turn---
                     1. Attack
                     2. To heal (+20hp)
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

            /*
            first condition;
            normal flow of the fight
             */
            if (option == 1) {

                enemy.takeDamage(numberRandom());
                System.out.println(character.getName() + " Attacked");
                enemy.showInfo();
                if (live(enemy)) break;

                time(2);

                enemy.enemyTurn(character);
                if (live(character)) break;

                time(2);

                /*
                second condition;
                main character heals
                turns continue
                 */
            } else if (option == 2) {

                character.heal();
                System.out.println("You healed +20hp");
                character.showInfo();

                time(2);

                enemy.enemyTurn(character);
                if (live(character)) break;

                time(2);

                /*
                Third condition;
                flee from the fight
                 */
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
    using (Random)
     */
    public static int numberRandom() {
        Random random = new Random();
        return random.nextInt(20,71);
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
