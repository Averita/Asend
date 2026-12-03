import java.util.ArrayList;

// controls the structure of the game
public class Campaign{

    private ArrayList <Enemies> list_enemies; // active enemies spawned
    private ArrayList <EnemyBlueprint> enemy_blueprint; // used to create enemies
    private Game game; // reference of main game

    // constructor. campaign manager
    public Campaign (Game game){

        this.game = game;
        
        enemy_blueprint = new ArrayList <EnemyBlueprint>();
        list_enemies = new ArrayList <Enemies>();
    }
    // creates all blueprints of enemy
    public void createEnemy (){
/*
Enemy Builder
_____________
Each enemy is created here
*/
        enemy_blueprint.add(new EnemyBlueprint("Class <ichi> R1 `Desert Phantom",20,60,1)); // This player is lvl 1
        enemy_blueprint.add(new EnemyBlueprint("Class <ichi> R1 Yellow Mirrage",100,500,1)); // 2.5x stat lvl 10
        enemy_blueprint.add(new EnemyBlueprint("Class <ichi> R2 Six Shooter",50,200,1)); // 5x stat lvl 20
        enemy_blueprint.add(new EnemyBlueprint("Class <ichi> R3 Lasso of the West",20,100,1)); // 7.5x stat lvl 30
        enemy_blueprint.add(new EnemyBlueprint("Class <ni> R1 The Last Sheriff",20,100,3)); // 10x stat lvl 40
        enemy_blueprint.add(new EnemyBlueprint("Class <ni> R1 The l@$+ ■h■■iff",20,100,2)); // 10x stat lvl 40
        enemy_blueprint.add(new EnemyBlueprint("Class <ni> R1 The last Sheriff REBORN",20,100,1)); // 10x stat lvl 40

        spawn(0);
        spawn(1);
        spawn(2);
        spawn(3);
        spawn(4);
        
    }
    public void createSkills (){
/*
Skill Builder
_____________
Each value and augement corrisponds with a set values. 
Name, Damage, Cooldown (/s), Status Infliction, and Enemy

For players its the same, besides the absent enemy value as there is only one player
*/
        // Desert Phantom's abilities |quick firing enemy. Chip damage and keeps the presure on healing|
        game.getEnemySkills().addSkill("Fury Swipes",0.1,0.5,0,1);
        game.getEnemySkills().addSkill("Double Kick",0.3,3,0,1);
        game.getEnemySkills().addSkill("Elbow Jab",0.5,5,0,1);
        game.getEnemySkills().addSkill("Hack and Slash",2,7,0,1);
        game.getEnemySkills().addSkill("Obey the Rule of the Outlaws",15,30,0,1);

        // Yellow Mirrage's abilities |high health mid damage unit. Wall of HP to go through|
        game.getEnemySkills().addSkill("Headbutt",5,5,0,2);
        game.getEnemySkills().addSkill("Rising Knee",3,10,0,2);
        game.getEnemySkills().addSkill("Heavy Slam",5,20,0,2);
        game.getEnemySkills().addSkill("Colossal Blow",7,30,0,2);
        game.getEnemySkills().addSkill("Hydras Last Stance",30,20,1,2); //should be healing bugged

        // Six Shooter's abilities |relavively squishy. High damage. As time passes, he will use more of his arsenal before. Don't kill him in 60's and you will die|
        game.getEnemySkills().addSkill("Mark and Bullseye",8,5,0,3);
        game.getEnemySkills().addSkill("Seeker Suppress Fire",3,10,0,3);
        game.getEnemySkills().addSkill("Heavy Downpour",12,20,0,3);
        game.getEnemySkills().addSkill("Siege of the Grand Canyon",20,30,0,3);
        game.getEnemySkills().addSkill("Its High Noon",25,45,0,3);
        game.getEnemySkills().addSkill("Times up, It's Showtime",1000,60,0,3);
        
        // Lasso of the West's abilities |Controller of the field|
        game.getEnemySkills().addSkill("Speed Demon",5,1,0,4);
        game.getEnemySkills().addSkill("Jousting Chase",8,2,0,4);
        game.getEnemySkills().addSkill("500m Lasso",10,2,0,4);
        game.getEnemySkills().addSkill("Iron Clad Will",15,5,0,4);
        game.getEnemySkills().addSkill("You Shall Not Move",50,30,0,4);
        
        // The Last Sheriff's abilities |final boss|
        game.getEnemySkills().addSkill("Scythefall",8,1,0,5);
        game.getEnemySkills().addSkill("Iron Sweep",10,2,0,5);
        game.getEnemySkills().addSkill("Mutilate",12,2,0,5);
        game.getEnemySkills().addSkill("Nightfall",16,5,0,5);
        game.getEnemySkills().addSkill("The Last Man Standing",100,30,0,5);

        // l@$+ ■h■■iff's abilities
        game.getEnemySkills().addSkill("Absolute Devastation",10,1,0,6);
        game.getEnemySkills().addSkill("Millenium Distorted Strikes",20,2,0,6);
        game.getEnemySkills().addSkill("Watch Your Back",30,2,0,6);
        game.getEnemySkills().addSkill("I DONT CARE ANYMORE",50,5,0,6);
        game.getEnemySkills().addSkill("I Can Not Die Now",500,30,0,6);

        //The last Sheriff REBORN's abilities
        game.getEnemySkills().addSkill("Moonlight Crescent Cut",15,1,0,7);
        game.getEnemySkills().addSkill("Death Be Upon You All",25,2,0,7);
        game.getEnemySkills().addSkill("Pray To The New Savior",40,2,0,7);
        game.getEnemySkills().addSkill("206 Bone Harvester Scythe",100,5,0,7);
        game.getEnemySkills().addSkill("Self Destructive Santuary",1000,1,0,7);
        
        //players simple skills
        game.getSkills().addSkill("Obliterate The Solar Plexus","a",4,4,0);
        game.getSkills().addSkill("A Left Jab and A Hook","s",2,1,0);
        game.getSkills().addSkill("Lonesome Stance Offensive Guard","d",2,3,1);

        //players advanced skills
        game.getSkills().addSkill("Belief, Courage, Resolve","dwaw",5,5,0);
        game.getSkills().addSkill("To Find My Own Path","sdas",5,5,0);
        game.getSkills().addSkill("Absolute Devoted Concentration","wdsa",8,5,1);

        //players ultamate skills
        game.getSkills().addSkill("A True Testament Of My Skill","ddedr",15,15,0);
        game.getSkills().addSkill("THE FINAL ACE","aadsasdsds",30,30,0); 
        
    }
    // spawning enemy using index values
    public Enemies getEnemy(int index){
        return list_enemies.get(index);
    }
    // spawns an enemy using blueprint
    public Enemies spawn(int index){
        Enemies enemy = new Enemies(enemy_blueprint.get(index),game);
        list_enemies.add(enemy);
        return enemy;
    }
}