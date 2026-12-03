//file tracks the current day, whether a quest was completed today, and total poitns
public class ProgressTracker {
  
  private int currentDay;
  private int questsDoneToday;
  private int totalSkillPoints;
  private int maxQuestsPerDay = 3;

  public ProgressTracker() { //constructor
    currentDay = 1; 
    totalSkillPoints = 0;
    questsDoneToday = 0;
  }

  public int getCurrentDay() {
    return currentDay;
  }

  public int getQuestsDoneToday() {
    return questsDoneToday;
  }

    public int getTotalSkillPoints() {
    return totalSkillPoints;
  }

   //Method to deduct skill points in order to upgrade in the skill tree
   public void deductSkillPoints(int skillPointsNeeded) {
      if (skillPointsNeeded > totalSkillPoints) {
         System.out.println("Sorry but you do not have enough skill points.");
      } else {
         totalSkillPoints -= skillPointsNeeded;
         System.out.println("You have " + totalSkillPoints + " skill points left");
      }
   }

  public boolean canDoQuest() {
    return questsDoneToday < maxQuestsPerDay;
  }

  public void completeQuest(int pointsEarned) {
    totalSkillPoints += pointsEarned;
    questsDoneToday++;
  }

  public void nextDay() {
    currentDay++;
    questsDoneToday = 0;
  }

  public void printProgress() {
    System.out.println("Day: " + currentDay);
    System.out.println("Total skill points: " + totalSkillPoints);
    System.out.println("Quests completed today: " + questsDoneToday + " / " + maxQuestsPerDay);
  }

  //save load progress method
  public void loadProgress(int day, int questsToday, int skillPoints) {
    currentDay = day; 
    questsDoneToday = questsToday;
    totalSkillPoints = skillPoints;
  }

  //spend skill points for skill tree
  public boolean spendSkillPoint() {
    if (totalSkillPoints > 0) {
      totalSkillPoints--;
      return true;
    }
    return false;
  }
  

}