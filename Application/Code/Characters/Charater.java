import java.awt.Graphics;
import java.awt.image.BufferedImage;

// base stats for the character (player)
public abstract class Charater{
    public abstract double getHealth();
    public abstract String getName();

    protected String name; // name
    protected double HP; // health
    protected double DPS; // damage per second
    protected double AGI; // speed

    
    protected int currentSprite; // sprite of the character
    protected int timePerSprite = 12; // number of ticks for each sprite
    protected int passingTime = 12; // tracking time spent on character sprite
    protected boolean spriteForwardCycle = true; // controls animation of character

    protected SpriteSheet ss; // contains animation frames
    protected int spriteSize = 64; // size of character
}