public class Campaign {

    public Campaign(String level) {
    }

    /*
    We create the different levels
    according to the manager**
     */
    public Enemy getEnemyForLevel (int level) {
        if (level == 1) {
            return new Enemy("Scar King", 100, 70, 20,1);
        } else if (level == 2) {
            return new Enemy("Wolfis", 200, 150, 40,2);
        } else if (level == 3) {
            return new Enemy("Zarathos",500, 300,70,3);
        }
        return null;
    }
}
