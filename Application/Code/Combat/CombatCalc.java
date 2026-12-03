import java.util.ArrayList;

public class CombatCalc{
    private Game game;
    private int enemy_index = 0;
    public CombatCalc(Game game){
        this.game = game;
    }
    //method to allow playes to damage enemy
    public void doDamage(int i,ArrayList <Double> damage, int set_enemy){
        game.getCampaign().getEnemy(set_enemy).reduceHealth(damage.get(i));
    }
    public void doHealing(int i,ArrayList <Double> healing){
        game.getPlayer().reduceHealth((healing.get(i))*-1);
    }
    //method to allow enemies to damage the player
    public void enemyDoDamage(int i,ArrayList <Double> damage){
        game.getPlayer().reduceHealth(damage.get(i));
    }
    public void enemyDoHealing(int i,ArrayList <Double> healing, int set_enemy){
        game.getCampaign().getEnemy(set_enemy).reduceHealth((healing.get(i))*-1);
        System.out.println("heal");
    }
    public void setCurrentEnemy(int enemy_index){
        this.enemy_index = enemy_index;
    }
}