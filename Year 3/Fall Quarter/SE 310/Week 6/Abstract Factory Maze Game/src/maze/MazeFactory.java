package maze;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * 
 * @author Sunny
 * @version 1.0
 * @since 1.0
 */
public abstract class MazeFactory {
	/**
	 * Creates a small maze.
	 */
	public Maze createMaze() {
		Maze maze = new Maze();
		Room r0 = makeRoom(0);
		Room r1 = makeRoom(1);
		Door door = makeDoor(r0, r1);

		r0.setSide(Direction.North, makeWall());
		r0.setSide(Direction.South, door);
		r0.setSide(Direction.East, makeWall());
		r0.setSide(Direction.West, makeWall());

		r1.setSide(Direction.North, door);
		r1.setSide(Direction.South, makeWall());
		r1.setSide(Direction.East, makeWall());
		r1.setSide(Direction.West, makeWall());

		maze.addRoom(r0);
		maze.addRoom(r1);
		maze.setCurrentRoom(0);
		return maze;
	}

	public Maze loadMaze(final String path) {
		ArrayList<String> roomLines = new ArrayList<>();
		ArrayList<String> doorLines = new ArrayList<>();

		try {
			File mazeFile = new File(path);
			Scanner fileReader = new Scanner(mazeFile);
			while (fileReader.hasNextLine()) {
				String line = fileReader.nextLine();
				if (line.startsWith("room")) {
					roomLines.add(line.substring(5));
				} else if (line.startsWith("door")) {
					doorLines.add(line.substring(5));
				}
			}
			fileReader.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

		Maze maze = new Maze();
		Direction[] directions = { Direction.North, Direction.South, Direction.East, Direction.West };
		ArrayList<String> roomList = new ArrayList<>();
		ArrayList<String> doorList = new ArrayList<>();

		for (String roomLine : roomLines) {
			String[] roomComponent = roomLine.split("\\s");
			roomList.add(roomComponent[0]);
			int roomInt = Integer.parseInt(roomComponent[0]);
			Room room = makeRoom(roomInt);
			maze.addRoom(room);

			for (int i = 1; i < roomComponent.length; i++) {
				if (roomComponent[i].equals("wall")) {
					room.setSide(directions[i - 1], makeWall());
				} else if (roomComponent[i].startsWith("d")) {
					if (doorList.contains(roomComponent[i])) {
						for (String doorLine : doorLines) {
							if (doorLine.startsWith(roomComponent[i])) {
								String[] doorComponent = doorLine.split("\\s");
								Room r1 = maze.getRoom(Integer.parseInt(doorComponent[1]));
								Room r2 = maze.getRoom(Integer.parseInt(doorComponent[2]));

								Door door = makeDoor(r1, r2);
								if (doorComponent[3].equals("open")) {
									door.setOpen(true);
								}

								int o = getOppositeDirectionIndex(i);
								if (r1.getNumber() == roomInt) {
									r1.setSide(directions[i - 1], door);
									r2.setSide(directions[o - 1], door);
								} else {
									r2.setSide(directions[i - 1], door);
									r1.setSide(directions[o - 1], door);
								}

								break;
							}
						}
					} else {
						doorList.add(roomComponent[i]);
					}
				} else {
					if (roomList.contains(roomComponent[i])) {
						Room roomToMerge = maze.getRoom(Integer.parseInt(roomComponent[i]));
						int o = getOppositeDirectionIndex(i);
						room.setSide(directions[i - 1], roomToMerge);
						roomToMerge.setSide(directions[o - 1], room);
					}
				}
			}
		}

		maze.setCurrentRoom(0);
		return maze;
	}

	public abstract Wall makeWall();

	public abstract Door makeDoor(Room r1, Room r2);

	public abstract Room makeRoom(int roomNum);

	private int getOppositeDirectionIndex(int i) {
		if (i == 1) {
			return 2;
		} else if (i == 2) {
			return 1;
		} else if (i == 3) {
			return 4;
		} else if (i == 4) {
			return 3;
		}
		return 0;
	}
}
