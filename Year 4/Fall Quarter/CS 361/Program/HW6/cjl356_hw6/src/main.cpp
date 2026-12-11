/**
 * @mainpage CS 361 - Homework 6
 * @section Description
 *
 * This program is a simulation of people trapped on an island trying to escape using only one boat that 
 * is available. The simulation involves multiple threads representing adults and children. The goal is 
 * to manage the limited resource (the boat) effectively while ensuring that all individuals get off the
 * island. The boat can only carry two people at a time but there can't be two adults on the boat together
 * or the boat will capsize. An individual can only row the boat 4 times before they become too tired and
 * need to rest.
 *
 */

/**
 * @file main.cpp
 * @author Caleb Liang
 * @date 2025-11-14
 * @section DESCRIPTION
 *
 * This file contains the main function to start the simulation, the helper functions for threads to simulate
 * the adults and children, and another function to simulate the boat travel.
 */

#include <iostream>
#include <thread>
#include <vector>
#include <random>
#include <chrono>
#include <string>
#include <cstring>
#include "semaphore.h"

// Summary of events counters
int boatToMainland = 0;
int boatToIsland = 0;
int twoChildren = 0;
int adultAndChild = 0;
int singlePerson = 0;
int adultDriver = 0;
int childDriver = 0;

// Random number generator for boat travel time
std::mt19937 gen(std::random_device{}());
std::uniform_int_distribution<int> travelTime(1, 4);

// Semaphore to protect access to the boat to and from the mainland
Semaphore boatSem(1);
Semaphore returnSem(1);

// Semaphore to sync boat travel for the two threads on the boat
Semaphore travelSem(0);

// Semaphore to protect the iostream during output
Semaphore ioSem(1);

// Variables to track the state of the island
int adultsOnIsland = 0;
int childrenOnIsland = 0;

// Track the number of children on the mainland
int childrenOnMainland = 0;

// Variables to track the state of the boat
bool boatAtIsland = true;
int onBoat = 0;
std::string driverType = "";

/**
 * Simulate the boat traveling between the island and the mainland
 */
void simulateBoatTravel(std::string from, std::string to);

/**
 * Simulate the actions of an adult trying to escape the island
 * @param id is the unique identifier for the adult
 */
void simulateAdult(int id);

/**
 * Simulate the actions of a child trying to escape the island
 * @param id is the unique identifier for the child
 */
void simulateChild(int id);

/**
 * Main function to start and run the Trapped on an Island simulation
 * @param argc is the number of arguments
 * @param argv is the array of arguments
 * @return 0 for success and 1 for invalid argument
 */
int main(int argc, char* argv[]){
    // Check if the user provided the correct number of arguments
    if(argc != 3){
        std::cout << "Usage: " << argv[0] << " <number of adults> <number of children>" << std::endl;
        return 1;
    }

    // Check if the number of adults and children is a valid integer
    int numOfAdults;
    int numOfChildren;
    try{
        size_t pos1, pos2;
        numOfAdults = std::stoi(argv[1], &pos1);
        numOfChildren = std::stoi(argv[2], &pos2);
        if(pos1 != strlen(argv[1]) || pos2 != strlen(argv[2])){
            throw std::invalid_argument("Not a valid integer");
        }
    }catch(std::exception){
        std::cout << "The number of adults or children given is not an integer." << std::endl;
        return 1;
    }

    // Check if the number of adults and children is positive
    if(numOfAdults <= 0){
        std::cout << "The number of adults must be greater than 0." << std::endl;
        return 1;
    }
    if(numOfChildren <= 0){
        std::cout << "The number of children must be greater than 0." << std::endl;
        return 1;
    }

    // Print simulation start message
    std::cout << "Starting island simulation with " << numOfAdults << " adults and " << numOfChildren << " children." << std::endl;

    // Initialize island state
    adultsOnIsland = numOfAdults;
    childrenOnIsland = numOfChildren;

    // Create vector to hold the adult and child threads
    std::vector<std::thread> threads;

    // Create and start adult threads
    for(int i = 0; i < numOfAdults; i++){
        threads.emplace_back(simulateAdult, i + 1);
    }

    // Create and start child threads
    for(int i = 0; i < numOfChildren; i++){
        threads.emplace_back(simulateChild, i + 1);
    }

    // Wait for all threads to finish
    for(auto& t : threads){
        t.join();
    }

    // Print simulation end message
    std::cout << "Island simulation complete." << std::endl;

    // Print summary of events
    std::cout << "\nSummary of Events:" << std::endl;
    std::cout << "Boat traveled to the mainland: " << boatToMainland << std::endl;
    std::cout << "Boat returned to the island: " << boatToIsland << std::endl;
    std::cout << "Boats with 2 children: " << twoChildren << std::endl;
    std::cout << "Boats with 1 adult and 1 child: " << adultAndChild << std::endl;
    std::cout << "Boats with only 1 person (child or adult): " << singlePerson << std::endl;
    std::cout << "Times adults were the driver: " << adultDriver << std::endl;
    std::cout << "Times children were the driver: " << childDriver << std::endl;

    return 0;
}

void simulateBoatTravel(std::string from, std::string to){
    // Output the boat travel event
    ioSem.wait();
    std::cout << "Boat is traveling from " << from << " to " << to << "." << std::endl;
    ioSem.signal(); 

    // Simulate the time taken for the boat to travel
    int time = travelTime(gen);
    std::this_thread::sleep_for(std::chrono::seconds(time));

    // Update the boat travel statistics
    if(to == "mainland"){
        boatToMainland++;
    }else if(to == "island"){
        boatToIsland++;
    }

    // Reset boat state
    boatAtIsland = !boatAtIsland;
    onBoat = 0;
    driverType = "";
}

void simulateAdult(int id){
    while(true){
        // Check on the boat
        boatSem.wait();

        // If on island, try to board the boat if there is space
        if(boatAtIsland && onBoat < 2){
            // If there is no driver, become the driver
            if(driverType.empty()){
                // Set this adult as the driver
                ioSem.wait();
                std::cout << "Adult " << id << " got into the driver's seat of the boat." << std::endl;
                ioSem.signal();

                // Update boat state
                driverType = "Adult";
                onBoat++;
                // Update island state
                adultsOnIsland--;
                // Update summary statistics
                adultDriver++;

                // Wait for the passenger to be ready
                boatSem.signal();
                travelSem.wait();

                // Simulate the boat traveling to the mainland
                simulateBoatTravel("island", "mainland");

                // Notify the passenger that the trip is complete
                travelSem.signal();

                // Adult should never return to the island after getting on the mainland so it will never run 
                // into a situation where there are no children left to ride in the boat since there can't be
                // two adults on the boat.
                return;
            }
            // If there is already a driver and it is an adult, the adult passenger cannot board
            else if(driverType == "Adult"){
                boatSem.signal();
                std::this_thread::sleep_for(std::chrono::milliseconds(100));
                continue;
            }
            // If there is already a driver and it is a child, the adult passenger can board
            else if(driverType == "Child"){
                // Adult passenger boards the boat
                ioSem.wait();
                std::cout << "Adult " << id << " got into the passenger seat of the boat." << std::endl;
                ioSem.signal();

                // Update boat state
                onBoat++;
                // Update island state
                adultsOnIsland--;
                // Update summary statistics
                adultAndChild++;

                // Notify the driver that the boat is ready to travel
                boatSem.signal();
                travelSem.signal();

                // Wait for the trip to complete
                std::this_thread::sleep_for(std::chrono::seconds(1));
                travelSem.wait();

                // Thread ends after trip completion because same reason as above
                return;
            }
        }else{
            boatSem.signal();
            std::this_thread::sleep_for(std::chrono::milliseconds(100));
        }
    }
}

void simulateChild(int id){
    // Variables to track child state
    bool onIsland = true;
    int rowsMadeWithoutBreak = 0;

    while(true){
        // Case 1: Child on island
        if(onIsland){
            // Check on the boat
            boatSem.wait();

            // If boat on island, try to board it if there is space
            if(boatAtIsland && onBoat < 2){
                // If there is no driver and it made less than 4 rows without break, become the driver
                if(driverType.empty() && rowsMadeWithoutBreak < 4){
                    // Ensure the child is rested enough to row
                    if(rowsMadeWithoutBreak == 3 && childrenOnMainland == 0){
                        // Child cannot row the boat or no one will be able to row it back
                        boatSem.signal();
                        std::this_thread::sleep_for(std::chrono::milliseconds(100));
                        continue;
                    }

                    // Set this child as the driver
                    ioSem.wait();
                    std::cout << "Child " << id << " got into the driver's seat of the boat." << std::endl;
                    ioSem.signal();

                    // Update boat state
                    driverType = "Child";
                    onBoat++;
                    // Update island state
                    childrenOnIsland--;
                    // Update summary statistics
                    childDriver++;

                    // Wait for the passenger to be ready
                    boatSem.signal();
                    travelSem.wait();

                    // Simulate the boat traveling to the mainland
                    simulateBoatTravel("island", "mainland");

                    // Notify the passenger that the trip is complete
                    travelSem.signal();

                    // Update child state
                    onIsland = false;
                    rowsMadeWithoutBreak++;

                    // Update mainland state
                    childrenOnMainland++;
                }else{ 
                    // Child passenger boards the boat
                    ioSem.wait();
                    std::cout << "Child " << id << " got into the passenger seat of the boat." << std::endl;
                    ioSem.signal();

                    // Update boat state
                    onBoat++;
                    // Update island state
                    childrenOnIsland--;
                    // Update summary statistics
                    if(driverType == "Child"){
                        twoChildren++;
                    } else {
                        adultAndChild++;
                    }

                    // Notify the driver that the boat is ready to travel
                    boatSem.signal();
                    travelSem.signal();

                    // Wait for the trip to complete
                    std::this_thread::sleep_for(std::chrono::seconds(1));
                    travelSem.wait();

                    // Update child state
                    onIsland = false;
                    rowsMadeWithoutBreak = 0;

                    // Update mainland state
                    childrenOnMainland++;
                }
            }else{
                boatSem.signal();
                rowsMadeWithoutBreak = 0;
                std::this_thread::sleep_for(std::chrono::milliseconds(100));
                continue;
            }
        }

        // Case 2: Child on mainland
        if(!onIsland){
            // Check on the boat
            returnSem.wait();

            // Check if there are still people on the island
            if(adultsOnIsland <= 0 && childrenOnIsland <= 0){
                // No more people on the island, exit simulation
                returnSem.signal();
                return;
            }

            // If boat on mainland, a child needs to row it back to the island
            if(!boatAtIsland && onBoat < 1 && rowsMadeWithoutBreak < 4){
                // Set this child as the driver
                ioSem.wait();
                std::cout << "Child " << id << " got into the driver's seat of the boat." << std::endl;
                ioSem.signal();

                // Update boat state
                driverType = "Child";
                onBoat++;
                // Update mainland state
                childrenOnMainland--;
                // Update summary statistics
                childDriver++;
                singlePerson++;

                // Allow other threads to try to access the boat
                returnSem.signal();

                // Simulate the boat traveling to the island
                simulateBoatTravel("mainland", "island");

                // Update island state
                childrenOnIsland++;

                // Update child state
                onIsland = true;
                rowsMadeWithoutBreak++;
            }
            // If boat is at the island, child is now resting
            else if(boatAtIsland){
                returnSem.signal();
                rowsMadeWithoutBreak = 0;
            }else{
                // Child can't row the boat back to the island
                returnSem.signal();
                std::this_thread::sleep_for(std::chrono::milliseconds(100));
            }
        }
    }
}