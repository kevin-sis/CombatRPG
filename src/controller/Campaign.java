package controller;

import model.Character;
import model.Enemy;
import util.SaveGame;
import view.GameView;

import java.lang.reflect.Array;

public class Campaign {
    private GameView view;
    private Combat combat;

    public Campaign(GameView view, Combat combat) {
        this.view = view;
        this.combat = combat;
    }

    boolean[] levelUnlock = {true, false, false};

    public void start(Character character) throws InterruptedException {
        int optionLevel = 0;

        while (optionLevel != 4) {
            optionLevel = view.askLevelOption();

            if (optionLevel >= 1 && optionLevel <= 3) {
                SaveGame.saveProgress(optionLevel, character.getHealth());
                if (levelUnlock[optionLevel - 1]) {
                    Enemy enemy = getEnemyForLevel(optionLevel);
                    boolean a = combat.normalCombat(character,enemy,optionLevel);

                    if (optionLevel < 3 && a) {
                        levelUnlock[optionLevel] = true;
                        view.showMessage("Unlock the next level " + (optionLevel + 1) + "!");
                    }
                } else {
                    view.showMessage("Level is locked, I need unlocked after levels");
                }
            }
        }
        view.showMessage("Game finished!");
    }

    public Enemy getEnemyForLevel(int level) {
        if (level == 1) {
            return new Enemy("Scar King", 100, 70, 20, 1);
        } else if (level == 2) {
            return new Enemy("Wolfis", 200, 150, 40, 2);
        } else if (level == 3) {
            return new Enemy("Zarathos", 500, 300, 70, 3);
        }
        return null;
    }
}