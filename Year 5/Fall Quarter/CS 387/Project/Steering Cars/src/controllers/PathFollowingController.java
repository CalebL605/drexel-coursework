package controllers;

import engine.Car;
import engine.Game;
import engine.GameObject;
import java.util.ArrayList;

/**
 *
 * @author cjl356
 */
public class PathFollowingController extends Controller {
    private final ArrayList<GameObject> originalPath;
    private ArrayList<GameObject> path;
    private GameObject firstPoint = null;
    private GameObject currentTarget = null;
    private SeekController seekController;

    public PathFollowingController(ArrayList<GameObject> path) {
        this.originalPath = new ArrayList<>(path);
        this.path = new ArrayList<>(path);
        this.seekController = new SeekController(null);
    }

    @Override
    public void update(Car subject, Game game, double delta_t, double[] controlVariables) {
        // Check if the current target is reached
        if (currentTarget != null) {
            double dx = currentTarget.getX() - subject.getX();
            double dy = currentTarget.getY() - subject.getY();
            double distance = Math.sqrt(dx * dx + dy * dy);
            if (distance < 20) {
                currentTarget = null;
            }
        }

        // If there is no current target, set the next point as the current target
        if (currentTarget == null) {
            // Estimate closest point on the path
            GameObject closestPoint = getClosestPoint(path, subject);

            // Save the first point on the path to loop back to it
            if (path.equals(originalPath)) {
                firstPoint = closestPoint;
            }

            // Remove the closest point from the path
            path.remove(closestPoint);

            // If the path is empty, reset it to the original path
            if (path.isEmpty()) {
                path = new ArrayList<>(originalPath);
            }

            // Calculate the next point (currrent target) on the path
            if (path.contains(firstPoint)) {
                currentTarget = firstPoint;
            } else {
                currentTarget = getClosestPoint(path, closestPoint);
            }

            // Set the target for the seek controller
            seekController.setTarget(currentTarget);
        }

        // Update the seek controller
        seekController.update(subject, game, delta_t, controlVariables);
    }

    private GameObject getClosestPoint(ArrayList<GameObject> path, GameObject subject) {
        GameObject closestPoint = null;
        double minDistance = Double.MAX_VALUE;
        for (GameObject point : path) {
            // Calculate the distance between the subject and the point
            double dx = point.getX() - subject.getX();
            double dy = point.getY() - subject.getY();
            double distance = Math.sqrt(dx * dx + dy * dy);
            // Update the closest point if this is the new minimum
            if (distance < minDistance) {
                minDistance = distance;
                closestPoint = point;
            }
        }
        return closestPoint;
    }
}