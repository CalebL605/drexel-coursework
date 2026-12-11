/**
 @file
 @author Caleb Liang <cjl356@drexel.edu>
 @date 2025-11-21
 @section Description
 
 Implementation of search tasks.
 */

#include <iostream>
#include <fstream>
#include <sstream>
#include <string>
#include <thread>
#include "searchTask.h"

// Constructor
searchTask::searchTask(const std::string& filePath, const std::string& target, channel<std::string>* outputChannel){
    this->filePath = filePath;
    this->target = target;
    this->outputChannel = outputChannel;
}

// Destructor
searchTask::~searchTask(){
    //Nothing to do
}

// Run the search task
std::queue<task*>* searchTask::runTask(){
	// Initialize variables
	std::string line;
	int lineNum = 0;
	std::queue<task*>* newTasks = new std::queue<task*>();

	// Open the file
	std::ifstream file(filePath);
	if(!file.is_open()){
		// Failed to open the file
		std::cout << "Failed to open file: " << filePath << std::endl;
		return newTasks;
	}

	// Read the file line by line
	while(std::getline(file, line)){
		lineNum++;
		// Check if the target string is in the current line
		if(line.find(target) != std::string::npos){
			// Print the found results
			printResults(lineNum, line);
		}
	}

	// Close the file
	file.close();

	return newTasks;
}

//Print where the target string was found
void searchTask::printResults(int lineNum, const std::string& line){
	// Format the output message
	std::ostringstream message;
	message << "----------\n";
	message << "Thread " << std::this_thread::get_id() << " found a match.\n";
	message << "File: " << filePath << "\n";
	message << "Line " << lineNum << ": " << line << "\n";
	message << "----------";

	// Send the formatted message to the output channel
	outputChannel->send(message.str());
}