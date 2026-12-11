package core;
import java.util.ArrayList;
import javax.vecmath.Vector2d;
import enums.BehaviorEnum;

public class Boid {
	public static final Float MASS = 1f;
	public static final int MAX_SPEED = 2;
	public static final int MAX_ACCELERATION = 2;
	double distance = 10;
	
	private Vector2d centerPosition;
	private Vector2d velocity;
	private Vector2d steerForce;
	private ArrayList<Vector2d> checkpoints;
	private Vector2d currentCheckpoint;
	private int currentCheckpointIndex;
	private double distanceToTarget;

	public Boid(Vector2d initialPosition, ArrayList<Vector2d> checkpoints) {
		centerPosition = initialPosition;

		velocity = new Vector2d();
		steerForce = new Vector2d();
		this.checkpoints = checkpoints;
	}

	/**
	 * Steers the boid to move toward the target (http://www.red3d.com/cwr/steer/SeekFlee.html).
	 */
	public Vector2d seek(Vector2d targetPosition) {
		// Calculate the direction to the target
		Vector2d direction = new Vector2d(targetPosition);
		direction.sub(centerPosition);

		// Calculate the distance to the target
		distanceToTarget = direction.length();

		// Normalize the direction
		direction.normalize();

		// Calculate the acceleration
		Vector2d acceleration = new Vector2d(direction);
		acceleration.scale(MAX_ACCELERATION);

		return acceleration;
	}
	
	/**
	 * Steers the boid to move away from the target (http://www.red3d.com/cwr/steer/SeekFlee.html).
	 */
	public Vector2d flee(Vector2d targetPosition) {
		// Calculate the direction to the target
		Vector2d direction = new Vector2d(targetPosition);
		direction.sub(centerPosition);

		// Calculate the distance to the target
		distanceToTarget = direction.length();

		// Normalize the direction
		direction.normalize();

		// Calculate the acceleration
		Vector2d acceleration = new Vector2d(direction);
		acceleration.scale(MAX_ACCELERATION * -1);

		return acceleration;
	}
	
	/**
	 * Steers the boid to arrive slowly on the target (http://www.red3d.com/cwr/steer/Arrival.html).
	 */
	public Vector2d arrival(Vector2d targetPosition) {
		// Calculate the direction to the target
		Vector2d direction = new Vector2d(targetPosition);
		direction.sub(centerPosition);

		// Calculate the distance to the target
		distanceToTarget = direction.length();

		// Set radius of arrival
		double targetRadius = 10.0;
		double slowRadius = 100.0;

		// Stop the boid when it reaches the target
		if (distanceToTarget < targetRadius) {
			return new Vector2d(0,0);
		}

		// Calculate the target speed based on the distance to the target
		double targetSpeed;
		if (distanceToTarget > slowRadius) {
			targetSpeed = MAX_SPEED;
		} else {
			targetSpeed = MAX_SPEED * (distanceToTarget / slowRadius);
		}

		// Calculate the target velocity
		Vector2d targetVelocity = new Vector2d(direction);
		targetVelocity.normalize();
		targetVelocity.scale(targetSpeed);

		// Calculate the acceleration (delta time = 1)
		Vector2d acceleration = new Vector2d(targetVelocity);
		acceleration.sub(velocity);

		// Limit the acceleration to the maximum allowed
		if (acceleration.length() > MAX_ACCELERATION) {
			acceleration.normalize();
			acceleration.scale(MAX_ACCELERATION);
		}

		return acceleration;
	}
	
	/**
	 * Steers the boid to move along a predefined path. 
	 * It follows a set of checkpoint until arrive at the last one, then start over again.
	 */
	public Vector2d pathFollowing() {
		// If the current checkpoint is null, set it to the first checkpoint
		if (currentCheckpoint == null) {
			currentCheckpointIndex = 0;
			currentCheckpoint = checkpoints.get(currentCheckpointIndex);
		}

		// Calculate the direction to the current checkpoint
		Vector2d direction = new Vector2d(currentCheckpoint);
		direction.sub(centerPosition);
		distanceToTarget = direction.length();

		// If the boid reaches the current checkpoint, move to the next one
		if (distanceToTarget < 1) {
			currentCheckpointIndex = (currentCheckpointIndex + 1) % checkpoints.size();
			currentCheckpoint = checkpoints.get(currentCheckpointIndex);
		}

		// Seek the current checkpoint
		return seek(currentCheckpoint);
	}
	
	public void update(Vector2d targetPosition, BehaviorEnum behavior) {
		chooseBehavior(targetPosition, behavior);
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
	}

	private void chooseBehavior(Vector2d targetPosition, BehaviorEnum behavior) {
		switch (behavior) {
		case SEEK:
			steerForce = seek(targetPosition);
			break;
		case FLEE:
			steerForce = flee(targetPosition);
			break;
		case ARRIVAL:
			steerForce = arrival(targetPosition);
			break;
		case PATHFOLLOWING:
			steerForce = pathFollowing();
			break;
		}
	}
	
	public Vector2d getSteerForce() {
		return steerForce;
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
}
