# CS 361 - Homework 02 - Noodle Bar Simulation

## 1. Author

**Name:** Caleb Liang \
**Drexel ID:** [contact omitted] 

## 2. Instructions

**Compile Using Make:**

* To compile the program:
    ```bash
    make
    ```
* This will produce the executable:
    ```text
    bin/noodlebar
    ```

**Run Using Make:**

* Run the program with predefined commands:
    ```bash
    make run     # runs test1, test2, and test3
    make test1   # runs with 10 people
    make test2   # runs with 20 people
    make test3   # runs with 100 people
    make clean   # remove the executable and all object files
    ```

**Run Manually (without Make):**

* You can also run the program directly:
    ```bash
    ./bin/noodlebar <num_people>
    ```
* Example:
    ```bash
    ./bin/noodlebar 15
    ```
    This will start the noodle bar simulation with 15 people.

## 3. Short Essay Question 1
**How many semaphores did you use? Why did you need each one.**

I used two semaphores, a semaphore for for accessing control to the 5 limited seats at the noodle bar and one for accessing the output so that only a single thread can print something to the output at a time. I need each one because without a sempahore for accessing control to the limited chairs, there is no other way, to my knowledge, to limit the people (threads) from accessing the chair if there are no seats left. And without a semaphore for locking output, the lines that gets printed out to the console will be interleaved and come out jumbled causing it to be unreadable. 

## 4. Short Essay Question 2
**How do people know a seat is empty?**

People know when a seat is empty through two ways. The first way is that the thread calls `wait()` and see if the private variable `counter` is greater than 0 because if it is, that means there are open seats and they can sit down on one. But if it isn't then the person waits in the lobby , the thread goes to sleep. And this leads to the second way, when a person leaves the seat, its thread call `signal()` which increments the `counter` and notify the people in the lobby that there is an empty seat.

## 5. Short Essay Question 3
**How do people know the bar is full?**

People know when the bar is full when the person (thread) call the `wait()` function but the private variable `counter` is 0. This tells the person that all 5 seats are taken and they have to wait in the lobby. 

## 6. Short Essay Question 4
**Why are you certain everyone will eat?**

I am certain that everyone will eat because each time a seat is taken (`wait()`), it is later released with a matching `signal()` when the person finishes eating. Because of that, the semaphore ensures that every person waiting in the lobby eventually gets a turn to eat. And since all threads comes back together at the end (`join()`), the program does not exit until every person has eaten and gone home.

## 7. Short Essay Question 5
**What was the most challenging part of this assignment?**

Nothing in this assignment was particulary challenging but I did get stuck on a part. It was the part where I knew I wanted a whole function that simulates a person lifecycle so then a thread can call it, run it, and then die off. BUT, I blanked for no reason on how to create a for loop to create a list of threads to run that function in C++. I thought for a while (like less than 1 min) before giving up and deciding to open up the `wall` example to see that Professor Boady did it using vector and I just adapted it to my code. Thanks professor! 