package test;

import controllers.PathFollowingController;
import engine.Car;
import engine.Game;
import engine.GameObject;
import engine.GameWindow;
import engine.MarkerRandom;
import engine.Obstacle;
import java.awt.Color;
import java.util.ArrayList;

/**
 *
 * @author cjl356
 */
public class PathFollowingScenario {
    public static void main(String args[]) throws Exception {
        // Create a new game
        Game game = new Game(800,600, 25);
        // Set up the outside walls
        game.add(new Obstacle(0,0,800,25,Color.GRAY));
        game.add(new Obstacle(0,575,800,25,Color.GRAY));
        game.add(new Obstacle(0,0,25,600,Color.GRAY));
        game.add(new Obstacle(775,0,25,600,Color.GRAY));
        // Set up the markers
        ArrayList<GameObject> markers = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            markers.add(new MarkerRandom(10, Color.GREEN));
        }
        for (GameObject marker : markers) game.add(marker);
        // Set up the car
        GameObject car = new Car("graphics/redcar.png",150,150,Math.PI/2,
            new PathFollowingController(markers));
        game.add(car);
        GameWindow.newWindow(game);
    }
}
