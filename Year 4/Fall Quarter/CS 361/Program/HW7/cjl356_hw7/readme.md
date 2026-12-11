# CS 361 Homework 7 - Concurrent File Search

## 1. Author

**Name:** Caleb Liang \
**Drexel ID:** cjl356@drexel.edu 

## 2. Instructions

**Compile Using Make:**

* To compile the program:
    ```bash
    make
    ```
* This will produce the executable:
    ```text
    bin/search
    ```

**Run Manually (without Make):**

* You can only run the program directly:
    ```bash
    ./bin/search <target_string> <optional_directory>
    ```
* Example 1:
    ```bash
    ./bin/search "error"
    ```
    This will start the concurrent file search for the string "error" in the current directory.
* Example 2:
    ```bash
    ./bin/search "error" /var/log
    ```
    This will start the concurrent file search for the string "error" in the /var/log directory.

**Clean Using Make:**

* To remove the build:
    ```bash
    make clean   # remove the executable and the object file
    ```

## 3. Short Essay Question 1
**What data structures did you use/build? Why?**

I copied and pasted the channels file from class but I only used the buffered channels. I implemented my own thread pool because the one from class had locks and condition variables and we could only use channels for synchronization, but I did take great inspiration from it. I also implemented my own searchTask class to encapsulate the search logic for the thread pool to use when searching files concurrently for the target. 

## 4. Short Essay Question 2
**How does the thread pool get it’s tasks?**

The thread pool receives its tasks through a buffered channel. The producer thread sends search tasks to this channel, which the thread pool then consumes from it and executes the tasks concurrently.

## 5. Short Essay Question 3
**How does the thread pool know that it is finished all tasks?**

The thread pool knows it has finished all tasks when the producer thread closes the task channel once it has sent all tasks and when the thread pool has completed processing all tasks left in the buffer. 

## 6. Short Essay Question 4
**How did you use channels for thread safety?**

I used two buffered channels for thread safety. The first buffered channel is used to send tasks to the thread pool, ensuring that tasks are safely passed between the producer thread to the worker threads in the thread pool without race conditions. The second buffered channel is used for output, allowing worker threads to send their results to the output thread safely which also helps prevent race conditions in output.

## 7. Short Essay Question 5
**Think about your previous projects. What method programming with threads do you like best (lock/conditional variable/semaphore/channels)? Why?**

Of all the projects I have worked on, I prefer using semaphores when working with threads because they provide a simple and effective way to manage access to shared resources and is also flexible enough to allow a limit of threads to access a resource concurrently. Locks and condition variables are too restrictive and can be more complex to manage when using it in more complex situations. Channels offer a clean and safe way to communicate between threads, but to me it isn't as easy to implement and use as semaphores, or I just have an extreme preference for semaphores for some reason.