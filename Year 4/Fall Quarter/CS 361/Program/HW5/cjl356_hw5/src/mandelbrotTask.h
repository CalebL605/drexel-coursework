/**
 * @file mandelbrotTask.h
 * @author Caleb Liang <cjl356@drexel.edu>
 * @date 2025-11-07
 * @section Description
 *
 * Header file for Mandelbrot tasks.
 */

#ifndef _MANDELBROT_TASK_H_
#define _MANDELBROT_TASK_H_

#include "task.h"
#include "bmp.h"
#include "pixel.h"
#include <queue>
#include <cmath>

/**
 * A manager task that creates and assigns worker tasks for the Mandelbrot set image
 */
class ManagerTask : public task {
private:
    int width; /**< Width of the image */
    int height; /**< Height of the image */
    long double x1; /**< Left boundary of the image */
    long double x2;  /**< Right boundary of the image */
    long double y1; /**< Top boundary of the image */
    long double y2; /**< Bottom boundary of the image */
    bitMap* image; /**< Pointer to the bitmap image to write to */

public:
    /**
     * Create a new Mandelbrot manager task
     * @param w is the width of the image
     * @param h is the height of the image
     * @param _x1 is the left boundary of the image
     * @param _x2 is the right boundary of the image
     * @param _y1 is the top boundary of the image
     * @param _y2 is the bottom boundary of the image
     * @param img is a pointer to the bitmap image to write to
     */
    ManagerTask(int w, int h, long double _x1, long double _x2, long double _y1, long double _y2, bitMap* img);

    /**
     * Destroy a task
     */
    ~ManagerTask();

    /**
     * Run the task (in a thread)
     * @return Any new tasks created by this run
     */
    std::queue<task*>* runTask();
};

/**
 * A task that computes a chunk of rows in the Mandelbrot set image
 */
class WorkerTask : public task {
private:
    int startRow; /**< Starting row for this task */
    int endRow;  /**< Ending row for this task */
    int width; /**< Width of the image */
    int height; /**< Height of the image */
    long double x1; /**< Left boundary of the image */
    long double x2; /**< Right boundary of the image */
    long double y1; /**< Top boundary of the image */
    long double y2; /**< Bottom boundary of the image */
    bitMap* image; /**< Pointer to the bitmap image to write to */
    int THRESHOLD = 100; /**< Threshold for Mandelbrot computation */

public:
    /**
     * Create a new Mandelbrot task for the specified rows and image parameters
     * @param s is the starting row
     * @param e is the ending row
     * @param w is the width of the image
     * @param h is the height of the image
     * @param _x1 is the left boundary of the image
     * @param _x2 is the right boundary of the image
     * @param _y1 is the top boundary of the image
     * @param _y2 is the bottom boundary of the image
     * @param img is a pointer to the bitmap image to write to
     */
    WorkerTask(int s, int e, int w, int h, long double _x1, long double _x2, long double _y1, long double _y2, bitMap* img);
    
    /**
     * Destroy a task
     */
    ~WorkerTask();

    /**
     * Run the task (in a thread)
     * @return Any new tasks created by this run
     */
    std::queue<task*>* runTask() override;

private:
    /**
     * Mandelbrot Z Function
     * Compute the number of Mandelbrot iterations needed to reach the threshold
     * @param x0 is the x-coordinate, the real part of the complex number
     * @param y0 is the y-coordinate, the imaginary part of the complex number
     * @return Threshold or the number of iterations before reaching it
     */
    int mandelbrotZ(long double x0, long double y0);

    /**
     * Convert an iteration count to a grayscale color
     * @param z is the iteration count
     * @return The grayscale color value
     */
    unsigned char grayscale(int z);
};

#endif