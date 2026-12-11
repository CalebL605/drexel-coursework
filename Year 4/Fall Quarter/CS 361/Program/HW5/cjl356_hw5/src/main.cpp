/**
 * @mainpage CS 361 - Homework 5
 * @section Description
 *
 * This program uses threads to generate a Mandelbrot set as a Bitmap (BMP) image file. It will take in 
 * 5 command line arguments: the smallest x coordinate, the largest x coordinate, the smallest y coordinate,
 * the largest y coordinate, and the image file name. The program will then create a BMP image file using
 * a thread pool to compute the Mandelbrot set from the specified coordinates and a threshold of 100.
 * 
 */

/**
 * @file main.cpp
 * @author Caleb Liang <cjl356@drexel.edu>
 * @date 2025-11-07
 * @section DESCRIPTION
 *
 * This file contains the main function that sets up the Mandelbrot image generation using a thread pool.
 * It processes command line arguments, initializes the bitmap image, and assign the manager task to a 
 * thread to handle the Mandelbrot set computation.
 */

#include "threadPool.h"
#include "bmp.h"
#include "mandelbrotTask.h"
#include <iostream>

int main(int argc, char** argv){
    // Check for correct number of arguments
    if(argc != 6){
        std::cout << "Usage: " << argv[0] << " <x1> <x2> <y1> <y2> <image_filename>\n" << std::endl;
        return 1;
    }

    // Check that the coordinates are valid numbers
    long double x1, x2, y1, y2;
    try {
        x1 = std::stold(argv[1]);
        x2 = std::stold(argv[2]);
        y1 = std::stold(argv[3]);
        y2 = std::stold(argv[4]);
    } catch (...) {
        std::cout << "Error: Coordinates must be valid numbers.\n" << std::endl;
        return 1;
    }

    // Check that the coordinate ranges are valid
    if(x1 >= x2 || y1 >= y2){
        std::cout << "Error: Invalid coordinate ranges. Ensure that x1 < x2 and y1 < y2.\n" << std::endl;
        return 1;
    }

    // Get output filename
    std::string outputFilename = argv[5];

    // Calculate height based on width and aspect ratio
    int width = 1500;
    int height = static_cast<int>(width * (y2 - y1) / (x2 - x1));

    // Print image generation start message
    std::cout << "Generating Mandelbrot set image: " << outputFilename << " (" << width << "x" << height << ")" << std::endl;

    // Create bitmap image
    bitMap image(width, height);

    // Create thread pool
    threadPool pool;

    // Create one ManagerTask responsible for assigning all pixel tasks
    ManagerTask* manager = new ManagerTask(width, height, x1, x2, y1, y2, &image);
    pool.addWork(manager);

    // Start the thread pool to process tasks
    pool.start();

    // Save the generated image to file
    image.saveImage(outputFilename);

    // Print completion message
    std::cout << "Image generation complete!\n" << std::endl;

    // Exit program
    return 0;
}