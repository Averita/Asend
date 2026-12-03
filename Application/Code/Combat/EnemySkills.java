import java.util.ArrayList;

// super class that manages enemy/player skills
public class EnemySkills{

    private ArrayList <String> skill; // skill name
    private ArrayList <Double> damage; // damage of the skill
    private ArrayList <Double> cooldown; // cooldown of the skill
    private ArrayList <Integer> status_infliction ; // status (0 = damage skill, 1 = heal skill)
    private ArrayList <Boolean> onCooldown; // if the cooldowns avalable
    private ArrayList <Integer> enemy; // the specific enemy

    // Used to randomly skip the skills
    private double spreadInterval = 0;

    // game object
    private Game game;

    // constructor
    public EnemySkills(Game game){
        this.skill = new ArrayList <String>();
        this.damage = new ArrayList <Double>();
        this.cooldown = new ArrayList <Double>();
        this.status_infliction = new ArrayList <Integer>();
        this.onCooldown = new ArrayList <Boolean>();
        this.enemy = new ArrayList <Integer>();

        this.game = game;
    }
    public void activate(int enemy_index){
        //loops for the amount of skills that there are
        for (int i = 0; i < skill.size(); i++){
            //if skill corisponds with enemy
            if(enemy_index == enemy.get(i) - 1){
                //if skill is off cooldown
                 if (onCooldown.get(i)){

                     //skill is now on cooldown
                    onCooldown.set(i,false);  

                    //if skill does damage
                    if (status_infliction.get(i) == 0){
                        game.getCombatCalc().enemyDoDamage(i,damage);
                    //if skill does healing
                    } else if (status_infliction.get(i) == 1){
                        game.getCombatCalc().enemyDoHealing(i,damage,game.getEnemy()); 
                    //if skill doesn't inflict any mentioned status effect
                    } else { //default case
                        game.getCombatCalc().enemyDoDamage(i,damage);
                    }

                    //console, checks if enemy uses a skill
                    game.getBgInformationLoader().addProjectile(i,status_infliction.get(i),false);
                    System.out.println("e reduce check");

                    //randomly skips a skill
                    game.getSkillsCooldown().startCooldown(i,false);
                    spreadInterval = (int)(Math.random() * 2); 
                    i += spreadInterval;
                     
                    //prevent out of bounds errors
                    if (i > skill.size()){
                        i = skill.size();
                    }

                    //console, checks if enemy skipped a skill
                    System.out.println(spreadInterval);
                
                } 
            }
        }
    }
    // constructor which initalizes enemy skills (name, damage, cooldown, attack type, enemy attached to)
    public void addSkill(String skill,double damage,double cooldown,int status_infliction, int enemy){
        this.skill.add(skill);
        this.damage.add(damage);
        this.cooldown.add(cooldown);
        this.status_infliction.add(status_infliction);
        this.enemy.add(enemy);
        this.onCooldown.add(false); //makes sure all skills are on cooldown when enemy spawns in
        game.getSkillsCooldown().add_e_cooldown(cooldown); //sets the cooldowns in enemy skills in SkillsCooldown class
    }
    // sets the skill to on or off cooldown
    public void setActive(int skill_interger,boolean isActive){
        onCooldown.set(skill_interger,isActive);
    }
}