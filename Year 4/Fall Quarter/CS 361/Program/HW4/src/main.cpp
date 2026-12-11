/**
 * @mainpage CS 361 - Homework 4
 * @section Description
 *
 * This program simulates a multi-threaded race using only semaphores for synchronization. One GameMaster 
 * thread produces dice rolls, and several Racer threads consume them to move forward along a track of
 * length 20. Each racer moves by the number of spaces indicated by the dice roll they collect from the
 * shared dice queue. Once all the threads finish the race, the thread IDs are announced in order from
 * first to last to finish.
 *
 */

/**
 * @file main.cpp
 * @author Caleb Liang
 * @date 2025-10-18
 * @section DESCRIPTION
 *
 * This file contains the main function to start and run the multi-threaded race simulation. It also 
 * contains the helper functions for the GameMaster and Racer threads to perform their tasks during
 * the race.
 */

#include "semaphore.h"
#include <iostream>
#include <thread>
#include <vector>
#include <queue>
#include <random>
#include <chrono>
#include <cstring>

// Dice queue
std::queue<int> diceQueue;

// Semaphore to protect the dice queue
Semaphore diceSem(1);

// Semaphore to signal when a new dice roll is available
Semaphore diceAvailable(0);

// Semaphore to control IO
Semaphore ioSem(1);

// Vector to store the order in which racers finish
std::vector<std::thread::id> finish_order;

// Number of racers finished
int racersFinished = 0;

/**
 * Function for the GameMaster thread to produce dice rolls and add them to the shared dice queue
 * @param numOfRacers is the total number of racer threads in the race
 */
void gameMaster(int numOfRacers);

/**
 * Function for the Racer threads to consume dice rolls from the shared dice queue and move along the track
 */
void racer();

/**
 * Main function to start and run the thread race simulation
 * @param argc is the number of arguments
 * @param argv is the array of arguments
 * @return 0 for success and 1 for invalid argument
 */
int main(int argc, char* argv[]){
    // Check if the user provided the correct number of arguments
    if(argc != 2){
        std::cout << "Usage: " << argv[0] << " <number of racers>" << std::endl;
        return 1;
    }

    // Check if the number of racers is a valid integer
    int numOfRacers;
    try{
        size_t pos;
        numOfRacers = std::stoi(argv[1], &pos);
        if(pos != strlen(argv[1])){
            throw std::invalid_argument("Not a valid integer");
        }
    }catch(std::exception){
        std::cout << "The number of racers given is not an integer." << std::endl;
        return 1;
    }

    // Check if the number of racers is positive
    if(numOfRacers <= 0){
        std::cout << "The number of racers must be greater than 0." << std::endl;
        return 1;
    }

    // Print race start message
    std::cout << "Starting race with " << numOfRacers << " threads." << std::endl;

    // Create a vector to hold the game master and racer threads
    std::vector<std::thread> threads;
    threads.emplace_back(gameMaster, numOfRacers);
    for(int i = 0; i < numOfRacers; i++){
        threads.emplace_back(racer);
    }

    // Wait for all threads to finish
    for(auto& thread : threads){
        thread.join();
    }

    // Print the finish order
    for(int i = 0; i < finish_order.size(); i++){
        std::cout << (i + 1) << ": " << finish_order[i] << std::endl;
    }

    return 0;
}

void gameMaster(int numOfRacers){
    // Create a random number generator
    std::random_device rd;
    std::mt19937 gen(rd());

    // Uniform distribution for dice rolls (1 to 6)
    std::uniform_int_distribution<int> dice(1, 6);
    // Uniform distribution for the number of rolls (0 to 5)
    std::uniform_int_distribution<int> numOfRolls(0, 5);
    // Uniform distribution for sleep time (0 to 2 seconds)
    std::uniform_int_distribution<int> sleep(0, 2);

    // Produce dice rolls as long as there are racers left
    while(racersFinished < numOfRacers){
        // Generate a random number of rolls
        int rolls = numOfRolls(gen);
        for(int i = 0; i < rolls; i++){
            // Generate a dice roll
            int roll = dice(gen);
            // Add the roll to the dice queue
            diceSem.wait();
            diceQueue.push(roll);
            diceSem.signal();
            // Signal that a new dice roll is available
            diceAvailable.signal();
        }
        // Sleep for a random time between 0 and 2 seconds
        std::this_thread::sleep_for(std::chrono::seconds(sleep(gen)));
    }
}

void racer(){
    int position = 0;
    const int trackLength = 20;

    // Move along the track until reaching the finish line
    while(position < trackLength){
        // Wait for a dice roll to be available
        diceAvailable.wait();
        // Get the dice roll from the queue
        diceSem.wait();
        int roll = diceQueue.front();
        diceQueue.pop();
        diceSem.signal();

        // Print starting message if at the beginning
        if(position == 0){
            ioSem.wait();
            std::cout << "Thread " << std::this_thread::get_id() << " has left the gate." << std::endl;
            ioSem.signal();
        }

        // Move forward by the dice roll
        position += roll;

        // Print the racer's move
        ioSem.wait();
        std::cout << "Thread " << std::this_thread::get_id() << " moved forward " << roll << " spaces." << std::endl;
        ioSem.signal();
    }

    // Print and record the racer's finish
    ioSem.wait();
    std::cout << "Thread " << std::this_thread::get_id() << " has crossed the finish line." << std::endl;
    ioSem.signal();
    finish_order.push_back(std::this_thread::get_id());
    racersFinished++;
}