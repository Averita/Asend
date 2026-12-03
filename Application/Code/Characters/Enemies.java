import java.awt.Graphics;
import java.awt.image.BufferedImage;

// base stats for the enemy 
public class Enemies extends Charater{

    private BufferedImage enemy; // current sprite for enemy
    private EnemyBlueprint info; // contains enemy stats
    
    private long timer = 0; // timer used to control attack intervals
    private Game game; // reference to main game

    private int current_enemy; // enemy identifier in the sprite sheet
    private double intervalSpread; // spread value for attack timing

    // constructor which creates an enemy from a blueprint
    public Enemies(EnemyBlueprint info, Game game){
        this.info = info;
        this.game = game;

        // initialize enemy base stats
        this.HP = info.getHP();
        this.name = info.getName();

        // load enemy sprite sheet
        ss = new SpriteSheet(game.getCSpriteSheet());
        enemy = ss.grabImage(1,1,spriteSize,spriteSize);
    }
    // renders the enemy and updates its animation
    public void render(Graphics g){
        passingTime++;
        if (passingTime >= timePerSprite){

            // forward animation
            if (spriteForwardCycle){
                currentSprite++;

                // reverse animation
                if (currentSprite > 6){
                    currentSprite = 5;
                    spriteForwardCycle = false;
                }  
              // backwards animation
            } else {
                currentSprite--;

                // reverse again at start
                if (currentSprite < 1){
                    currentSprite = 2;
                    spriteForwardCycle = true;
                }
            }
            passingTime = 0;
        }
        // grab current animation frame
        enemy = ss.grabImage(currentSprite,current_enemy,spriteSize,spriteSize);
        g.drawImage(enemy,850,320,spriteSize*5,spriteSize*5,null);
    }
    // reduces enemy hp (changes if hp = 0)
    public void reduceHealth(double damage){
        HP = HP - damage;
        System.out.println("HP reduced");

        // transitions to next phase depending what enemy it is
        if (HP < 1){
            if (info.getPhase() > 1){
                nextPhaze();
            }
        }
    }
    // controls enemy attack system
    public void enemyAttack(){
        if (timer < info.getAttackIntervals()){
            timer++;
        } else if (timer >= info.getAttackIntervals()){
            timer = 0;
            // triggers enemy skills
            game.getEnemySkills().activate(current_enemy-2);
        }
        
    }
    @Override
    public double getHealth(){
        return HP;
    }
    @Override
    public String getName(){
        return name;
    }
    // sets the enemy image/sprite
    public void setEnemy(int enemy_index){
        current_enemy = enemy_index + 2;
        enemy = ss.grabImage(1,current_enemy,spriteSize,spriteSize);
    }
    // advances to the next enemy
    public void nextPhaze(){
        // loads the next enemy phase
        game.getCampaign().getEnemy(current_enemy-1).setEnemy(current_enemy-1);
        game.setEnemy(current_enemy-1);
    }
    // sets a spread value for attack interval
    public void setSpread(double intervalSpread){
        this.intervalSpread = intervalSpread;
    }


}
