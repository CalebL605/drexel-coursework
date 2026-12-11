/**
 @file
 @author Caleb Liang <cjl356@drexel.edu>
 @date 2025-11-21
 @section Description
 
 Implementation of a thread pool using channels.
 */

#include <iostream>
#include <thread>
#include <vector>
#include "threadPool.h"
#include "channel.h"

// Constructor
threadPool::threadPool(channel<task*>* taskChannel){
	// Determine number of threads for this system
	numberOfThreads = std::thread::hardware_concurrency();
	// Make at least 2 thread in the pool
    if(numberOfThreads == 0){
      numberOfThreads = 2;
    }
    // Channel to store tasks
    this->taskChannel = taskChannel;
}

// Close down the pool
threadPool::~threadPool(){
	delete taskChannel;
}

// Start up all threads
void threadPool::start(){
	// Create and start all threads
	for(int i=0; i < numberOfThreads; i++){
		threads.emplace_back([this](){ this->workerThread(); });
	}
	// Wait for all threads to finish
	for(auto& thread : threads){
		if(thread.joinable()){
			thread.join();
		}
	}
}

// Worker thread runs tasks
void threadPool::workerThread(){
	// Keep working until done
	while(!taskChannel->isClosed()){
		try{
			// Receive a task from the channel
			task* t = taskChannel->receive();
			// Run the task
			t->runTask();
			// Delete the task after running
			delete t;
		}catch(std::runtime_error){
			// Runtime error occurs when the channel is closed
			// No more tasks to receive, exit the loop
			break;
		}
	}
}
