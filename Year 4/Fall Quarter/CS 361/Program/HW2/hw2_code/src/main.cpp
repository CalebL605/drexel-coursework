/**
 * @mainpage CS 361 - Homework 2
 * @section Description
 *
 * This program implements a simulation of people accessing a noodle bar with a limited seating capacity 
 * of 5 seats using threads and semaphore. In the simulation, if a person arrives and there are no seats, 
 * they can wait around in the lobby. When someone leaves a seat, anyone in the lobby can try and grab it.
 * The people in the simulation follow a set routine: wake up from their afternoon nap -> walk to the noodle 
 * bar -> eat noodle -> leave the noodle bar -> go back home. The number of people in the simulation is
 * determined by user input. 
 *
 */

/**
 * @file main.cpp
 * @author Caleb Liang
 * @date 2025-10-02
 * @section DESCRIPTION
 * 
 * This file contains the main function and the helper functions that simulates the noodle bar, the people 
 * trying to eat noodle at the noodle bar, and runs the simulation.
 */

#include <iostream>
#include <thread>
#include <vector>
#include <chrono>
#include <random>
#include "semaphore.h"

/**
 * Generate a random wait time between 0 and 3 seconds and wait for that long.
 */
void randomDelay();

/**
 * Simulate a person's set routine when visiting the noodle bar.
 * @param id is the unique ID number of each person
 * @param seatSem is the semaphore to manage the noodle bar sears
 * @param ioSem is the sempahore to protect the I/O
 */
void simulatePerson(int id, Semaphore &seatSem, Semaphore &ioSem);

/**
 * Main function to run the start and run the noodle bar simulation based on valid user input.
 * @param argc is the number of arguments.
 * @param argv is the array of arguments.
 * @return 0 for success and 1 for invalid argument.
 */
int main(int argc, char** argv){
    // Print the title of the simulation
    std::cout << "Noodle Bar Simulator" << std::endl;

    // Check if the user provided the correct number of arguments
    if(argc != 2){
        std::cout << "Usage: " << argv[0] << " <number of people>" << std::endl;
        return 1;
    }

    // Check if the number of people is an integer
    int numOfPeople;
    try{
        numOfPeople = std::stoi(argv[1]);
    }catch(std::exception){
        std::cout << "The number of people given is not a number." << std::endl;
        return 1;
    }

    // Check if the number of people is positive
    if(numOfPeople <= 0){
        std::cout << "The number of people must be a positive integer." << std::endl;
        return 1;
    }

    // Semaphores to control access to 5 noodle bar seats and to protect I/O
    Semaphore seatSem(5);
    Semaphore ioSem(1); 

    // A vector of threads to represent the list of people
    std::vector<std::thread> people;

    // Run the noodle bar simulation based on the number of people
    for(int i = 0; i < numOfPeople; i++){
        people.push_back(std::thread(simulatePerson, i + 1, std::ref(seatSem), std::ref(ioSem)));
    }

    // Wait until every person ate and went home
    for(auto& person : people){
        person.join();
    }

    // Program finish running
    return 0;
}

void randomDelay(){
    // Create a random number generator for the range (1, 2, 3)
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> dist(1, 3);

    // Wait for a random time
    std::this_thread::sleep_for(std::chrono::seconds(dist(gen)));
}

void simulatePerson(int id, Semaphore &seatSem, Semaphore &ioSem){
    // 1. Wake up from their afternoon nap.
    ioSem.wait();
    std::cout << "Person " << id << " woke up from their nap." << std::endl;
    ioSem.signal();

    // 2. Walk to the noodle bar taking between 0 and 3 seconds.
    randomDelay();      // wait for 0 to 3 seconds

    ioSem.wait();
    std::cout << "Person " << id << " got to the noodle bar." << std::endl;
    ioSem.signal();

    // 3. Eat noodles for between 0 and 3 seconds.
    seatSem.wait();     // take a seat

    ioSem.wait();
    std::cout << "Person " << id << " started eating." << std::endl;
    ioSem.signal();
    
    randomDelay();      // wait for 0 to 3 seconds

    // 4. Leave the noodle bar.
    // 5. Go back home.
    ioSem.wait();
    std::cout << "Person " << id << " finished eating and is heading home." << std::endl;
    ioSem.signal();

    seatSem.signal();   // leave the seat
}