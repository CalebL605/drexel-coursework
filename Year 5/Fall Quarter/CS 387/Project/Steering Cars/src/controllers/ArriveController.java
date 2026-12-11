package controllers;

import engine.Car;
import engine.Game;
import engine.GameObject;

/**
 *
 * @author cjl356
 */
public class ArriveController extends Controller {
    private final GameObject target;
    private final double targetRadius = 10;
    private final double slowRadius = 150;
    private final double maxSpeed = 150;
    private final double maxAcceleration = 100;

    public ArriveController(GameObject target) {
        this.target = target;
    }

    public void update(Car subject, Game game, double delta_t, double[] controlVariables) {
        // Calculate the direction vector
        double dx = target.getX() - subject.getX();
        double dy = target.getY() - subject.getY();

        // Calculate the distance to the target
        double distance = Math.sqrt(dx * dx + dy * dy);

        // Ensure car brakes before it gets too close to the target
        if (distance <= targetRadius) {
            controlVariables[VARIABLE_STEERING] = 0;
            controlVariables[VARIABLE_THROTTLE] = 0;
            controlVariables[VARIABLE_BRAKE] = 1;
            return;
        }

        // Calculate the target speed based on the distance to the target
        double targetSpeed;
        if (distance > slowRadius) {
            targetSpeed = maxSpeed;
        } else {
            targetSpeed = maxSpeed * distance / slowRadius;
        }   

        // Calculate the target velocity
        double targetVelocityX = dx / distance * targetSpeed;
        double targetVelocityY = dy / distance * targetSpeed;

        // Calculate the current velocity
        double velocityX = Math.cos(subject.getAngle()) * subject.getSpeed();
        double velocityY = Math.sin(subject.getAngle()) * subject.getSpeed();

        // Calculate the acceleration
        double ax = (targetVelocityX - velocityX) / delta_t;
        double ay = (targetVelocityY - velocityY) / delta_t;

        // Limit the acceleration
        double acceleration = Math.sqrt(ax * ax + ay * ay);
        if (acceleration > maxAcceleration) {
            ax = ax / acceleration * maxAcceleration;
            ay = ay / acceleration * maxAcceleration;
        }

        // Calculate the angle of the acceleration vector
        double desiredAngle = Math.atan2(ay, ax);
        double angleDiff = desiredAngle - subject.getAngle();

        // Choose the shortest rotation direction
        angleDiff = Math.atan2(Math.sin(angleDiff), Math.cos(angleDiff));

        // Clamp the steering value to [-1, 1]
        double steering = angleDiff / (Math.PI / 2);
        steering = Math.max(-1, Math.min(1, steering));

        // Set the control variables
        controlVariables[VARIABLE_STEERING] = steering;
        if (subject.getSpeed() < targetSpeed) {
            controlVariables[VARIABLE_THROTTLE] = 1;
            controlVariables[VARIABLE_BRAKE] = 0;
        } else {
            controlVariables[VARIABLE_THROTTLE] = 0;
            controlVariables[VARIABLE_BRAKE] = 1;
        }
    }
    
}
