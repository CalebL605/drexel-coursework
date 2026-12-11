package s3.ai;


import java.util.ArrayList;
import java.util.List;
import s3.base.S3;
import s3.entities.S3PhysicalEntity;
import s3.util.Pair;


public class AStar {
	private final Pair<Double, Double> start;
	private final Pair<Double, Double> goal;
	private final S3PhysicalEntity i_entity;
	private final S3 the_game;

	public static int pathDistance(double start_x, double start_y, double goal_x, double goal_y,
			S3PhysicalEntity i_entity, S3 the_game) {
		AStar a = new AStar(start_x,start_y,goal_x,goal_y,i_entity,the_game);
		List<Pair<Double, Double>> path = a.computePath();
		if (path!=null) return path.size();
		return -1;
	}

	public AStar(double start_x, double start_y, double goal_x, double goal_y,
			S3PhysicalEntity i_entity, S3 the_game) {
        this.start = new Pair<>(start_x, start_y);
        this.goal = new Pair<>(goal_x, goal_y);
        this.i_entity = i_entity;
        this.the_game = the_game;
	}

	public List<Pair<Double, Double>> computePath() {
		if (!isValidPosition(goal)) {
			return null;
		}

		Node startNode = new Node(start);
		startNode.g = 0;
		startNode.h = manhattanDistance(start);

		List<Node> open = new ArrayList<>();
		open.add(startNode);
		List<Node> closed = new ArrayList<>();

		while (!open.isEmpty()) {
			Node current = removeLowestF(open);
			if (current.position.equals(goal)) {
				return current.getPath();
			}
			closed.add(current);

			List<Node> children = getChildren(current);
			for (Node child : children) {
				if (closed.contains(child) || open.contains(child)) {
					continue;
				}
				child.parent = current;
				child.g = current.g + 1;
				child.h = manhattanDistance(child.position);
				open.add(child);
			}
		}

        return null;
	}

	// Heuristic function: Manhattan distance
	private double manhattanDistance(Pair<Double, Double> node) {
		return Math.abs(node.m_a - goal.m_a) + Math.abs(node.m_b - goal.m_b);
	}

	// Remove the node with the lowest f value from the list
	private Node removeLowestF(List<Node> list) {
		int minIndex = 0;
		double lowestF = list.get(0).f();
		for (int i = 1; i < list.size(); i++) {
			if (list.get(i).f() < lowestF) {
				lowestF = list.get(i).f();
				minIndex = i;
			}
		}
		return list.remove(minIndex);
	}

	// Get the children of a given node
	private List<Node> getChildren(Node node) {
		List<Pair<Double, Double>> neighbors = new ArrayList<>();
		neighbors.add(new Pair<>(node.position.m_a + 1, node.position.m_b));
		neighbors.add(new Pair<>(node.position.m_a - 1, node.position.m_b));
		neighbors.add(new Pair<>(node.position.m_a, node.position.m_b + 1));
		neighbors.add(new Pair<>(node.position.m_a, node.position.m_b - 1));

		List<Node> children = new ArrayList<>();
		for (Pair<Double, Double> neighbor : neighbors) {
			if (isValidPosition(neighbor)) {
				children.add(new Node(neighbor));
			}
		}
		return children;
	}

	// Check if a position is within bounds of the map and not occupied
	private boolean isValidPosition(Pair<Double, Double> position) {
		int x = position.m_a.intValue();
		int y = position.m_b.intValue();
		int size = i_entity.getLength(); // All the entities have length == width
		return the_game.isSpaceFree(size, x, y);
	}

	// A node to represent a position in the game map for A* pathfinding
	private class Node {
		Pair<Double, Double> position;
		Node parent;
		double g;
		double h;

		// Constructor
		public Node(Pair<Double, Double> position) {
			this.position = position;
			this.parent = null;
			this.g = 0;
			this.h = 0;
		}

		// Calculate the total cost of the node
		double f() {
			return g + h;
		}

		// Get the path after the start node
		List<Pair<Double, Double>> getPath() {
			List<Pair<Double, Double>> path = new ArrayList<>();
			Node current = this;
			while (current.parent != null) {
				path.add(0, current.position);
				current = current.parent;
			}
			return path;
		}

		@Override
		public boolean equals(Object obj) {
			if (!(obj instanceof Node)) {
        		return false;
    		}
			Node node = (Node) obj;
			return position.equals(node.position);
		}

		@Override
		public int hashCode() {
			return position.hashCode();
		}
	}

}
