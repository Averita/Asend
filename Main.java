/**
Main.java
Description: APP PROGRAM SECTION
Lushaun, Tyler, Leo, Brandon
12/5/2025
1/7/2026
*/

import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    ProgressTracker tracker = new ProgressTracker();
    SkillTree skillTree = new SkillTree(tracker);
    SaveFile.loadGame(tracker, skillTree);
    
    Scanner scanner = new Scanner(System.in);

    boolean appRunning = true;

    while(appRunning) { //app continues to run each day

    // Print f. Prints the options in the main menu
    System.out.println("");
    System.out.println("Welcome to the Ascend game");
    System.out.printf("----------------------------------------%n");
    System.out.printf("|%-29s | %-5s | %n", "Options:", "Enter");
    System.out.printf("|%-29s | %-5s | %n", "Tasks", "1");
    System.out.printf("|%-29s | %-5s | %n", "Game", "2" );
    System.out.printf("|%-29s | %-5s | %n", "Skill Tree", "3");
    System.out.printf("|%-29s | %-5s | %n", "Credits", "4");
    System.out.printf("|%-29s | %-5s | %n", "Help", "5");     
    System.out.printf("|%-29s | %-5s | %n", "Exit Game", "6");
    System.out.printf("|%-29s | %-5s | %n", "End Day", "7");
    System.out.printf("|%-29s | %-5s | %n", "Progress", "8");
    System.out.printf("|%-29s | %-5s | %n", "Save Game", "9");
    System.out.printf("----------------------------------------%n");
    int num  = scanner.nextInt();
    scanner.nextLine();

    // Program will keep asking the user the same question until the user inputs a type of stat (uses a while loop)
    while (num > 9 || num < 1) {
      System.out.println("Try again");
      num = scanner.nextInt();
      scanner.nextLine();
    }
    
    // switch case
    switch (num) {
      case 1:
        new Questline(tracker);
        break;
        
      case 2:
        // game (connect the app to the game here)
        break;

      case 3:
        // skill tree (character upgrades)
        skillTree.openSkillTree();
        break;

      case 4:
        // credits
        System.out.println("============== CREDITS ==============");
        System.out.print(  
        """
        Developers: 
        Tyler
        Leo
        Brandon
        Lushaun
        """);

System.out.print( //ascii art of title
""" 
               █████╗  ███████╗  ██████╗  ███████╗ ███╗   ██╗ ██████╗ 
              ██╔══██╗ ██╔════╝ ██╔════╝  ██╔════╝ ████╗  ██║ ██╔══██╗
              ███████║ ███████╗ ██║       █████╗   ██╔██╗ ██║ ██║  ██║
         █╗   ██╔══██║ ╚════██║ ██║       ██╔══╝   ██║╚██╗██║ ██║  ██║
         ███  ██║  ██║ ███████║ ╚██████╗  ███████╗ ██║ ╚████║ ██████╔╝
         ██╗  ╚═╝  ╚═╝ ╚══════╝  ╚═════╝  ╚══════╝ ╚═╝  ╚═══╝ ╚═════╝ 
 ╔════╗__╚███____________════════════════════════════════════════════════_
¢║        Ø██         »»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»█>
 ╚════╝¯¯╔███¯¯¯¯¯¯¯¯¯¯¯¯════════════════════════════════════════════════¯
         ██╝
         ███
         █╝
""");
            
        break;

      case 5:
        // tutorial
        System.out.println("============== APP TUTORIAL ==============");
        System.out.println("Complete Tasks: choose quests and difficulties to earn skill points");
        System.out.println("Maximum Allowed: 3 quests can be completed per day. ");
        System.out.println("Reset Quest Limits: end the day to reset quest limits. ");
        System.out.println("Level Up Your Character: spend skill points in the skill tree. ");
        System.out.println("Save Your Progress: you must manually save progression and stats. ");
        System.out.println();
        System.out.println("========= GAME SYSTEM TUTORIAL =========");
        System.out.println("This is a keystroking game where:");
        System.out.println("abilities may be used by entering letters in a sequence: ");
        System.out.println("using a skill will either damage the enemy or heal the player");

        break;

      case 6:
        // end program
        SaveFile.saveApp(tracker, skillTree);
        scanner.close();
        appRunning = false; //next time while loops around, it ends
        break;

      case 7: 
        tracker.nextDay();
        System.out.println("Day ended. Welcome to day " + tracker.getCurrentDay());
        break;

      case 8: 
        tracker.printProgress();
        break;

      case 9:
        SaveFile.saveApp(tracker, skillTree);
        break;

       default:
    }
    }
    
  }
  // public ProgressTracker getTracker(){
  //     return tracker;
  // }
}