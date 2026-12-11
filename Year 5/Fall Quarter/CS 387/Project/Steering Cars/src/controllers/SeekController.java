package controllers;

import engine.Car;
import engine.Game;
import engine.GameObject;

/**
 *
 * @author cjl356
 */
public class SeekController extends Controller {
    private GameObject target;
    private double maxAcceleration = 100;

    public SeekController(GameObject target) {
        this.target = target;
    }

    public void update(Car subject, Game game, double delta_t, double[] controlVariables) {
        // Calculate the direction vector
        double dx = target.getX() - subject.getX();
        double dy = target.getY() - subject.getY();

        // Calculate the distance to the target
        double distance = Math.sqrt(dx * dx + dy * dy);

        // Normalize the direction
        double ndx = dx / distance;
        double ndy = dy / distance;

        // Calculate the acceleration vector
        double ax = ndx * maxAcceleration;
        double ay = ndy * maxAcceleration;

        // Calculate the angle of the acceleration vector
        double angle = Math.atan2(ay, ax);
        double angleDiff = angle - subject.getAngle();

        // Choose the shortest rotation direction
        angleDiff = Math.atan2(Math.sin(angleDiff), Math.cos(angleDiff));

        // Clamp the steering value to [-1, 1]
        double steering = angleDiff;
        steering = Math.max(-1, Math.min(1, steering));

        // Set the control variables
        controlVariables[VARIABLE_STEERING] = steering;
        controlVariables[VARIABLE_THROTTLE] = 1;
        controlVariables[VARIABLE_BRAKE] = 0;
    }

    public void setTarget(GameObject target) {
        this.target = target;
    }
}