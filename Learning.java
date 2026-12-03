public class Learning extends Quest {
  
  public Learning(){
    super();
  }
  
  public void createQuestEasy() {
    easy_task.add("Study for 30 minutes");
    easy_task.add("Read 2 chapters of a book");
    easy_task.add("Complete 5 practice questions");
  }

  public void createQuestMedium() {
    medium_task.add("Study for 1 hour");
    medium_task.add("Read 4 chapters in a book");
    medium_task.add("Complete 10 difficult practice problems");
  }

  public void createQuestHard() {
    hard_task.add("Study for 2 hours");
    hard_task.add("Read 6 chapters of a book");
    hard_task.add("Complete a practice test");
  }
}