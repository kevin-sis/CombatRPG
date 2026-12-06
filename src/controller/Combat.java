package controller;

import model.Character;
import model.Enemy;
import util.SaveGame;
import view.GameView;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Combat {
    private GameView view;

    public Combat(GameView view) {
        this.view = view;
    }

    public boolean normalCombat(Character character, Enemy enemy, int level) throws InterruptedException {
        while (character.getHealth() > 0 && enemy.getHealth() > 0) {
            int option = view.askCombatOption();
            time(2);

            if (option == 1) {
                enemy.takeDamage(numberRandomForPlayer(level));
                view.showMessage(character.getName() + " Attacked");
                enemy.showInfo();
                if (isDead(enemy)) break;

                time(2);
                enemyTurn(character, enemy, level);
                if (isDead(character)) break;
                time(2);

            } else if (option == 2) {
                int healAmount = (level == 1) ? 20 : (level == 2) ? 50 : 70;
                character.heal(healAmount);

                view.showMessage("You healed!");
                character.showInfo();
                time(2);

                enemyTurn(character, enemy, level);
                if (isDead(character)) break;
                time(2);

            } else if (option == 3) {
                view.showMessage("You fled like a coward.");
                time(2);
                break;
            }
        }
        SaveGame.saveProgress(level, character.getHealth());

        if (enemy.getHealth() <= 0) {
            return true;
        } else {
            return false;
        }
    }

    private void enemyTurn(Character character, Enemy enemy, int level) {
        if (level == 1) enemy.scarKingAI(character);
        else if (level == 2) enemy.wolfisAI(character);
        else if (level == 3) enemy.zarathosAI(character);
    }

    public static int numberRandomForPlayer(int level) {
        Random random = new Random();
        if (level == 1) return random.nextInt(20, 71);
        if (level == 2) return random.nextInt(70, 121);
        if (level == 3) return random.nextInt(120, 191);
        return 0;
    }

    public boolean isDead(Character character) {
        if (character.getHealth() <= 0) {
            view.showMessage(character.getName() + " died");
            return true;
        }
        return false;
    }

    public static void time(int seconds) throws InterruptedException {
        TimeUnit.SECONDS.sleep(seconds);
    }
}