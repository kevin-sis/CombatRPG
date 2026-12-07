import controller.Campaign;
import controller.Combat;
import model.Character;
import util.SaveGame;
import view.GameView;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        GameView view = new GameView();
        Combat combat = new Combat(view);
        Campaign campaign = new Campaign(view, combat);


        // Load saved data or start a new game if no save file exists.
        int[] savedData = SaveGame.loadProgress();
        int savedHealth = savedData[1];

        Character character = new Character("Kevin", savedHealth, 120, 60,200);
        campaign.start(character);
    }
}