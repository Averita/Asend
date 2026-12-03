/*
Abstract quest handler that stores and displays tasks by difficulty and gives skill points
*/

import java.util.Scanner;
import java.util.ArrayList;

abstract class Quest {
  Scanner scanner = new Scanner (System.in);

    protected ArrayList <String> easy_task;
    protected ArrayList <String> medium_task;
    protected ArrayList <String> hard_task;

  public Quest() {

    this.easy_task = new ArrayList<>();
    this.medium_task = new ArrayList<>();
    this.hard_task = new ArrayList<>();
  }
  
  public int easyQuest() {
    System.out.printf("-------------------------------------------%n");
    System.out.printf("|%-40s | %n", "Pick the easy quest:");
    System.out.printf("|%-40s | %n", easy_task.get(0) + " (Type: 1)");
    System.out.printf("|%-40s | %n", easy_task.get(1) + " (Type: 2)");
    System.out.printf("|%-40s | %n", easy_task.get(2) + " (Type: 3)");
    System.out.printf("-------------------------------------------%n");
    int easyQuest = scanner.nextInt();
    scanner.nextLine();

    if (easyQuest < 1 || easyQuest > easy_task.size()) {
      System.out.println("Invalid choice.");
      return 0;
    }

    System.out.printf("___________________________________________%n");
    System.out.printf("|%-40s | %n", "Quest: " + easy_task.get(easyQuest - 1));
    System.out.printf("|%-40s | %n", "Difficulty: Easy");
    System.out.printf("|%-40s | %n", "Reward: 1 skill point");
    System.out.printf("___________________________________________%n");
    return 1;
  }

  public int mediumQuest() {
    System.out.printf("-------------------------------------------%n");
    System.out.printf("|%-40s | %n", "Pick the medium quest:");
    System.out.printf("|%-40s | %n", medium_task.get(0) + " (Type: 1)");
    System.out.printf("|%-40s | %n", medium_task.get(1) + " (Type: 2)");
    System.out.printf("|%-40s | %n", medium_task.get(2) + " (Type: 3)");
    System.out.printf("-------------------------------------------%n");
    int mediumQuest = scanner.nextInt();
    scanner.nextLine();
    
    if (mediumQuest < 1 || mediumQuest > medium_task.size()) {
      System.out.println("Invalid choice.");
      return 0;
    }

    System.out.printf("___________________________________________%n");
    System.out.printf("|%-40s | %n", "Quest: " + medium_task.get(mediumQuest - 1));
    System.out.printf("|%-40s | %n", "Difficulty: Medium");
    System.out.printf("|%-40s | %n", "Reward: 2 skill points");
    System.out.printf("___________________________________________%n");
    return 2;
  }
  
  public int hardQuest() {
    System.out.printf("-------------------------------------------%n");
    System.out.printf("|%-40s | %n", "Pick the hard quest:");
    System.out.printf("|%-40s | %n", hard_task.get(0) + " (Type: 1)");
    System.out.printf("|%-40s | %n", hard_task.get(1) + " (Type: 2)");
    System.out.printf("|%-40s | %n", hard_task.get(2) + " (Type: 3)");
    System.out.printf("-------------------------------------------%n");
    int hardQuest = scanner.nextInt();
    scanner.nextLine();

    if (hardQuest < 1 || hardQuest > hard_task.size()) {
      System.out.println("Invalid choice.");
      return 0;
    }

    System.out.printf("___________________________________________%n");
    System.out.printf("|%-40s | %n", "Quest: " + hard_task.get(hardQuest - 1));
    System.out.printf("|%-40s | %n", "Difficulty: Hard");
    System.out.printf("|%-40s | %n", "Reward: 3 skill points");
    System.out.printf("___________________________________________%n");
    return 3;
  }
}