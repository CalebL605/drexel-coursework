# Project 3: Scripting in Super Mario

**Name:** Caleb Liang  
**Course:** CS 387  
**Demo Video:** [Project 3 Demo Video on Google Drive]([private sharing link omitted])

## 1. Project Overview

I implemented a Mario agent using a behavior tree loaded from an XML file as asked for in the project requirements. To implement this, I created a custom agent class that interfaces with the provided Mario framework, used the pseudocode provided in the class slides to define the behavior tree structure (like the behavior tree, task, selector, sequence, and blackboard class), designed the behavior tree itself in Draw.io, copied the behavior tree into a XML file, and then implemented the necessary tasks, conditions, and actions to control Mario's behavior in the game. After the initial implementation and then running of the game, I iteratively refined the behavior tree and agent logic to do the best I can to complete the level while collecting as many coins and defeating as many enemies as possible. This project was done in the exact order as stated above.

There are some levels my agent cannot beat due to the limitations of the current behavior tree design to handle complex scenarios, with one of the biggest reason why my agent can't beat certain levels due to not being able to consider enemies falling from above onto Mario. I just ensured that my implementation follows ALL project requirements, like using a behavior tree, implement an interpreter (`BehaviorTreeParser.java`) that translates BTs in a text file into code, have a graphical version of the BT, BT has 15-20 tasks minimum (mines having 21 leaf tasks and 34 total tasks including composites), composite tasks does not use while loop, and that the agent must be able to beat the original level 10 in under 20 seconds.

## 2. Where to find my code

All of my code is located in the `src/agents/calebLiang/` folder.

- `src/agents/calebLiang/Agent.java`: This file contains the main agent class that interfaces with the provided Mario framework and executes the behavior tree.
- `src/agents/calebLiang/BehaviorTree.java`: This file contains the main behavior tree class that represents the tree structure and manages the execution of tasks within the tree.
- `src/agents/calebLiang/BehaviorTreeParser.java`: This file contains the parser that reads the XML file and converts it into a behavior tree structure with task objects.
- `src/agents/calebLiang/Tasks/`: This folder contains the base tasks, composites, conditions, and actions used in the behavior tree.
- `src/agents/calebLiang/Blackboard.java`: This file implements a shared memory system allowing tasks to store and retrieve information.
- `src/agents/calebLiang/superMarioBT.xml`: This file defines the structure and child order of the behavior tree.
- `src/agents/calebLiang/MarioTaskSupport.java`: This file contains shared helper methods used by multiple behavior tree tasks to observe the environment and control Mario. These methods detect enemies and terrain, identify coins and reward boxes, plan jumps, and generate movement commands.

The rest of the code in this project is the original starter code, which I did not modify except for the necessary launch and configuration edits in `src/PlayLevel.java`.

## 3. Behavior tree design and execution

After implementing the behavior tree structure from the class pseudocode, I explored the framework's observation methods to understand what Mario could detect. I then designed the tree in Draw.io. My initial design focused on defeating enemies, hitting question-mark boxes for rewards, and collecting visible coins. I added obstacle and gap handling, with `RunRight` as the fallback to keep Mario progressing when the other branches failed.

Initially, I treated actions as single-tick commands and used a generic jump action for different situations. During testing, I realized that pressing jump for one frame and immediately reporting success did not mean Mario had completed the intended action. Reaching a platform, clearing an obstacle, and hitting a question-mark box require different positioning and timing. I replaced the generic jump with tasks for specific goals, such as `JumpToPlatform`, `JumpObstacle`, and `HitRewardBox`. These tasks maintain their progress across frames and return executing while the action is still underway, allowing the tree to wait for success or failure before moving on.

After reviewing the design, I realized that survival needed a higher priority: Mario cannot collect more coins or defeat enemies after dying. I moved gap detection to the first branch, followed by enemies, obstacles, question-mark boxes, and coins. For holes, the tree tries jumping across, jumping to a platform, or retreating. Testing also showed that some enemies cannot be stomped, so I added an alternative to jump over them. I included `RunLeft` as a fallback in both branches to create space and give Mario another opportunity to jump, although retreating does not guarantee a safe route.

The original reward-box branch also included a selector for collecting mushrooms or fire flowers after hitting a box. During testing, Mario rarely pursued these items. I suspected that placing their collection inside the box-hitting sequence made it too dependent on that sequence, instead of allowing the agent to consider power-ups separately. I removed the collection branch rather than redesigning it because I wanted to prioritize progress and reduce time spent pursuing optional rewards. Mario can still collect power-ups through contact. I left the fireball branch from the earlier design in the enemy selector; it can only run when Mario has fire ability and the target passes the firing condition.

During execution, each task returns success, failure, or executing. A sequence advances when its current child succeeds and fails when a child fails. A selector tries the next alternative when a child fails and succeeds when one succeeds. Both remember their current child while it is executing, allowing actions such as jumps to continue across game frames. The composites use bounded recursive calls to advance between children without a `while` loop. The final tree contains 21 leaf task nodes representing 20 distinct tasks, with 34 nodes including composites.

![Behavior tree used by the Mario agent](Super_Mario_BT.png)

*Figure 1. The graphical representation of the final behavior tree. The yellow rounded rectangles represent the composite tasks, the orange rectangle represents the condition tasks, and the red trapezoids represent the action tasks.*

## 4. Implementation choices and challenges

One challenge was adjusting jumps for different pipes, stairs, platforms, and holes. In `MarioTaskSupport.java`, I simulate candidate jumps using copies of `MarioForwardModel`, varying how long Mario holds jump, his horizontal movement, and his takeoff timing. The planner selects a suitable plan within a limited time budget, and the jump tasks execute that plan one frame at a time through `JumpAction`.

Another challenge was Mario trying to hit ordinary bricks while looking for rewards. I refined the detection to target only question-mark boxes, checking for supporting ground and nearby hazards before selecting one instead of going for every question-mark boxes which causes the runs to never complete in 20 seconds. `RewardBoxClaimable` uses this detection, and the target is stored on the blackboard for `HitRewardBox` to align Mario beneath it and jump. Failed targets are temporarily ignored to reduce repeated attempts at the same box to save time.
