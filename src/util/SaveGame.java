package util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class SaveGame {

    private static final String FILE_NAME = "savegame.txt";

    public static void saveProgress(int level, int health) {

        try (FileWriter writer = new FileWriter(FILE_NAME, StandardCharsets.UTF_8,false)) {
            writer.write("level: " + level + "\n");
            writer.write("Health: " + health);

            System.out.println("Game saved successfully!");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static int[] loadProgress() {
        int[] progress = {1,100};

        try (Scanner fileScanner = new Scanner(new File(FILE_NAME))) {
            String levelLine = fileScanner.nextLine();
            String healthLine = fileScanner.nextLine();

            String[] levelParts = levelLine.split(":");
            String[] healthParts = healthLine.split(":");

            int savedLevel = Integer.parseInt(levelParts[1].trim());
            int savedHealth = Integer.parseInt(healthParts[1].trim());

            progress[0] = savedLevel;
            progress[1] = savedHealth;

            System.out.println("Game load successfully!");


        } catch (Exception e) {
            System.out.println("No save file found. Starting a new game.");
        }
        return progress;
    }
}
