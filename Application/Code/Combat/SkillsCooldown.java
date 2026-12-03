import java.util.ArrayList;
import java.util.*;

// a superclass that manages cooldowns for the player and enemy
public class SkillsCooldown{

    // game tick per second
    final double TPS = 60.0;

    
    private static int period_reset = 25; // number of ticks before keystroke resets
    private String chain_keystroke = ""; // chain of keystrokes entered by the player
    private long timer = 100; // a timer which counts tisk since the last key pressed
    private ArrayList <Double> cooldown = new ArrayList <Double>(); // player skill base cooldown duration
    private ArrayList <Double> e_cooldown = new ArrayList <Double>(); // enemy skill base cooldown duration
    private ArrayList <Double> remaining_cooldown = new ArrayList <Double>(); // player skill remaining cooldown time
    private ArrayList <Double> e_remaining_cooldown = new ArrayList <Double>(); // enemy skill remaining cooldown time

    // reference to the main game
    private Game game;

    // constructor 
    public SkillsCooldown(Game game){
        this.game = game;
    }

    // updates all cooldown timers
    public void active_cooldown(){

        // player skill cooldowns
        for (int i = 0; i < remaining_cooldown.size(); i++){

            // reduces player cooldown over time
            if (remaining_cooldown.get(i) > 0){
                remaining_cooldown.set(i,remaining_cooldown.get(i)-1/TPS);

              // player reuses skill when cooldown ends
            } else if (remaining_cooldown.get(i) <= 0){
                game.getSkills().setActive(i,true);
            }
        }

        // enemy skill cooldowns
        for (int j = 0; j < e_remaining_cooldown.size(); j++){

            // reduces enemy cooldown over time
            if (e_remaining_cooldown.get(j) > 0){
                e_remaining_cooldown.set(j,e_remaining_cooldown.get(j)-1/TPS);

              // enemy reuses skill when cooldown ends
            } else if (e_remaining_cooldown.get(j) <= 0){
                game.getEnemySkills().setActive(j,true);
            }
        }
        
    }

    // This automatically clears keystroke input when player pauses for a while
    public long refresh(){

        // count time since last keystroke
        if (timer < period_reset){
            timer++;

          // resets keystrokes after player pauses inputting keystrokes for a while
        } else if (timer >= period_reset){
            game.getSkills().resetKeystroke(chain("reset"));
        }
        return timer;
    }
    // updates the keystroke chain
    public String chain(String user_keystroke){

        // reset combo chain
        if (user_keystroke.equals("reset")){
            chain_keystroke = "";

          // add key and reset timer
        } else{
            chain_keystroke = chain_keystroke + user_keystroke;
            timer = 0;
        }           
        return chain_keystroke;
        
    }
    // registers a new enemy skill cooldown
    public void add_cooldown(double fixed_cooldown){
        this.cooldown.add(fixed_cooldown);
        this.remaining_cooldown.add(0.0);
    }
    public void add_e_cooldown(double fixed_cooldown){
        this.e_cooldown.add(fixed_cooldown);
        this.e_remaining_cooldown.add(fixed_cooldown);
    }
    // starts a cooldown for a skill
    public void startCooldown (int skill_index, boolean is_player){
        if (is_player){
            remaining_cooldown.set(skill_index, cooldown.get(skill_index));
        }else{
            e_remaining_cooldown.set(skill_index, e_cooldown.get(skill_index));
        }
    }
    public ArrayList <Double> getRemainingCooldown (){
        return remaining_cooldown;
    }
    public ArrayList <Double> getCooldown (){
        return cooldown;
    }
}