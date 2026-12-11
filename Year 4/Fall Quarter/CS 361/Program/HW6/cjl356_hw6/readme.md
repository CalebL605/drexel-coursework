# CS 361 - Homework 06 - Trapped On An Island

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
    bin/island
    ```

**Run Using Make:**

* Run the program with predefined commands:
    ```bash
    make run     # runs the program with 7 adults and 9 children
    make clean   # remove the executable and the object file
    ```

**Run Manually (without Make):**

* You can also run the program directly:
    ```bash
    ./bin/island <num_of_adult> <num_of_children>
    ```
* Example:
    ```bash
    ./bin/island 7 9
    ```
    This will start the multi-threaded race simulation with 7 adults and 9 children.

## 3. Short Essay Question 1
**What did you use to protect the boat and why?**

I used three semaphores to protect the boat and coordinate the threads on it. Two semaphores was used to control access to the boat, one to make sure only one thread on the island could try to access the boat at a time, and another one to make sure threads still waiting on the mainland can only try to access the boat one at a time. This prevents threads from interfering with each other and ensures safe and orderly access to the boat. The third semaphore was used to synchronize the threads on the boat during travel, making sure the driver and passenger coordinate properly to arrive at their destination together before moving on.

## 4. Short Essay Question 2
**How did threads decide what position to take in the boat?**

I have a variable that tracks the current driver type on the boat. When a thread wants to board the boat, it checks if there is already a driver. If not, the first thread to get on usually becomes the driver, and the next one becomes the passenger. This ensures that there is always a designated driver no matter what. But there is a scenario where the first person who gets on has already rowed 4 times consecutively, so then my code will place them as the passenger and the next thread will become the driver.

## 5. Short Essay Question 3
**How did you reset the boat for the next group?**

I had a boat helper function that simulated the boat traveling between the island and the mainland. After each trip was completed, this function also resets the boat's state by updating the location, clearing the number of people on the boat, and resetting the driver type. This ensured that nothing was left behind and the boat was ready for the next group of threads to use.

## 6. Short Essay Question 4
**Why are you certain everyone will get off the island?**

I am certain that everyone will get off the island because in my implementation of the simulation, once an adult have reached the mainland, their thread exits because we don't want them to go back to the island since it can cause a deadlock when it reaches a situation where there are only adults and no children left to operate the boat. The child threads will stay and continuously look to see if it needs to row the boat back to the island to pick up more people and they will continue this process until everyone is safely on the mainland. Once there is no one left on the island, all the threads representing the children will also exit, ensuring the simulation completes successfully. But because of this logic, a child needs to be the driver on any trip back to the island so if there is no child on the mainland and the child that is about to become the driver has already rowed 3 times in the simulation, they are not allowed to be the driver or the simulation will get stuck with no one being able to drive the boat back to the island.

## 7. Short Essay Question 5
**What was the most challenging part of this assignment?**

The most challenging part of this assignment was figuring out how to protect the boat so that the threads getting on the boat won't prematurely leave the boat hallucinating that the boat reached the mainland when it actually hadn't yet. It took me a lot of iterations of coding before I found a solution that worked consistently. I took inspiration from the way two semaphores was used to implement barrier to protect my boat and making sure threads stay on the boat until the boat reaches its destination. 