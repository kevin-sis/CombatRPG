import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        Combat combat = new Combat("Fight Number One");

        Character character = new Character("Kevin",100,30,20);
        Enemy enemy = new Enemy("Scar King",100,30,20);

        combat.normalCombat(character, enemy,sc);

    }
}

