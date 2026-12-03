// base properties of an enemy (different stats if enemies are different)
public class EnemyBlueprint {
    private String name; // name of enemy
    private double HP; // enemy's hp
    private int attackIntervals; // number of ticks between attacks
    private int phase; // number of phases enemy has

    // constructor which creates blueprint
    public EnemyBlueprint (String name, double HP, int attackIntervals, int phase){
        this.name = name;
        this.HP = HP;
        this.attackIntervals = attackIntervals;
        this.phase = phase;
    }
    // number of phases enemy has
    public int getPhase(){
        return phase;
    }
    // enemy starting health
    public double  getHP(){
        return HP;
    }
    // attack interval in ticks
    public int getAttackIntervals(){
        return attackIntervals;
    }
    // enemy name
    public String getName(){
        return name;
    }
}