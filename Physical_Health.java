public class Physical_Health extends Quest {
  
  public Physical_Health() {
    super();
  }

  public void createQuestEasy() {
    easy_task.add("Stretch for 10 minutes");
    easy_task.add("10 pushups and 15 squats, 30 second dead hang");
    easy_task.add("Go for a 20 minute walk");
  }

  public void createQuestMedium() {
    medium_task.add("High intensity interval training for 15 minutes");
    medium_task.add("25 push ups,  30 squats,  5 pull ups");
    medium_task.add("40 minute walk");
  }

  public void createQuestHard() {
    hard_task.add("High intensity interval training for 30 minutes");
    hard_task.add("Full push or pull day");
    hard_task.add("4km run");
  }
}