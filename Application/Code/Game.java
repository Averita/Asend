import java.awt.*;
import java.awt.event.*;
import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.BufferStrategy;

import javax.swing.JFrame;
import java.io.IOException;

// Main game class
public class Game extends Canvas implements Runnable, KeyListener{

    //sets hight and width of canvas
    private static final long serialVersionUID = 1L;
    public static final int height = 1200;
    public static final int width = 800;
    public static final int scale = 3;

    /*
    Keystroking System
    __________________
    Abilities are used upon entering letters in a sequence.
    Using a skill will do damage or heal the player, and will go on cooldown afterward.
    Keystrokes can be chained together and multiple skills can be used together.
    After a certain duration after keys are not pressed, the combo will break.
    
    */

    //the current key that the user inputs
    private String user_keystroke = "";
    //the remembered chain of consecutive inputs
    private String chain_keystroke = "";
    //the tick rate of the game
    private long tick_rate;
    //set game running to false
    private boolean running = false;
    private Thread thread;

    //initializes the buffer images, which are the sprite sheets
    private BufferedImage image = new BufferedImage(width,height,BufferedImage.TYPE_INT_RGB);
    private BufferedImage spriteSheet = null;
    private BufferedImage spriteSheet2 = null;
    private BufferedImage spriteSheet3 = null;
    private BufferedImage spriteSheet4 = null;
    private BufferedImage spriteSheet5 = null;

    //initializes objects for files
    private Player player;
    private EnemySkills e_skills;
    private Campaign campaign;
    private Skills skills;
    private SkillsCooldown skills_cooldown;
    private CombatCalc combat_calc;
    private BG_InformationLoader bg_information_loader; 

    //temp code, should be set in campaign
    private int set_enemy =1;

    //loading priority order
    public void init(){

        BufferedImageLoader loader = new BufferedImageLoader ();

        //loads the spritesheets
        spriteSheet = loader.loadImage("/AsendSpriteSheet.png");
        spriteSheet2 = loader.loadImage("/BG1.png");
        spriteSheet3 = loader.loadImage("/BG2.png");
        spriteSheet4 = loader.loadImage("/Icons.png");
        spriteSheet5 = loader.loadImage("/Foreground.png");

        //loads the objects of the game
        skills_cooldown = new SkillsCooldown(this);
        skills = new Skills(this);
        player = new Player ("Tyler LMAO",20,1,1,this);
        e_skills = new EnemySkills(this);
        bg_information_loader = new BG_InformationLoader(this); 

        // campaign setup
        campaign = new Campaign(this);
        campaign.createEnemy();
        campaign.createSkills();
        campaign.getEnemy(set_enemy).setEnemy(set_enemy);

        //loads up combat calculations
        combat_calc = new CombatCalc(this);
        
    }

    //method the start the game
    private synchronized void start(){
        if(running)
            return;
        
        running = true;
        thread = new Thread(this);
        thread.start();
        
    }
    // method to stop the game
    private synchronized void stop(){
        if(!running)
            return;
        
        running = false;
        try{
            thread.join();
        } catch (InterruptedException e){
            e.printStackTrace();
        }
        System.exit(1);
        
    }
    
    //when the game runs
    public void run() {

        //load all objects
        init();

        //Sets up delta time
        final double TPS = 60.0;
        double ns = 1000000000.0 / TPS;
        long time = System.currentTimeMillis();
        long last_time = System.nanoTime();
        long now = 0;
        double delta = 0;
        int tick_count = 0;
        int render_count = 0;
        
        while(running){

            now = System.nanoTime();
            delta += (now - last_time) / ns;
            last_time = now;

            if(delta >= 1){
                tick();
                tick_count++;
                delta--;   
                render_count++;
            }
            render(tick_count);
        }
        stop();
    }
    // draws everything on screen (characters and background)
    public void render(int tick_count){
        BufferStrategy bs = this.getBufferStrategy();
        if (bs == null){
           createBufferStrategy(3);
            return;
        }

        Graphics g = bs.getDrawGraphics();

            //clears the Backround
            g.clearRect(0,0,width * scale ,height * scale);

        
            bg_information_loader.renderBG(g,true);
            bg_information_loader.renderForeground(g);

            player.render(g);
            campaign.getEnemy(set_enemy).render(g);

            bg_information_loader.renderAttack(g);
            bg_information_loader.renderUI(g);
            bg_information_loader.renderIcons(g);
            bg_information_loader.renderText(g);

            
        g.dispose();
        bs.show();
    }
    public void tick(){
        //timer before keystroke combos reset
        tick_rate = skills_cooldown.refresh();
        //timer to allow cooldown to reset
        skills_cooldown.active_cooldown();
        //timer to allow enemys to attack
        campaign.getEnemy(set_enemy).enemyAttack();
        
    }
    // handles key stroke chaining
    public void keyPressed(KeyEvent e) {
            user_keystroke = String.valueOf(e.getKeyChar());  
            chain_keystroke = skills_cooldown.chain(user_keystroke);
            skills.activate(chain_keystroke);  
    }
    public void keyReleased(KeyEvent e) {
        //
    }
    public void keyTyped(KeyEvent e) {
        //
    }
    
    public static void main(String[] args) {
        Game game = new Game();

        // sets the size of the canvas
        game.setPreferredSize(new Dimension(scale * width,scale* height));
        game.setMaximumSize(new Dimension(scale * width,scale* height));
        game.setMinimumSize(new Dimension(scale * width,scale* height));
        
        JFrame frame = new JFrame ("Game Start");

        // create window
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // input setup
        game.addKeyListener(game);
        game.setFocusable(true);
        game.requestFocus();
        game.setFocusTraversalKeysEnabled(false);

        // starts the game
        game.start();
    }

    //returns spritesheets
    public BufferedImage getCSpriteSheet(){
        return spriteSheet;
    }
    //returns spritesheets
    public BufferedImage getBGSpriteSheet(int backround_num){
        if (backround_num == 0){
            return spriteSheet2;
        } else {
            return spriteSheet3;
        }
    }
    //returns spritesheets
    public BufferedImage getISpriteSheet(){
        return spriteSheet4;
    }
    //returns spritesheets
    public BufferedImage getFSpriteSheet(){
        return spriteSheet5;
    }
    //returns player
    public Player getPlayer(){
        return player;
    }
    //returns the campeign
    public Campaign getCampaign(){
        return campaign;
    }
    //returns the skills
    public Skills getSkills(){
        return skills;
    }
    //returns the skills cooldowns
    public SkillsCooldown getSkillsCooldown(){
        return skills_cooldown;
    }
    //return the combat calculations
    public CombatCalc getCombatCalc(){
        return combat_calc;
    }
    //return the enemy skills
    public EnemySkills getEnemySkills(){
        return e_skills;
    }
    // return render
    public BG_InformationLoader getBgInformationLoader(){
        return bg_information_loader;
    }
    //return the current enemy
    public int getEnemy(){
        return set_enemy;
    }
    //return the current chain keystroke
    public String getChainKeystroke(){
        return chain_keystroke;
    }
    //sets the enemy
    public void setEnemy(int set_enemy){
        this.set_enemy = set_enemy;
    }

}