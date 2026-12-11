package test;

import controllers.ArriveController;
import controllers.KeyboardController;
import engine.Car;
import engine.Game;
import engine.GameObject;
import engine.GameWindow;
import engine.Marker;
import engine.Obstacle;
import java.awt.Color;

/**
 *
 * @author santi
 */
public class ArriveScenario {
    /*
        Goal of this exercise:
        - Write a controller for "car1" that uses the "Arrive" steering behavior to arrive to 
          a given marker.
        - To make sure it works, test your controller by placing the marker in different positions
          in the map.
    */
    
    public static void main(String args[]) throws Exception {
        // Create a new game
        Game game = new Game(800,600, 25);
        // Set up the outside walls
        game.add(new Obstacle(0,0,800,25,Color.GRAY));
        game.add(new Obstacle(0,575,800,25,Color.GRAY));
        game.add(new Obstacle(0,0,25,600,Color.GRAY));
        game.add(new Obstacle(775,0,25,600,Color.GRAY));
        // Set up the car and markers:
        GameObject marker = new Marker(750,500,10, Color.green);
        GameObject car1 = new Car("graphics/redcar.png",200,300,Math.PI/2,
          new ArriveController(marker));
        game.add(marker);
        game.add(car1);
        GameWindow.newWindow(game);
    }
}
