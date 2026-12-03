import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// extender class which observes keyboard input
public class KeyInput extends KeyAdapter{

    // reference to main game
    Game game;

    // constructor
    public KeyInput(){
        this.game = game;
    }

    // called automatically when a key is pressed
    public void keyPressed(KeyEvent e) {
        game.keyPressed(e);
    }
}