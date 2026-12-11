/**
 * @mainpage CS 361 - Homework 1
 * @section Description
 *
 * This program implements a simple simulation of the Monty Hall problem. A random setup of the game is
 * created and a door is picked by the program (as the player) randomly. The program then reveals how many
 * times the player should stay and how many times they should switch to win the game.
 *
 * @section Best Strategy
 *
 * The best strategy for the Monty Hall problem is to always switch doors after the door with the goat is
 * revealed. This is because the probability of winning by switching is 2/3 since by switching, the player
 * effectively chooses both doors that they did not initially pick. On the other hand, the probability of
 * winning by staying is only 1/3 since the player only sticks with their initial choice.
 */

/**
 * @file monty.cpp
 * @author Caleb Liang
 * @date 2025-09-28
 * @section DESCRIPTION
 * 
 * This file contains the main function and all the other functions that simulate the Monty Hall problem. 
 * It creates a random setup of the game, randomly picks a door as the player's choice, and reveals the 
 * results of staying and switching strategies.
 */

#include <iostream>
#include <random>
#include <iomanip>
#include <thread>
#include <mutex>

std::mutex lock;

/**
 * Simulate a single game of the Monty Hall problem.
 * @return true if the player wins by staying, false if the player wins by switching.
 */
bool montyHallSimulation();

/**
 * Run multiple simulations of the Monty Hall problem.
 * @param runs is the number of simulations to run.
 * @param stays is a reference to the variable that counts wins by staying.
 * @param switches is a reference to the variable that counts wins by switching.
 */
void runSimulations(int numOfTests, int& numOfStays, int& numOfSwitches);

/**
 * Report the results of the Monty Hall simulation(s) after user enters the number of simulations.
 * @param argc is the number of arguments.
 * @param argv is the array of arguments.
 * @return 0 after main function is done.
 */
int main(int argc, char** argv){
    // Print the title of the game
    std::cout << "Monty Hall Problem Simulator" << std::endl;

    // Check if the user provided the correct number of arguments
    if(argc != 2){
        std::cout << "Usage: " << argv[0] << " num_tests" << std::endl;
        return 0;
    }

    // Check if the number of tests is an integer
    int numOfTests;
    try{
        numOfTests = std::stoi(argv[1]);
    }catch(std::exception){
        std::cout << "Number of Tests is not a number." << std::endl;
        return 0;
    }

    // Check if the number of tests is positive
    if(numOfTests <= 0){
        std::cout << "Number of Tests must be positive." << std::endl;
        return 0;
    }

    // Initialize counters for stays and switches
    int numOfStays = 0;
    int numOfSwitches = 0;

    // Split the number of tests into two halves
    int firstHalf = numOfTests / 2;
    int secondHalf = numOfTests - firstHalf;

    // Create two threads to run the simulations in parallel
    std::thread thread1(runSimulations, firstHalf, std::ref(numOfStays), std::ref(numOfSwitches));
    std::thread thread2(runSimulations, secondHalf, std::ref(numOfStays), std::ref(numOfSwitches));

    // Wait for both threads to finish
    thread1.join();
    thread2.join();

    // Calculate the win rates for each strategy
    double switchRate = (numOfSwitches * 100.0) / numOfTests;
    double stayRate = (numOfStays * 100.0) / numOfTests;

    // Print the results with two decimal places
    std::cout << std::fixed << std::setprecision(2) << "Switch would win " << switchRate << " percent of experiments." << std::endl;
    std::cout << std::fixed << std::setprecision(2) << "Stay would win " << stayRate << " percent of experiments." << std::endl;

    return 0;
}

bool montyHallSimulation(){
    // Create a random number generator for doors (0, 1, 2)
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> distrib(0, 2);

    // Randomly place the car behind one of the three doors
    int carDoor = distrib(gen);
    // Randomly pick a door as the player's choice
    int playerChoice = distrib(gen);

    // Check if player wins by staying or switching
    return playerChoice == carDoor;
}

void runSimulations(int numOfTests, int& numOfStays, int& numOfSwitches){
    // Local counters
    int localNumOfStays = 0;
    int localNumOfSwitches = 0;

    // Run the Monty Hall simulations and count wins for each strategy
    for(int i = 0; i < numOfTests; i++){
        if(montyHallSimulation()){
            localNumOfStays++;
        }else{
            localNumOfSwitches++;
        }
    }

    // Lock the mutex before updating the main counters
    lock.lock();

    // Update the main counters
    numOfStays += localNumOfStays;
    numOfSwitches += localNumOfSwitches;

    // Unlock the mutex after updating the main counters
    lock.unlock();  
}