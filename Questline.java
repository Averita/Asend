import java.util.Scanner;

public class Questline {

  private ProgressTracker tracker;
  
  public Questline(ProgressTracker tracker){
    this.tracker = tracker;
    Scanner scanner = new Scanner (System.in);

    System.out.println("Day " + tracker.getCurrentDay());

    if (!tracker.canDoQuest()) {
      System.out.println("You have already completed the maximum amount of quests for today, come back tomorrow.");
      return; //exits questline
    }
    
    // Asking the user to enter the type of task
    System.out.println("=========== TASK OPTIONS ===========");
    System.out.println("Enter the type of task you want to complete. ");
    
    //shows the options
    System.out.printf("-------------------------------------------%n");
    System.out.printf("|%-40s | %n", "Options:");
    System.out.printf("|%-40s | %n", "Mental Wellbeing");
    System.out.printf("|%-40s | %n", "Physical Health");
    System.out.printf("|%-40s | %n", "Learning");
    System.out.printf("|%-40s | %n", "Creativity");
    System.out.printf("-------------------------------------------%n");
    
    // user inputs option
    String skill = scanner.nextLine();
    
    // Program will keep asking the user the same question until the user inputs a type of stat (uses a while loop)
    while (!skill.equalsIgnoreCase("mental wellbeing") && 
           !skill.equalsIgnoreCase("physical health") && 
           !skill.equalsIgnoreCase("learning") &&
           !skill.equalsIgnoreCase("creativity")) {
      
      System.out.println("Try again");
      skill = scanner.nextLine();
    }
        
    // if mental wellbeing is inputted the program will ask the user to choose a difficulty (Harder difficulty = hard quests)
    if (skill.equalsIgnoreCase("mental wellbeing")) {
      Mental_Wellbeing mental_wellbeing = new Mental_Wellbeing();
    
      // user chooses difficulty
      System.out.println("Select: Easy, Medium, or Hard?");
      String difficulty1 = scanner.nextLine();

      // Program will keep asking the user the same question until the user inputs a type of difficulty (uses a while loop)
      while (!difficulty1.equalsIgnoreCase("easy") &&
             !difficulty1.equalsIgnoreCase("medium") &&
             !difficulty1.equalsIgnoreCase("hard")) {

        System.out.println("Try Again");
        difficulty1 = scanner.nextLine();
      }
      
      // if user picks easy, program will go to mental wellbeing sub class and gather list of easy quests in a array list 
      if (difficulty1.equalsIgnoreCase("easy")) {
        mental_wellbeing.createQuestEasy();
        int earnedPoints = mental_wellbeing.easyQuest();
        System.out.println("You earned " + earnedPoints + " skill point.");

        tracker.completeQuest(earnedPoints);
    
        // if user picks medium, program will go to mental wellbeing sub class and gather list of medium quests in a array list 
      } else if (difficulty1.equalsIgnoreCase("medium")) {
        mental_wellbeing.createQuestMedium();
        int earnedPoints = mental_wellbeing.mediumQuest();
        System.out.println("You earned " + earnedPoints + " skill points.");

        tracker.completeQuest(earnedPoints);

  
        // if user picks hard, program will go to mental wellbeing sub class and gather list of hard quests in a array list 
      } else if (difficulty1.equalsIgnoreCase("hard")) {
        mental_wellbeing.createQuestHard();
        int earnedPoints = mental_wellbeing.hardQuest();
        System.out.println("You earned " + earnedPoints + " skill points.");

        tracker.completeQuest(earnedPoints);
      }
          
      // if physical health is inputted the program will ask the user to choose a difficulty (Harder difficulty = hard quests)
    } else if (skill.equalsIgnoreCase("physical health")) {
      Physical_Health physical_health = new Physical_Health();
      
      // user chooses difficulty
      System.out.println("Easy Medium or Hard?");
      String difficulty2 = scanner.nextLine();

      // Program will keep asking the user the same question until the user inputs a type of difficulty (uses a while loop)
      while (!difficulty2.equalsIgnoreCase("easy") &&
             !difficulty2.equalsIgnoreCase("medium") &&
             !difficulty2.equalsIgnoreCase("hard")) {

        System.out.println("Try Again");
        difficulty2 = scanner.nextLine();
      }
      
      // if user picks easy, program will go to physical health sub class and gather list of easy quests in a array list 
      if (difficulty2.equalsIgnoreCase("easy")) {
        physical_health.createQuestEasy();
        int earnedPoints = physical_health.easyQuest();
        System.out.println("You earned " + earnedPoints + " skill point.");

        tracker.completeQuest(earnedPoints);
    
        // if user picks medium, program will go to physical health sub class and gather list of medium quests in a array list 
      } else if (difficulty2.equalsIgnoreCase("medium")) {
        physical_health.createQuestMedium();
        int earnedPoints = physical_health.mediumQuest();
        System.out.println("You earned " + earnedPoints + " skill points.");

        tracker.completeQuest(earnedPoints);
    
        // if user picks hard, program will go to physical health sub class and gather list of hard quests in a array list 
      } else if (difficulty2.equalsIgnoreCase("hard")) {
        physical_health.createQuestHard();
        int earnedPoints = physical_health.hardQuest();
        System.out.println("You earned " + earnedPoints + " skill points.");

        tracker.completeQuest(earnedPoints);
      }
      
      // if learning is inputted the program will ask the user to choose a difficulty (Harder difficulty = hard quests)
    } else if (skill.equalsIgnoreCase("learning")) {  
      Learning learning = new Learning();
          
      // user chooses difficulty   
      System.out.println("Easy Medium or Hard?");
      String difficulty3 = scanner.nextLine();

      // Program will keep asking the user the same question until the user inputs a type of difficulty (uses a while loop)
      while (!difficulty3.equalsIgnoreCase("easy") &&
             !difficulty3.equalsIgnoreCase("medium") &&
             !difficulty3.equalsIgnoreCase("hard")) {

        System.out.println("Try Again");
        difficulty3 = scanner.nextLine();
      }
          
      // if user picks easy, program will go to learning sub class and gather list of easy quests in a array list 
      if (difficulty3.equalsIgnoreCase("easy")) {    
        learning.createQuestEasy();
        int earnedPoints = learning.easyQuest();
        System.out.println("You earned " + earnedPoints + " skill point.");

        tracker.completeQuest(earnedPoints);
            
        // if user picks medium, program will go to learning sub class and gather list of medium quests in a array list    
      } else if (difficulty3.equalsIgnoreCase("medium")) {    
        learning.createQuestMedium();
        int earnedPoints = learning.mediumQuest();
        System.out.println("You earned " + earnedPoints + " skill points.");

        tracker.completeQuest(earnedPoints);
               
        // if user picks hard, program will go to learning sub class and gather list of hard quests in a array list  
      } else if (difficulty3.equalsIgnoreCase("hard")) {   
        learning.createQuestHard();
        int earnedPoints = learning.hardQuest();
        System.out.println("You earned " + earnedPoints + " skill points.");

        tracker.completeQuest(earnedPoints);
      }
             
      // if creativity is inputted the program will ask the user to choose a difficulty (Harder difficulty = hard quests)
    } else if (skill.equalsIgnoreCase("creativity")) { 
      Creativity creativity = new Creativity();
       
      // user chooses difficulty   
      System.out.println("Easy Medium or Hard?");
      String difficulty4 = scanner.nextLine();

      // Program will keep asking the user the same question until the user inputs a type of difficulty (uses a while loop)
      while (!difficulty4.equalsIgnoreCase("easy") &&
             !difficulty4.equalsIgnoreCase("medium") &&
             !difficulty4.equalsIgnoreCase("hard")) {

        System.out.println("Try Again");
        difficulty4 = scanner.nextLine();
      }
         
      // if user picks easy, program will go to creativity sub class and gather list of easy quests in a array list  
      if (difficulty4.equalsIgnoreCase("easy")) {  
        creativity.createQuestEasy();
        int earnedPoints = creativity.easyQuest();
        System.out.println("You earned " + earnedPoints + " skill point.");

        tracker.completeQuest(earnedPoints);
       
        // if user picks medium, program will go to creativity sub class and gather list of medium quests in a array list 
      } else if (difficulty4.equalsIgnoreCase("medium")) {
        creativity.createQuestMedium();
        int earnedPoints = creativity.mediumQuest();
        System.out.println("You earned " + earnedPoints + " skill points.");

        tracker.completeQuest(earnedPoints);
    
        // if user picks hard, program will go to creativity sub class and gather list of hard quests in a array list 
      } else if (difficulty4.equalsIgnoreCase("hard")) { 
        creativity.createQuestHard();
        int earnedPoints = creativity.hardQuest();
        System.out.println("You earned " + earnedPoints + " skill points.");

        tracker.completeQuest(earnedPoints);
      }
    }
  }
}