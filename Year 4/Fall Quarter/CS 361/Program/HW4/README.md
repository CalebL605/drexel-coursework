# CS 361 - Homework 04 - Thread Race 5000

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
    bin/race
    ```

**Run Using Make:**

* Run the program with predefined commands:
    ```bash
    make run     # runs test2, test4, and test10
    make test2   # runs with 2 people
    make test4   # runs with 4 people
    make test10  # runs with 10 people
    make doc     # generate documentation using doxygen
    make clean   # remove the executable, all object files, and documentation
    ```

**Run Manually (without Make):**

* You can also run the program directly:
    ```bash
    ./bin/race <num_of_racers>
    ```
* Example:
    ```bash
    ./bin/race 15
    ```
    This will start the multi-threaded race simulation with 15 racers.

## 3. Short Essay Question 1
**What semaphores did you use and why? (If you didn’t use any, why not?)**

I used three semaphores in my program. The first semaphore, `diceSem`, is used to control access to the queue of dices so that only one thread can add or remove a dice roll at a time. This prevents race conditions when multiple threads try to access the shared queue simultaneously. The second semaphore, `diceAvailable`, is used to signal when there are dice rolls available for the racer threads to consume. This ensures that racer threads wait until there is a dice roll to process, preventing them from trying to access an empty queue. The third semaphore, `ioSem`, is used to control access to the output stream (console) to prevent interleaved output from multiple threads, ensuring that the output remains readable.

## 4. Short Essay Question 2
**What locks did you use and why? (if you didn’t use any, why not?)**

I did not use any locks in my program. Instead, I relied solely on semaphores to manage the threads because semaphores provide a more flexible way to control access to shared resources and I wanted to stay consistent with using semaphores throughout the program. 

## 5. Short Essay Question 3
**Why are you confident the program can never deadlock? (Explain how you are programming it to avoid this)**

I am confident that the program can never deadlock. For my semaphores, I always ensure that threads acquire and release them in a consistent order. Anytime any threads need to use the `ioSem` or `diceSem`, they always acquire them one at a time and release them immediately after they are finish using it without calling another semaphore. For my `diceAvailable` semaphore, it is always released when a dice roll is produced, ensuring that at least one waiting thread can proceed. If a thread cannot acquire a semaphore, it will simply wait until it can, without holding onto any other semaphores. This prevents circular wait conditions that could lead to deadlock.

## 6. Short Essay Question 4
**Why are you confident the program can never let any thread starve? (Explain how you are programming it to avoid this)**

I am confident that the program can never let any thread starve because I use semaphores to manage access to the shared resources. The `diceAvailable` semaphore ensures that the racer threads wait for dice rolls to be produced, and since the game master thread continuously produces dice rolls until racer threads are finished, all racer threads will eventually get a chance to consume the dice rolls and finish the race. The other two semaphores, `diceSem` and `ioSem`, are used to control access to the shared queue and output stream, respectively. Since these binary semaphores are released immediately after use, no thread will be indefinitely blocked from accessing these resources. This ensures that all threads get a fair chance to execute their tasks without being starved.

## 7. Short Essay Question 5
**What was the most challenging part of this assignment?**

Nothing in this assignment was particulary challenging for me. I enjoyed using semaphores ever since I used it in HW2 because I find them easy to use and they provide way more control than locks. Once I realized that I could use semaphores, the rest of the implementation was straightforward and I was able to complete the assignment without any major issues because it just felt like I am doing the exact same homework as HW2 but on difficulty hard.