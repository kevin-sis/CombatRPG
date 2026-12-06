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

        Character character = new Character("Kevin", 200, 120, 60);
        campaign.start(character);

        int[] savedData = SaveGame.loadProgress();
        int savedHealth = savedData[1];


        Character character1 = new Character("Kevin", savedHealth, 120, 60);
        campaign.start(character1);
    }
}