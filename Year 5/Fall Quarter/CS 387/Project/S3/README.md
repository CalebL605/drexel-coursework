# CS387 S3

Author: Caleb Liang

## Video Link

[S3 Demo Video on Google Drive]([private sharing link omitted])

## What I Did

In the `AStar.java` file, I implemented the core logic for the A* algorithm by following the pseduocode shown in the class slides. In the file I created four helper functions to support the main algorithm: `manhattanDistance()` to calculate the heuristic, `removeLowestF()` to remove the node with the lowest f-value from the open list, `getChildren()` to get the children of a node, and `isValidPosition()` to check if a position is valid. Instead of using the function `anyLevelCollision()` of the S3 class that was recommended, I used `isSpaceFree()` because I felt that it was a more appropriate function to check if a cell in the map is free. In the `AStar.java`, I also added a private inner class `Node` to represent each node in the search space. And in the `Node` class, I defined the necessary attributes to store the node's position, parent node, g-value, and h-value, and defined the necessary methods to calculate the f-value, get the path to the node, and to compare nodes.

In the main logic of the `AStar.java` file, I needed to check to see if a node was in a list of nodes. I decided to override the `equals()` method in the `Node` class to provide a custom comparison for nodes based on their position which then required me to also override the `equals` in the `Pair` class which stores the position of each node. And because I had to override the `equals` method, I also had to override the `hashCode()` method in both the `Node` and `Pair` classes to maintain the contract that equal objects must have equal hash codes. This `hashCode()` implementation isn't necessary for my implementation of the A* algorithm but just to make sure I didn't break anything else in the code that could have potentially used hash codes.
