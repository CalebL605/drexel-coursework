/**
 * @file threadPool.h
 * @author Caleb Liang <cjl356@drexel.edu>
 * @date 2025-12-05
 * @section Description
 * 
 * A thread pool that uses channels to manage and execute tasks concurrently.
 */
#ifndef _THREAD_POOL_H_
#define _THREAD_POOL_H_

#include <thread>
#include <vector>
#include "task.h"
#include "channel.h"

/**
 This class manages threads and searches a directory concurrently.
 */
class threadPool{
private:
    int numberOfThreads;/**< threads are in our pool*/
    std::vector<std::thread> threads;/**< Pointers to the threads*/
    channel<task*>* taskChannel;/**< A channel of tasks.*/
public:
    /**
     Create a new Thread Pool.
     @param taskChannel is the channel of tasks.
     */
    threadPool(channel<task*>* taskChannel);
    /**
     Delete a thread pool from memory.
     */
    ~threadPool();
    /**
     Start up the threads and run them.
     */
    void start();
private:
    /**
     Instructions for a worker thread to execute tasks.
     */
    void workerThread();
};

#endif
