import java.awt.Graphics;
import java.awt.image.BufferedImage;

// gives extra stats to player
public class Player extends Charater{

    private BufferedImage player;

    // constructor for creating the player
    public Player(String name,double HP, double DPS, double AGI, Game game){
        // initialize player base stats
        this.HP = HP;  
        this.DPS = DPS;  
        this.AGI = AGI;  
        
        this.name = name;  
        currentSprite = 0;

        // loads player sprite
        ss = new SpriteSheet(game.getCSpriteSheet());
        player = ss.grabImage(1,1,spriteSize,spriteSize);

    }
    // sets the player hp
    public void setHealth(double newHP){
        HP = newHP;
    }
    // sets the player damage
    public void setDamage(double newDPS){
        DPS = newDPS;
    }
    // sets the player speed
    public void setSpeed(double newAGI){
        AGI = newAGI;
    }
    // renders the player sprite
    public void render(Graphics g){
        passingTime++;
        // forward animation
        if (passingTime >= timePerSprite){
            if (spriteForwardCycle){
                currentSprite++;
              
                // reverse at end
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
        // grabs current animation frame and draws player sprite
        player = ss.grabImage(currentSprite,1,spriteSize,spriteSize);
        g.drawImage(player,100,320,spriteSize*5,spriteSize*5,null);
    }
    @Override
    public double getHealth(){
        return HP;
    }
    // reduces player hp
    public void reduceHealth(double damage){
        HP = HP - damage;
    }
    @Override
    public String getName(){
        return name;
    }

}
