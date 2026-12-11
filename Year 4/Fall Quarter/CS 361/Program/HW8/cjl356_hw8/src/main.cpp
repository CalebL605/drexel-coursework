/**
 * @mainpage CS 361 - Homework 8
 * @section Description
 *
 * This program generates all valid NS1D0 sequences of a given value and writes them to a file.
 *
 */

/**
 * @file main.cpp
 * @author Caleb Liang <cjl356@drexel.edu>
 * @date 2025-12-05
 * @section Description
 *
 * This file contains the main function that takes two command line inputs, the order of the sequence 
 * and the file name. The program uses these inputs to start execution to generate valid NS1D0 sequences. 
 * It utilizes a producer thread, thread pool for consumers, file output thread, and two channels for 
 * communication between them to handle the generation, processing, and output of these sequences.
 */

#include <iostream>
#include <thread>
#include <cstring>
#include <cmath>
#include <fstream>
#include "threadPool.h"
#include "channel.h"
#include "sequenceTask.h"

/**
 * Modulus function that converts negative results to positive
 * @param a is the dividend
 * @param b is the divisor
 * @return the modulus result
 */
int mod(int a, int b);

/**
 * Generates all possible sequences of order n recursively
 * @param index is the current index to fill in the sequence
 * @param seq is the current sequence being built
 * @param availableNumbers is the list of numbers that can be used to fill the sequence
 * @param sequences is the list to store all generated sequences
 */
void generateSequences(int index, std::vector<int>& seq, std::vector<int>& availableNumbers, 
                      std::vector<std::vector<int>>& sequences);
/**
 * Produces sequence validation tasks to the channel to be executed by the thread pool
 * @param n is the order of the NS1D0 sequence
 * @param taskChannel is the channel to send tasks to for the thread pool
 * @param outputChannel is the channel to send sequences to for output
 */
void producer(int n, channel<task*>* taskChannel, channel<std::vector<int>>* outputChannel);

/**
 * Consume sequences from the output channel and write them to a file
 * @param outputFileName is the name of the output file
 * @param outputChannel is the channel to receive sequences from
 */
void output(const std::string& outputFileName, channel<std::vector<int>>* outputChannel);

/**
 * Main function to execute the NS1D0 sequence generation program
 * @param argc is the number of arguments
 * @param argv is the array of arguments
 * @return 0 for success and 1 for invalid argument
 */
int main(int argc, char* argv[]){
    // Check if the filename is missing
    if(argc == 2){
        std::cout << "The output file name is missing." << std::endl;
        return 1;
    }

    // Check if the user provided the correct number of arguments
    if(argc != 3){
        std::cout << "Usage: " << argv[0] << " <n> <output_file>" << std::endl;
        return 1;
    }

    // Check if n is an integer
    int n;
    try{
        size_t pos;
        n = std::stoi(argv[1], &pos);
        if(pos != strlen(argv[1])){
            throw std::invalid_argument("Not a valid integer");
        }
    }catch(std::exception& e){
        std::cout << "The value n given is not an integer." << std::endl;
        return 1;
    }

    // Check if n is odd and greater than 1
    if(n <= 1 || n % 2 == 0){
        std::cout << "The value n must be an odd integer greater than 1." << std::endl;
        return 1;
    }

    // Get the output file name
    std::string outputFileName = argv[2];

    // Create a buffered channel for tasks
    channel<task*>* taskChannel = makeChannel<task*>(2);

    // Create a buffered channel to output sequences into a file
    channel<std::vector<int>>* outputChannel = makeChannel<std::vector<int>>(2);

    // Create and start the thread pool
    threadPool pool(taskChannel);

    // Create the producer thread
    std::thread producerThread(producer, n, taskChannel, outputChannel);

    // Create the output thread
    std::thread outputThread(output, outputFileName, outputChannel);

    // Start the thread pool
    pool.start();

    // Close the output channel after all tasks are done
    outputChannel->close();

    // Join the producer and output threads
    if(producerThread.joinable()){
        producerThread.join();
    }
    if(outputThread.joinable()){
        outputThread.join();
    }

    // Delete the output channel
    delete outputChannel;

    return 0;
}

int mod(int a, int b){
    // Standard modulus operation
    int remainder = a % b;
    // Convert negative remainder to positive
    if(remainder < 0){
        remainder += b;
    }
    return remainder;
}

void generateSequences(int index, std::vector<int>& seq, std::vector<int>& availableNumbers, 
                      std::vector<std::vector<int>>& sequences){
    // Base case: if the sequence is fully filled, store it
    if(index == seq.size() - 1){
        sequences.push_back(seq);
        return;
    }

    // Recursively fill in the sequence
    for(int i = 0; i < availableNumbers.size(); i++){
        // Choose the number
        seq[index] = availableNumbers[i];

        // Create a new list of available numbers without the chosen one
        std::vector<int> newAvailableNumbers = availableNumbers;
        newAvailableNumbers.erase(newAvailableNumbers.begin() + i);

        // Recurse to fill the next index
        generateSequences(index + 1, seq, newAvailableNumbers, sequences);
    }
}

void producer(int n, channel<task*>* taskChannel, channel<std::vector<int>>* outputChannel){
    // Rule 1: sequence length = (n − 1) / 2 + 1
    int seqLength = (n - 1) / 2 + 1;

    // Rule 2 & 3: sequence must start with 0 and end with 1
    std::vector<int> seq(seqLength);
    seq[0] = 0;
    seq[seqLength - 1] = 1;

    // Rule 4: sequence cannot contain the value ceil(n/2)
    int rule4Value = std::ceil(n / 2.0);

    // Generate Rule 5 pairs
    std::vector<std::pair<int, int>> rule5Pairs;
    for(int i = 2; i < n; i++){
        // Skip the value from Rule 4
        if(i == rule4Value){
            continue;
        }

        // Create the pair (i, (1 - i) mod n)
        int j = mod(1 - i, n);
        rule5Pairs.emplace_back(i, j);
    }

    // Generate Rule 6 pairs
    std::vector<std::pair<int, int>> rule6Pairs;
    for(int i = 1; i < n; i++){
        // Skip the value from Rule 4
        if(i == rule4Value){
            continue;
        }

        // Create the pair (i, -i mod n)
        int j = mod(-i, n);
        rule6Pairs.emplace_back(i, j);
    }

    // Prepare the rest of the numbers to fill in the middle of the sequence
    std::vector<int> availableNumbers;
    for(int i = 0; i < n; i++){
        // Skip the values from Rule 2, 3, and 4
        if(i != 0 && i != 1 && i != rule4Value){
            availableNumbers.push_back(i);
        }
    }

    // Generate all possible sequences of order n
    std::vector<std::vector<int>> sequences;
    generateSequences(1, seq, availableNumbers, sequences);

    // Loop through each generated sequence
    for(auto& seq : sequences){
        // Create a new sequenceTask
        task* t = new sequenceTask(seq, outputChannel, n, rule5Pairs, rule6Pairs);
        // Send the task to the task channel
        taskChannel->send(t);
    }

    // Close the task channel to indicate no more tasks will be sent
    taskChannel->close();
}

void output(const std::string& outputFileName, channel<std::vector<int>>* outputChannel){
    // Open the output file
    std::ofstream outFile(outputFileName);
    // Check if the file opened successfully
    if(!outFile.is_open()){
        std::cout << "Error opening file: " << outputFileName << std::endl;
        return;
    }

    // Continuously receive sequences from the output channel
    while(!outputChannel->isClosed()){
        try{
            // Receive a valid sequence from the output channel
            std::vector<int> seq = outputChannel->receive();
            // Write the sequence to the file
            for(int i = 0; i < seq.size(); i++){
                outFile << seq[i];
                // Add a comma between each value 
                if(i + 1 < seq.size()){
                    outFile << ", ";
                }
            }
            // New line after each sequence
            outFile << std::endl;
        }catch(std::runtime_error){
            // Channel is closed, exit the loop
            break;
        }
    }
}