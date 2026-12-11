# Project 4: Procedural Content Generation in Super Mario (20 points)

**CS 611/387: Game AI**
**Due:** Tue Dec 1, 2026, 11:59pm
**Unlimited attempts allowed**

The goal of this project is to learn how to implement **Procedural Content Generation** techniques, which are becoming more and more popular in recent games, especially in the emergent genre of rogue-likes (or even rogue-like-likes).

In this project, similar to Project 3, you will work with a Java version of Super Mario that you can [download here](https://www.cs.drexel.edu/~eb452/teaching/cs387_611/Mario-AI-Framework-master.zip). You will implement and evaluate a procedural map generator for generating levels.

Your method must generate a playable and varied level that can be loaded with the engine. Make sure the generated map is playable. Your method must output a `.txt` file. You can see many examples of actual maps in the `levels` directory that comes with the engine.

## Specific Project Tasks

### 1. Level generator (10 points)

Write a method in any language you choose (C, C++, Java, Python, Lisp, etc.) that generates new versions of the level (playable and varied) using at least one of the algorithms we saw in class.

Examples (you may combine them):

- **Constructive or rule-based generation**, or a grammar that controls structure and pacing.
- **Search-based generation**: a genetic algorithm or evolution strategy with a fitness function, or a quality-diversity method such as MAP-Elites. Fitness can come from level metrics, agent playthroughs, or both.
- **Pattern-based generation**: n-gram or Markov models, or wave function collapse and constraint solving, built from the framework's example levels.

Choose a submission type:

- **Learned generation** (PCG via machine learning) trained on the example levels, provided you can justify the scope for three weeks.
- **A hybrid**, such as constructive generation followed by search-based repair.

Make sure that when you replace the map, the game is still **playable**, **relatively fair**, **predictable**, **reproducible**, and **varied**.

Your generated map should be uploaded in a subdirectory named by your team name in the `levels` directory.

### 2. Presentation (5 points)

Instead of a video, give a **4-5 minute presentation** in our last class. Cover:

- Your approach and design goal
- A few example levels
- A summary of your key results
- What you learned

Rehearse to stay within the time limit. If you go beyond 5 minutes, points will be deducted.

### 3. Repository and write-up (5 points)

Create a repository with:

- A clear **README** covering setup, how to run your generator, how to reproduce your experiments, and a list of third-party code and libraries used.
- A folder of **at least 20 generated levels** as level files the framework can load.
- A **1-2 page description** of what you did, including the specific technique you used for your algorithm.

Include everything in this repository and submit the link via Canvas in the comment section.

## Notes

The goal of the project is to learn about procedural content generation. You must use at least one of the methods we covered in class. If you have any doubts, tell the instructor what you plan to implement **before** you start, for approval.

## Extra Credit

There will be a class voting setup for picking the best project. The team that wins will get extra credit.
