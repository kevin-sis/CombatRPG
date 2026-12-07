package view;

import java.util.Scanner;

public class GameView {
    private final Scanner sc = new Scanner(System.in);

    public int askCombatOption() {
        System.out.println("""
                ---Your turn---
                 1. Attack
                 2. To heal
                 3. Flee
                 Take option:""");
        try {
            int option = sc.nextInt();
            sc.nextLine();
            if (option >= 1 && option <= 3) {
                return option;
            }
            System.out.println("Error: Please enter a valid number.");
        } catch (Exception e) {
            System.out.println("Error: That is not an option.");
            sc.nextLine();
        }
        return 0;
    }

    public int askLevelOption() {
        System.out.println("""
            ---Level---
             1. Level 1 (SCAR KING)
             2. Level 2 (WOLFIS)
             3. Level 3 (Zarathos)
             4. Finish game
             Take option:""");
        try {
            int option = sc.nextInt();
            sc.nextLine();
            if (option >= 1 && option <= 4) {
                return option;
            }
            System.out.println("Error: Please enter a valid number.");
        } catch (Exception e) {
            System.out.println("Error: That is not an option.");
            sc.nextLine();
        }
        return 0;
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}