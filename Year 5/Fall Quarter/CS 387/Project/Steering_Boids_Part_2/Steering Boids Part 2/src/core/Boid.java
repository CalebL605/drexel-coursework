package core;

import java.awt.Color;
import java.util.ArrayList;

import javax.vecmath.Vector2d;

import board.Board;


public class Boid {
	public static final Float MASS = 1f;
	public static final double MAX_SPEED = 2;
	public static final int MAX_ACCELERATION = 2;
	double distance = 10;
	
	private Board board;
	private Vector2d centerPosition;
	private Vector2d velocity;
	private Vector2d steerForce;
	private ArrayList<Vector2d> checkpoints;
	private ArrayList<Line> rays;
	private Vector2d currentCheckpoint;
	private int radius;
	private int currentCheckpointIndex;
	private double distanceToTarget;
	private CollisonCircle collisionCircle;
	
	public Boid(Board b, Vector2d initialPosition, int Radius, ArrayList<Vector2d> checkpoints) {
		board = b;
		centerPosition = initialPosition;
		radius = Radius;
		velocity = new Vector2d();
		steerForce = new Vector2d();
		distanceToTarget = 0d;
		this.checkpoints = checkpoints;
		currentCheckpoint = checkpoints.get(currentCheckpointIndex);
		collisionCircle = new CollisonCircle(centerPosition, Radius);
		rays = new ArrayList<Line>();
	}
	
	public void objectAvoidance() {
		// Get the next checkpoint if checkpoint is reached
		if (distanceToTarget < distance) {
			currentCheckpointIndex++;
			// Loop back to the first checkpoint if we've reached the last one
			if (currentCheckpointIndex >= checkpoints.size()) {
				currentCheckpointIndex = 0;
			}
			currentCheckpoint = checkpoints.get(currentCheckpointIndex);
		}

		// Calculate the direction to the current checkpoint
		Vector2d direction = new Vector2d(currentCheckpoint);
		direction.sub(centerPosition);
		
		// Update the distance to the current target
		distanceToTarget = direction.length();

		// Apply the direction as the steering force
		steerForce.set(direction);
		steerForce.normalize();

		// Get rays for the boid
		double heading = Math.atan2(direction.getY(), direction.getX());
		double angles[] = {heading - Math.PI/4, heading, heading + Math.PI/4};

		// Cast rays for each angle in the field of view
		rays.clear();
		for (double angle : angles) {
			// Create a line from the boid's position in the direction of the angle
			double end_x = centerPosition.getX() + Math.cos(angle) * radius * 10;
			double end_y = centerPosition.getY() + Math.sin(angle) * radius * 10;
			rays.add(new Line(centerPosition.getX(), centerPosition.getY(), end_x, end_y));
		}

		// Get normal vector from the ray cast
		Vector2d normalForce = castRay(angles);

		// Add the normal vector to the steering force
		if (normalForce.length() > 0) {
			steerForce.add(normalForce);
		}
	}

	private Vector2d castRay(double[] angles) {
		// Cast each ray and check for collisions
		for (int i = 0; i < rays.size(); i++) {
			Line ray = rays.get(i);
			// Create three collison circles along the ray
			for (int j = 0; j < 3; j++) {
				// Calculate the center position of the collision circle along the ray
				double center_x = ray.m_x + Math.cos(angles[i]) * radius * j;
				double center_y = ray.m_y + Math.sin(angles[i]) * radius * j;

				// Create a collision circle at the current position along the ray
				CollisonCircle rayCircle = new CollisonCircle(new Vector2d(center_x, center_y), radius);

				// Check if the collision circle collides with any obstacles
				for (Object obj : board.getObjects()) {
					CollisonCircle obstacle = obj.getCollisonCircle();
					if (rayCircle.collision(obstacle)) {
						// Calculate the normal vector from the collision
						Vector2d normal = new Vector2d(rayCircle.getCenterPosition());
						normal.sub(obstacle.getCenterPosition());
						normal.normalize();
						// Calculate the tangent vector
						Vector2d tangent = new Vector2d(-normal.y, normal.x);
						// Add the tangent vector to the normal vector to make the boid move around the obstacle
						normal.add(tangent);
						return normal;
					}
				}
			}
		}
		// Zero vector for no collision
		return new Vector2d();
	}
	
	public void update() {
		ArrayList<Object> objects = board.getObjects();
		// check for collisions:
	    // note: this is an awfully inefficient method, if you ever do a real
	    //       game engine, you need to use a quad-tree or oct-tree to speed
	    //       this up.
		for (int i = 0; i < objects.size(); i++) 
			if (collisionCircle.collision(objects.get(i).getCollisonCircle())) 
				return;
		
		objectAvoidance();
		// acceleration = force / mass
		Vector2d acceleration = new Vector2d();
		if (steerForce.length()>0) {
			steerForce.normalize();
			acceleration.setX(steerForce.getX() / MASS);
			acceleration.setY(steerForce.getY() / MASS);
				
		}
		
		centerPosition.add(velocity);
		velocity.add(acceleration);
		if (velocity.length()>MAX_SPEED) {
			velocity.normalize();
			velocity.scale(MAX_SPEED);
		}
		
		// update the collision circle:
		collisionCircle.move(velocity);
	}
	
	public Vector2d getCenterPosition() {
		return centerPosition;
	}
	
	public Vector2d getSteerForce() {
		return (Vector2d)steerForce.clone();
	}
	
	public int getX() {
		return (int) centerPosition.getX();
	}

	public int getY() {
		return (int) centerPosition.getY();
	}

	public int getDistanceToTarget() {
		return (int) distanceToTarget;
	}
	
	public int getRadius() {
		return radius;
	}
	
	public ArrayList<Line> getRays() {
		return rays;
	}
	
	public CollisonCircle getCollisionCircle() {
		return collisionCircle;
	}
}
