package test;

import controllers.EmptyController;
import controllers.KeyboardController;
import controllers.FleeController;
import engine.Car;
import engine.Game;
import engine.GameObject;
import engine.GameWindow;
import engine.MovingMarker;
import engine.Obstacle;
import java.awt.Color;

/**
 *
 * @author cjl356
 */
public class FleeScenario {
    /*
        Goal of this exercise:
        - Write a controller for "car2" that uses the "Flee" steering behavior to always run
          away from car1 (that is controlled using the arrow keys).
    */
    
    public static void main(String args[]) throws Exception {
        // Create a new game
        Game game = new Game(800,600, 25);
        // Set up the outside walls
        game.add(new Obstacle(0,0,800,25,Color.GRAY));
        game.add(new Obstacle(0,575,800,25,Color.GRAY));
        game.add(new Obstacle(0,0,25,600,Color.GRAY));
        game.add(new Obstacle(775,0,25,600,Color.GRAY));
        // Set up the cars
        GameObject car1 = new Car("graphics/bluecar.png",100,100,Math.PI/2, new KeyboardController());
        game.add(car1);
        GameObject car2 = new Car("graphics/redcar.png",200,200,Math.PI/2, new FleeController(car1));
        game.add(car2);
        // Set up the game window
        GameWindow.newWindow(game);
    }
}
