/**
 @file
 @author Caleb Liang <cjl356@drexel.edu>
 @date 2025-11-21
 @section Description

 The search task for the thread pool to concurrently search for all lines in a file that 
 contains the target string.
 */
#ifndef _SEARCH_TASK_H_
#define _SEARCH_TASK_H_

#include <string>
#include "task.h"
#include "channel.h"

/**
 A task that prints to the console all lines in a file that contain the target string.
 */
class searchTask: public task{
private:
    std::string filePath; /**< The path of the file to search. */
    std::string target; /**< The target string to search for. */
    channel<std::string>* outputChannel; /**< The channel to send output strings to. */
public:
    /**
     Create a new task using the file path and target string given.
     @param filePath The path of the file to search.
     @param target The target string to search for.
     @param outputChannel The channel to send output strings to.
     */
    searchTask(const std::string& filePath, const std::string& target, channel<std::string>* outputChannel);
    /**
     Destroy a search task.
     */
    ~searchTask();
    /**
     Run the task (in a thread)
     @return Any new tasks created by this run.
     */
    std::queue<task*>* runTask();
private:
    /**
     Print out the information about the search results.
     @param lineNum The line number of the matching line.
     @param line The content of the matching line.
     */
    void printResults(int lineNum, const std::string& line);
};

#endif

