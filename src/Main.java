import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        Campaign campaign = new Campaign("$");

        Combat combat = new Combat("Fight Number One");

        Character character = new Character("Kevin",200,120,60);

        int optionLevel = 0;
        while (optionLevel != 4) {
            System.out.println("""
                    ---Level---
                     1. Level 1 (SCAR KING)
                     2. Level 2 (WOLFIS)
                     3. Level 3 (Zarathos)
                     4. Finish game
                     Take option:""");

            try {
                optionLevel = sc.nextInt();
                sc.nextLine();

                if (!(optionLevel >= 1 && optionLevel <= 4)) {
                    System.out.println("Error: Please enter a valid number.");
                    optionLevel = 0;
                }
            } catch (Exception e) {
                System.out.println("Error: That is not an option.");
                sc.nextLine();
                optionLevel = 0;
            }

            if (optionLevel == 1) {

                Enemy scarKing = campaign.getEnemyForLevel(1);
                combat.normalCombat(character,scarKing,sc,1);
                optionLevel = 0;

            } else if (optionLevel == 2) {

                Enemy wolfis = campaign.getEnemyForLevel(2);
                combat.normalCombat(character,wolfis,sc,2);

            } else if (optionLevel == 3) {

                Enemy zarathos = campaign.getEnemyForLevel(3);
                combat.normalCombat(character, zarathos, sc, 3);

            } else if (optionLevel == 4) {
                break;
            }
        }
    }
}

