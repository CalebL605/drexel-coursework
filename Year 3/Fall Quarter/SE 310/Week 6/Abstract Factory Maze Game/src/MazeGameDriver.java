import java.util.Scanner;

import maze.BlueMazeFactory;
import maze.Maze;
import maze.MazeFactory;
import maze.RedMazeFactory;
import maze.ui.MazeViewer;

public class MazeGameDriver {
	public String filePath;

	public MazeGameDriver(String filePath) {
		this.filePath = filePath;
	}

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int command = 0;
		while (command != 1 && command != 2) {
			System.out.println("1) Load Red Maze.");
			System.out.println("2) Load Blue Maze.");
			String input = scan.nextLine();

			try {
				command = Integer.parseInt(input);
			} catch (Exception e) {
				System.out.println();
			}
		}

		MazeFactory mazeFactory;
		if (command == 1) {
			mazeFactory = new RedMazeFactory();
		} else {
			mazeFactory = new BlueMazeFactory();
		}

		MazeGameDriver mazeGameDriver = new MazeGameDriver("large.maze");
		Maze maze = mazeGameDriver.loadMaze(mazeGameDriver.filePath, mazeFactory);
		MazeViewer viewer = new MazeViewer(maze);
		viewer.run();
	}

	public Maze loadMaze(String path, MazeFactory factory) {
		return factory.loadMaze(path);

	}
}
