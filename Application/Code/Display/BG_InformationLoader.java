import java.awt.*;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

import java.util.ArrayList;

public class BG_InformationLoader{

    private BufferedImage backround;

    private Game game;
    
    private SpriteSheet ss2;
    private SpriteSheet ss3;
    private SpriteSheet ss4;
    private SpriteSheet ss5;
    
    private BufferedImage bg1;
    private BufferedImage bg2;
    private BufferedImage icons;
    private BufferedImage foreground;

    private int height = 1200;
    private int width = 800;
    private int spriteSize = 32;

    private ArrayList <String> keystroke_sequence;
    private ArrayList <Double> cooldown;
    private ArrayList <Double> remaining_cooldown;
    private ArrayList <Integer> attack_projectile = new ArrayList <Integer>();
    private ArrayList <Integer> projectile_type = new ArrayList <Integer>();
    private ArrayList <Integer> projectile_location = new ArrayList <Integer>();
    private ArrayList <Boolean> isPlayer = new ArrayList <Boolean>();
    
    public BG_InformationLoader(Game game){

        this.game = game;
        
        ss2 = new SpriteSheet(game.getBGSpriteSheet(0));
        bg1 = ss2.grabImage(1,1,height,width);

        ss3 = new SpriteSheet(game.getBGSpriteSheet(1));
        bg2 = ss3.grabImage(1,1,height,width);

        ss4 = new SpriteSheet(game.getISpriteSheet());
        icons = ss4.grabImage2(1,1,spriteSize,spriteSize);

        ss5 = new SpriteSheet(game.getFSpriteSheet());
        foreground = ss5.grabImage(1,1,height,width);   

        remaining_cooldown = game.getSkillsCooldown().getRemainingCooldown();
        cooldown = game.getSkillsCooldown().getCooldown();

        keystroke_sequence = game.getSkills().getKeystrokeSequence();

    }
    public void renderBG(Graphics g,boolean isBoss){

        if (!isBoss){
            g.drawImage(bg1,40,0,null);
        } else {
            g.drawImage(bg2,40,0,null);
        }
    }

    public void renderUI(Graphics g){
        
        //creates a black boarder because JUICEMIND for some reason has a preset size for a display which was supposed to  be 1200px by 800px
        g.setColor(Color.BLACK);
        g.fillRect(0,0,40,800);
        g.fillRect(1240,0,40,800);
        
        g.fillRect(95,15,410,75);
        g.fillRect(780,15,410,75);

        g.setColor(Color.LIGHT_GRAY);
        g.fillRect(40,130,125,280);
        
        int player_Hp = (int)(game.getPlayer().getHealth());
                
        g.setColor(Color.GREEN);
        g.fillRect(95,25,player_Hp,55);

        int Enemy_Hp = (int)(game.getCampaign().getEnemy(game.getEnemy()).getHealth());
        
        g.setColor(Color.GREEN);
        g.fillRect(790,25,Enemy_Hp,55);
        
    }
    public void renderText(Graphics g){
        g.setColor(Color.WHITE);
        g.setFont(new Font("Dialog",Font.PLAIN,14));

        g.setFont(new Font("Dialog",Font.BOLD,35));
        g.drawString("Keystroke",545,60);
        g.setFont(new Font("Dialog",Font.PLAIN,25));

        String display_keystroke = game.getChainKeystroke();

        if (display_keystroke.length() > 10){
            display_keystroke = display_keystroke.substring(display_keystroke.length() -11,display_keystroke.length() -1);
        }
        g.drawString(display_keystroke,550,110);

        g.setFont(new Font("Dialog",Font.BOLD,25));
        g.drawString(game.getCampaign().getEnemy(game.getEnemy()).getName(),780,120);
        g.drawString(game.getPlayer().getName(),45,120);
    }
    public void renderIcons(Graphics g){
        icons = ss4.grabImage(1,1,spriteSize,spriteSize);
        g.drawImage(icons,45,5,spriteSize*3,spriteSize*3,null);
        g.drawImage(icons,1140,5,spriteSize*3,spriteSize*3,null);

        for (int i = 0; i < remaining_cooldown.size(); i++){
            double r_cooldown_percent;
            int current_S_Sprite;
            r_cooldown_percent = (remaining_cooldown.get(i) / cooldown.get(i)) * 100;
            if(r_cooldown_percent >= 100) {
                current_S_Sprite = 1;
            } else if (r_cooldown_percent >= 84){
                current_S_Sprite = 2;
            } else if (r_cooldown_percent >= 68){
                current_S_Sprite = 3;
            } else if (r_cooldown_percent >= 52){
                current_S_Sprite = 4;
            } else if (r_cooldown_percent >= 36){
                current_S_Sprite = 5;
            } else if (r_cooldown_percent >= 20){
                current_S_Sprite = 6;
            } else {
                current_S_Sprite = 7;
            }
            icons = ss4.grabImage2(current_S_Sprite,2,spriteSize,spriteSize);
            g.drawImage(icons,40,(35*i)+130,spriteSize,spriteSize,null);
            g.setColor(Color.BLACK);
            g.setFont(new Font("Dialog",Font.PLAIN,15));
            g.drawString(keystroke_sequence.get(i),75,(35*i)+150);
        }

    }
    public void renderAttack(Graphics g){
        for (int i = attack_projectile.size() -1; i >= 0; i--){
            if (isPlayer.get(i)){
                if (projectile_location.get(i) < 1000){
                    icons = ss4.grabImage2(attack_projectile.get(i),3,spriteSize,spriteSize);
                    g.drawImage(icons,projectile_location.get(i),500,spriteSize*5,spriteSize*5,null);
                    projectile_location.set(i, projectile_location.get(i) + 30);
                } else {
                    attack_projectile.remove(i);
                    projectile_type.remove(i);
                    projectile_location.remove(i);
                    isPlayer.remove(i);
                }
            
            } else {
                if (projectile_location.get(i) > 100){
                                        System.out.println("check"+i+attack_projectile+projectile_location+isPlayer);
                    icons = ss4.grabImage2(attack_projectile.get(i),(game.getEnemy() + 4),spriteSize,spriteSize);
                    g.drawImage(icons,projectile_location.get(i),500,spriteSize*5,spriteSize*5,null);
                    projectile_location.set(i, projectile_location.get(i) - 30);
                } else {
                    attack_projectile.remove(i);
                    projectile_type.remove(i);
                    projectile_location.remove(i);
                    isPlayer.remove(i);
                }
            }
        }

    }
    public void addProjectile(int s,int status_infliction,boolean isPlayer){
        System.out.println("projectile spawn");
        attack_projectile.add(s + 1);
        projectile_type.add(status_infliction);
        this.isPlayer.add(isPlayer);
        if (isPlayer){
            projectile_location.add(100);
        } else {
            projectile_location.add(1000);
        }
    }
    
    public void renderForeground(Graphics g){
        g.drawImage(foreground,40,-30,null);
    }
}