package maze;/*
				* maze.MazeGameCreator.java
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
public class MazeGameCreator {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int command = 0;
		while (command != 1 && command != 2 && command != 3) {
			System.out.println("1) Load Basic Maze.");
			System.out.println("2) Load Red Maze.");
			System.out.println("3) Load Blue Maze.");
			String input = scan.nextLine();

			try {
				command = Integer.parseInt(input);
			} catch (Exception e) {
				System.out.println();
			}
		}

		MazeGameCreator mazeGameCreator;
		if (command == 1) {
			mazeGameCreator = new MazeGameCreator();
		} else if (command == 2) {
			mazeGameCreator = new RedMazeGameCreator();
		} else {
			mazeGameCreator = new BlueMazeGameCreator();
		}

		Maze maze = mazeGameCreator.loadMaze("large.maze");
		MazeViewer viewer = new MazeViewer(maze);
		viewer.run();
	}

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

	public Wall makeWall() {
		return new Wall();
	}

	public Door makeDoor(Room r1, Room r2) {
		return new Door(r1, r2);
	}

	public Room makeRoom(int roomNum) {
		return new Room(roomNum);
	}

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
