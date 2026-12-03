import java.util.ArrayList;

// handles skills based on the keyboard input sequences
public class Skills{

    private ArrayList <String> skill; // skill name
    private ArrayList <String> keystroke_sequence; // keystroke sequence to activate the skill
    private ArrayList <Double> damage; // damage or healing of the skill
    private ArrayList <Double> cooldown; // cooldown of the skill
    private ArrayList <Integer> status_infliction; // effect type (0 = damage, 1 = heal and default)
    private ArrayList <Boolean> active; // determining whether the skill is usable

    // tracks the current keystroke
    private ArrayList <String> detected_keystroke;

    // length of the keystroke
    private int keystroke_length;

    // reference to the main game instance
    private Game game;

    // constructor
    public Skills(Game game){
        this.skill = new ArrayList <String>();
        this.keystroke_sequence = new ArrayList <String>();
        this.detected_keystroke = new ArrayList <String>();
        this.damage = new ArrayList <Double>();
        this.cooldown = new ArrayList <Double>();
        this.status_infliction = new ArrayList <Integer>();
        this.active = new ArrayList <Boolean>();

        this.game = game;
    }
    // Attempts to activate the skills (depending what the cooldown is) using keystroke chain
    public void activate(String chain_keystroke){

        // loop through all skills
        for (int i = 0; i < skill.size(); i++){

        // add the most recent key to the detected keystroke
        detected_keystroke.set(i,detected_keystroke.get(i) + String.valueOf(chain_keystroke.charAt(chain_keystroke.length() -1)));
            // if the skill matches the length of 
            if ( detected_keystroke.get(i).length() <= keystroke_sequence.get(i).length() && detected_keystroke.get(i).equals(keystroke_sequence.get(i).substring(0,detected_keystroke.get(i).length()))){

                // skill must be active to trigger
                if (active.get(i)){

                    // if full combo match
                    if (detected_keystroke.get(i).equals(keystroke_sequence.get(i))){

                        // disable skill and trim detected input
                        active.set(i,false);
                        detected_keystroke.set(i,detected_keystroke.get(i).substring(1));

                        int set_enemy = game.getEnemy();

                        // apply skill effect for damage
                        if (status_infliction.get(i) == 0){
                            game.getCombatCalc().doDamage(i,damage,set_enemy); 
                            game.getBgInformationLoader().addProjectile(i,status_infliction.get(i),true);

                          // apply skill effect for heals
                        } else if (status_infliction.get(i) == 1){
                            game.getCombatCalc().doHealing(i,damage); 
                        } else { //default case (damage)
                            game.getCombatCalc().doDamage(i,damage,set_enemy); 
                        }

                        // output
                        System.out.println("reduce check");

                        // start cooldown of the skill
                        game.getSkillsCooldown().startCooldown(i,true);
                    }      
                }
            
            } else {
                //
                detected_keystroke.set(i,detected_keystroke.get(i).substring(1));
            }
        }
        
    }
    // resets keystrokes for all skills 
    public void resetKeystroke(String reset){
        for (int i = 0; i < skill.size(); i++){
            detected_keystroke.set(i,reset);
        }
    }
    // a constructor that adds a new player skill
    public void addSkill(String skill,String keystroke_sequence,double damage,double cooldown,int status_infliction){
        this.skill.add(skill);
        this.keystroke_sequence.add(keystroke_sequence);
        this.damage.add(damage);
        this.cooldown.add(cooldown);
        this.status_infliction.add(status_infliction);

        // intitialize detected input and avaliability 
        this.detected_keystroke.add("");
        this.active.add(true);

        // register cooldown
        game.getSkillsCooldown().add_cooldown(cooldown);
    }
    // sets a skill active state
    public void setActive(int skill_interger,boolean isActive){
        active.set(skill_interger,isActive);
    }
    public ArrayList <String> getKeystrokeSequence(){
        return keystroke_sequence;
    }
}