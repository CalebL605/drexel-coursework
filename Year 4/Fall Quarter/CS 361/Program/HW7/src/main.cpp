/**
 * @mainpage CS 361 - Homework 7
 * @section Description
 *
 * This program concurrently searches the current directory or the specified directory for 
 * lines in files that match the target text. It will also search the subdirectories but 
 * will not be able to search symbolic links or it will get stuck in an infinite loop.
 *
 */

/**
 * @file main.cpp
 * @author Caleb Liang
 * @date 2025-11-21
 * @section DESCRIPTION
 *
 * This file contains the main function the program uses to start execution and a function
 * that produces the files in the primary directory and its subdirectories to be searched.
 */

#include <iostream>
#include <filesystem>
#include "threadPool.h"
#include "channel.h"
#include "searchTask.h"

/**
 * Produces search tasks to the channel to be executed by the thread pool.
 * @param directory is the directory to search
 * @param target is the target text to search for
 * @param taskChannel is the channel to send tasks to
 * @param outputChannel is the channel to send output strings to
 */
void producer(const std::filesystem::path& directory, const std::string& target, channel<task*>* taskChannel, channel<std::string>* outputChannel);

/**
 * Output worker function to consume strings from the output channel and print them.
 * @param outputChannel is the channel to receive output strings from
 */
void output(channel<std::string>* outputChannel);

/**
 * Main function to execute the concurrent file search program
 * @param argc is the number of arguments
 * @param argv is the array of arguments
 * @return 0 for success and 1 for invalid argument
 */
int main(int argc, char* argv[]){
    // Check if the user provided the correct number of arguments
    if (argc < 2 || argc > 3) {
        std::cout << "Usage: " << argv[0] << " <target_string> <optional_directory>" << std::endl;
        return 1;
    }

    // Initialize the target string
    std::string targetText = argv[1];

    // Initialize the search directory
    std::filesystem::path searchDirectory;
    if(argc == 3){
        searchDirectory = argv[2];
    }else{
        searchDirectory = std::filesystem::current_path();

    }

    // Check if the directory exists
    if(!std::filesystem::exists(searchDirectory)){
        std::cout << "Directory does not exist: " << searchDirectory << std::endl;
        return 1;
    }

    // Check how many hardware threads are available
    int numThreads = std::thread::hardware_concurrency();
    if (numThreads == 0) {
        numThreads = 2; // Default to 2 threads if hardware_concurrency cannot determine
    }

    // Start the search
    std::cout << "!---- Search Started ----!" << std::endl;
    std::cout << "Target Folder: " << searchDirectory << std::endl;
    std::cout << "Target Text: " << targetText << std::endl;
    std::cout << "Using a Pool of : " << numThreads << " threads to search" << std::endl;

    // Create a buffered channel for tasks
    channel<task*>* taskChannel = makeChannel<task*>(2);

    // Create a buffered channel for output
    channel<std::string>* outputChannel = makeChannel<std::string>(2);

    // Create a thread pool
    threadPool pool(taskChannel);

    // Create the producer thread
    std::thread producerThread(producer, searchDirectory, targetText, taskChannel, outputChannel);

    // Create the output thread
    std::thread outputThread(output, outputChannel);

    // Start the thread pool and wait for it to finish
    pool.start();

    // Close the output channel to indicate no more output will be sent
    outputChannel->close();

    // Join the threads
    producerThread.join();
    outputThread.join();

    // Search complete
    std::cout << "!---- Search Complete ----!" << std::endl;

    // Clean up and exit
    delete outputChannel;

    return 0;
}

void producer(const std::filesystem::path& directory, const std::string& target, channel<task*>* taskChannel, channel<std::string>* outputChannel){
    // Iterate through each entry in the directory recursively
    for(const auto& entry : std::filesystem::recursive_directory_iterator(directory)){
        // Check if the entry is a regular file
        if(entry.is_regular_file()){
            // Check if the extensions are supported
            std::string extension = entry.path().extension().string();
            if(extension == ".cc" || extension == ".c" || extension == ".cpp" ||
               extension == ".h" || extension == ".hpp" || extension == ".pl" ||
               extension == ".sh" || extension == ".py" || extension == ".txt"){
                // Create a new search task and add it to the channel
                taskChannel->send(new searchTask(entry.path().string(), target, outputChannel));
            }
        }
    }

    // Close the channel to indicate no more tasks will be sent
    taskChannel->close();
}

void output(channel<std::string>* outputChannel){
    while(!outputChannel->isClosed()){
        try{
            // Receive a message from the channel and print it
            std::string msg = outputChannel->receive();
            std::cout << msg << std::endl;
        }catch(std::runtime_error){
            // Channel is closed, exit the loop
            break;
        }
    }
}