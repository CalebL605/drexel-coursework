/**
 * @file
 * @author Caleb Liang <cjl356@drexel.edu>
 * @date 2025-11-07
 * @section Description
 * 
 * Implementation of Mandelbrot tasks.
 */

#include "mandelbrotTask.h"
#include "bmp.h"
#include <queue>
#include <thread>
#include <complex>

//------------------ ManagerTask Implementation ------------------

ManagerTask::ManagerTask(int w, int h, long double _x1, long double _x2, long double _y1, long double _y2, bitMap* img){
    width = w;
    height = h;
    x1 = _x1;
    x2 = _x2;
    y1 = _y1;
    y2 = _y2;
    image = img;
}

ManagerTask::~ManagerTask(){
    //Nothing to do
}

std::queue<task*>* ManagerTask::runTask(){
    // Create a queue to hold new tasks
    std::queue<task*>* workerQueue = new std::queue<task*>();

    // Divide tasks evenly among available hardware threads or default to 4
    int numOfTasks = std::thread::hardware_concurrency() - 1;
    if(numOfTasks < 4){
        numOfTasks = 4;
    }
    int rowsPerTask = height / numOfTasks;

    // Assign each (x, y) coordinate as a new WorkerTask
    for (int startRow = 0; startRow < height; startRow += rowsPerTask) {
        int endRow = std::min(startRow + rowsPerTask, height);
        workerQueue->push(new WorkerTask(startRow, endRow, width, height, x1, x2, y1, y2, image));
    }
    return workerQueue;
}

//------------------ WorkerTask Implementation ------------------

WorkerTask::WorkerTask(int s, int e, int w, int h, long double _x1, long double _x2, long double _y1, long double _y2, bitMap* img){
    startRow = s;
    endRow = e;
    width = w;
    height = h;
    x1 = _x1;
    x2 = _x2;
    y1 = _y1;
    y2 = _y2;
    image = img;
}

WorkerTask::~WorkerTask(){
    //Nothing to do
}

int WorkerTask::mandelbrotZ(long double x0, long double y0){
    // Create Values
    std::complex<long double> c(x0, y0);
    std::complex<long double> current(0, 0);
    //Run Iteratively
    for(int i=1; i < THRESHOLD; i++){
        current = current * current + c;
        if(std::abs(current) > 4){
            return i;
        }
    }
    // Never got above 4
    return THRESHOLD;
}

unsigned char WorkerTask::grayscale(int z){
    // Map the iteration count to a grayscale value
    return static_cast<unsigned char>(255 - (z * 255 / THRESHOLD));
}

std::queue<task*>* WorkerTask::runTask(){
    // Loop over rows
    for(int row = startRow; row < endRow; ++row){
        // Loop over columns
        for(int col = 0; col < width; ++col){
            // Map pixel position to complex plane
            long double x = x1 + (x2 - x1) * col / (width - 1);
            long double y = y1 + (y2 - y1) * row / (height - 1);
            int z = mandelbrotZ(x, y);

            // Map the iteration count to a grayscale value and set pixel color
            unsigned char g = grayscale(z);
            pixel p(g, g, g);

            // Set the pixel in the bitmap
            int pos = row * width + col;
            image->setColor(pos, p);
        }
    }
    // Return empty task queue to indicate done
    return new std::queue<task*>();
}