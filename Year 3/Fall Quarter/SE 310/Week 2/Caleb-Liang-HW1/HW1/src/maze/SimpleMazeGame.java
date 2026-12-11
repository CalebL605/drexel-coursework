/*
 * SimpleMazeGame.java
 * Copyright (c) 2008, Drexel University.
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *     * Redistributions of source code must retain the above copyright
 *       notice, this list of conditions and the following disclaimer.
 *     * Redistributions in binary form must reproduce the above copyright
 *       notice, this list of conditions and the following disclaimer in the
 *       documentation and/or other materials provided with the distribution.
 *     * Neither the name of the Drexel University nor the
 *       names of its contributors may be used to endorse or promote products
 *       derived from this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY DREXEL UNIVERSITY ``AS IS'' AND ANY
 * EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 * WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL DREXEL UNIVERSITY BE LIABLE FOR ANY
 * DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 * (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 * LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 * ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 * SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package maze;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import maze.ui.MazeViewer;

/**
 * 
 * @author Sunny
 * @version 1.0
 * @since 1.0
 */
public class SimpleMazeGame {
	/**
	 * Creates a small maze.
	 */
	public static Maze createMaze() {
		Maze maze = new Maze();
		Room r0 = new Room(0);
		Room r1 = new Room(1);
		Door door = new Door(r0, r1);

		r0.setSide(Direction.North, new Wall());
		r0.setSide(Direction.South, door);
		r0.setSide(Direction.East, new Wall());
		r0.setSide(Direction.West, new Wall());

		r1.setSide(Direction.North, door);
		r1.setSide(Direction.South, new Wall());
		r1.setSide(Direction.East, new Wall());
		r1.setSide(Direction.West, new Wall());

		maze.addRoom(r0);
		maze.addRoom(r1);
		maze.setCurrentRoom(0);
		return maze;
	}

	public static Maze loadMaze(final String path) {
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
			Room room = new Room(roomInt);
			maze.addRoom(room);

			for (int i = 1; i < roomComponent.length; i++) {
				if (roomComponent[i].equals("wall")) {
					room.setSide(directions[i - 1], new Wall());
				} else if (roomComponent[i].startsWith("d")) {
					if (doorList.contains(roomComponent[i])) {
						for (String doorLine : doorLines) {
							if (doorLine.startsWith(roomComponent[i])) {
								String[] doorComponent = doorLine.split("\\s");
								Room r1 = maze.getRoom(Integer.parseInt(doorComponent[1]));
								Room r2 = maze.getRoom(Integer.parseInt(doorComponent[2]));

								Door door = new Door(r1, r2);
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

	private static int getOppositeDirectionIndex(int i) {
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

	public static void main(String[] args) {
		Maze maze = loadMaze("large.maze");
		MazeViewer viewer = new MazeViewer(maze);
		viewer.run();
	}
}
