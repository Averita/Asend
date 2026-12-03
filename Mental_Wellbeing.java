public class Mental_Wellbeing extends Quest {
  
  public Mental_Wellbeing() {
    super();
  }
  
  public void createQuestEasy() {
    easy_task.add("Write 1 thing you’re grateful for");
    easy_task.add("Do square breathing for 4 minutes");
    easy_task.add("No phone for ten minutes");
  }

  public void createQuestMedium() {
    medium_task.add("Journal for 15 minutes");
    medium_task.add("Meditate for 10 minutes");
    medium_task.add("No phone for 30 minutes");
  }

  public void createQuestHard() {
    hard_task.add("Journal for 30 minutes");
    hard_task.add("Meditate for 15 minutes");
    hard_task.add("No phone for 1.5 hours");
  }
}