# CS 361 Homework 8 - Sequence Generation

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
    bin/sequence
    ```

**Run Using Make:**

* Run the program with predefined commands:
    ```bash
    make test7      # runs bin/sequence 7 seq7.txt
    make test9      # runs bin/sequence 9 seq9.txt
    make test11     # runs bin/sequence 11 seq11.txt
    make test13     # runs bin/sequence 13 seq13.txt
    make clean      # Removes the compiled code
    ```

**Run Manually (without Make):**

* You can also run the program directly:
    ```bash
    ./bin/sequence <sequence_value> <output_file>
    ```
* Example:
    ```bash
    ./bin/sequence 7 seq7.txt
    ```
    This will create all valid NS1D0 sequences given the value 7 and write them to the file `seq7.txt`.

## 3. Short Essay Question 1
**How did you use concurrency to solve the problem?**

I used concurrency to solve the problem by having a producer thread generate all possible sequences that meets the first four rules of the NS1D0 sequence. The fifth and sixth rules, which are more computationally intensive to check, were delegated to a pool of worker threads. Each worker thread would work on validating a sequence independently, allowing multiple sequences to be processed concurrently. To prevent race conditions when writing valid sequences to the output file, I have a separate output thread that collects valid sequences from the worker threads and writes them to the file. Side note: I initially considered making my recursive sequence generator concurrent as well, but I realized that the overhead of managing threads for each recursive call would outweigh the benefits, especially since the sequence generation was way faster compared to the validation process.

## 4. Short Essay Question 2
**How do your threads communicate? Why?**

The threads communicate using only buffered channels. The producer thread sends sequence validation tasks to a task channel, which the worker threads in the thread pool listen to. Each worker thread retrieves tasks from this channel, processes them, and if a sequence is valid, it sends the result to an output channel. The output thread listens to this output channel and writes the valid sequences to the output file. I chose this communication method because it is the most effective way I know of to safely pass tasks from a producer to a pool of threads. The channel used to communicate from the worker threads to the output thread was because I wanted to stay consistent with the channel communication model and to ensure thread safety when writing to the output file.

## 5. Short Essay Question 3
**What is the largest value your program runs in a reasonable time for? (Define reasonable yourself)**

The largest value my program runs in a reasonable time for is 15. By reasonable time, I define it as under 1 minute of execution time. For values larger than 15, the number of possible sequences grows exponentially, leading to significantly longer processing times that exceed my defined reasonable time frame. For example, running the program with a sequence value of 15 typically completes in around 45 seconds, while a sequence value of 17 that I tested only once took around 30 minutes to complete.