//SkillTree.java manages all stats
/*
1. Method to display all skills, their levels and how much they cost to upgrade
2. Method to return the amount of skill points 
3. Methods to add skill points to skills
4. Method to allow user to respec 
**/
import java.util.InputMismatchException;
import java.util.Scanner;

public class SkillTree {
   //Initializing all the instance variables that will be used in the program
   private int strength;
   private int speed;
   private int health;
   private boolean needInput;
   private int numberOfLevels;
   private int skillPointsNeeded;
   private ProgressTracker tracker;

   //Initializing the scanner
   private Scanner scanner = new Scanner(System.in);
  
   public SkillTree(ProgressTracker tracker) { //Constructor to initialize variables
      this.tracker = tracker;
      strength = 0;
      speed = 0; 
      health = 0;
      needInput = true;
      numberOfLevels = 0;
      skillPointsNeeded = 0;
   }

   //Method to add skill points into the character's strength (how much damage they do)
   public void addStrength() {
     needInput = true;
      System.out.println("How many levels do you want to increase your strength by? Each level takes 2 skill points.");
      while (needInput) { //While loop with try-catch block in it in case the user inputs a string
         try {
            numberOfLevels = scanner.nextInt();
            needInput = false;
         } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please input an integer.");
            scanner.nextLine(); //Clears what is being stored in the scanner.
         }
      }
      skillPointsNeeded = numberOfLevels * 2;
    if (purchaseSkill(skillPointsNeeded)) {
     strength += numberOfLevels;
    }
   }

   //Method to add skill points into the character's speed (how fast they attack)
   public void addSpeed() {
     needInput = true;
      System.out.println("How many levels do you want to increase speed by? Each level takes 2 skill points.");
      while (needInput) { //While loop with try-catch block in it in case the user inputs a string
         try {
            numberOfLevels = scanner.nextInt();
            needInput = false;
         } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please input an integer.");
            scanner.nextLine(); //Clears what is being stored in the scanner.
         }
      }
      skillPointsNeeded = numberOfLevels * 2;
     if (purchaseSkill(skillPointsNeeded)) {
     speed += numberOfLevels;
    }
   }
       
   //Method to add skill points into the character's health (how much health they have)
   public void addHealth() {
     needInput = true;
      System.out.println("How many do you want to increase your health by? Each level takes 2 skill points.");
      while (needInput) { //While loop with try-catch block in it in case the user inputs a string
         try {
            numberOfLevels = scanner.nextInt();
            needInput = false;
         } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please input an integer.");
            scanner.nextLine(); //Clears what is being stored in the scanner.
         }
      }
      skillPointsNeeded = numberOfLevels * 2;
     if (purchaseSkill(skillPointsNeeded)) {
     health += numberOfLevels;
     }
   }

  public boolean purchaseSkill(int cost) {
    if (tracker.getTotalSkillPoints() >= cost) {
    tracker.deductSkillPoints(cost);
      return true;
    } else {
      System.out.println("Not enough skill points");
      return false;
    }
  }
      

   public void openSkillTree() {
    boolean exit = false;
     while(!exit) {
      System.out.printf("|====== SKILL TREE ======| %n");
      System.out.printf("| %-16s | %-3s | %n", "Skill Points: ", + tracker.getTotalSkillPoints());
      System.out.printf("|========================| %n");
      System.out.printf("| %-2s | %-17s | %n", "1.", "Strength: " + strength);
      System.out.printf("| %-2s | %-17s | %n", "2.", "Speed: " + speed);
      System.out.printf("| %-2s | %-17s | %n", "3.", "Health: " + health);
      System.out.printf("| %-2s | %-17s | %n", "4.", "Exit");
      System.out.printf("|========================| %n");
       
         int choice = getValidInt("Choose an option (1-4)");
         switch (choice) {
            case 1:
               addStrength();
               break;
            case 2:
               addSpeed();
               break;
            case 3:
               addHealth();
               break;
            case 4:
                 exit = true;
               break;
            default:
               System.out.println("Invalid choice. Try again!");
      } 
     }
   }

  private int getValidInt(String prompt) {
    while(true) {
      System.out.println(prompt);
      try {
        return scanner.nextInt();
      } catch (InputMismatchException e) {
        System.out.println("Invalid input. Please enter a number.");
        scanner.nextLine();
      }
    }
  }

  //getters for save file
  public int getStrength() {
    return strength;
  }
  public int getSpeed() {
    return speed;
  }
  public int getHealth() {
    return health;
  }

  //load support
  public void loadStats(int str, int spd, int hp) {
    strength = str;
    speed = spd;
    health = hp;
  }
}