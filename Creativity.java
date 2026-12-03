public class Creativity extends Quest {

  public Creativity() {
    super();
  }

  public void createQuestEasy() {
    easy_task.add("Take an interesting photo");
    easy_task.add("Write a paragraph");
    easy_task.add("Make 2 origamis");
  }

  public void createQuestMedium() {
    medium_task.add("Draw a small picture");
    medium_task.add("Write a short story or poem");
    medium_task.add("Cook or bake a new recipe");
  }

  public void createQuestHard() {
    hard_task.add("Practice an instrument");
    hard_task.add("Draw a challenging picture");
    hard_task.add("Write a detailed blog post online");
  }
}