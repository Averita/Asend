// SaveFile saves and loads the game by writing player progress and skill stats to a file, then loading it when the program is resumed 

import java.io.File; 
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

  public class SaveFile {

    private static final String FILE_NAME = "save.txt";

    //saves progress and stats method
    public static void saveApp(ProgressTracker tracker, SkillTree skillTree) {

      try {
        FileWriter writer = new FileWriter(FILE_NAME);

        //ProgressTracker data
        writer.write(tracker.getCurrentDay() + "\n"); //day
        writer.write(tracker.getQuestsDoneToday() + "\n"); //amount of quests done
        writer.write(tracker.getTotalSkillPoints() + "\n"); // total skill points

        //SkillTree data
        writer.write(skillTree.getStrength() + "\n"); // strength level
        writer.write(skillTree.getSpeed() + "\n"); //speed level
        writer.write(skillTree.getHealth() + "\n"); // health level

        writer.close();
        System.out.println("Progress saved.");
        
      } catch (IOException e) {
        System.out.println("Error saving game.");
      }
    }

    //loads game method
    public static void loadGame(ProgressTracker tracker, SkillTree skillTree) {

      try {
        File file = new File(FILE_NAME);

        if(!file.exists()) {
          System.out.println("No save file found. Starting new game.");
          return;
        }

        Scanner fileScanner = new Scanner(file);

        int day = Integer.parseInt(fileScanner.nextLine());
        int questsToday = Integer.parseInt(fileScanner.nextLine());
        int skillPoints = Integer.parseInt(fileScanner.nextLine());

        int strength = Integer.parseInt(fileScanner.nextLine());
        int speed = Integer.parseInt(fileScanner.nextLine());
        int health = Integer.parseInt(fileScanner.nextLine());

        tracker.loadProgress(day, questsToday, skillPoints);
        skillTree.loadStats(strength, speed, health);

        fileScanner.close();
        System.out.println("Game loaded successfully.");
        
      } catch (Exception e) {
        System.out.println("Error loading save file.");
      }
    }
  }