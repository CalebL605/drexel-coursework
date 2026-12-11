/**
    @mainpage CS 260 - Homework 1
    @section Description

    This program will guess a number between 0 and 100 inclusive using binary search.
 */
/**
    @file
    @author Caleb Liang <cjl356@drexel.edu>
    @date 2024-01-12
    @section DESCRIPTION

    This file contains the binary search game function and the main function that runs the game
 */

#include <stdio.h>
#include <string.h>

/**
    Guesses a number between the inclusive lower and upper bound
    @param low is the inclusive lower bound of the game
    @param high is the inclusive upper bound of the game
    @return 0 for success and 1 for failure
 */
int binarySearchGame(int low, int high);

int main(){
    printf("Think of a number between 0 and 100.\n");
    printf("Responses:\n");
    printf("h or H means Higher\n");
    printf("l or L means Lower\n");
    printf("y or Y means yes this is the correct number\n");

    binarySearchGame(0, 100);

    return 0;
}

int binarySearchGame(int low, int high){
    int mid;
    char input[10];
    
    while(low <= high){
        mid = (low + high) / 2;

        printf("Is your number %d?\n", mid);
        fgets(input, sizeof(input), stdin);

        if(strlen(input) == 2){
            if(input[0] == 'y' || input[0] == 'Y'){
                printf("Thank you for playing.\n");
                return 0;
            }else if(input[0] == 'h' || input[0] == 'H'){
                low = mid + 1;
            }else if(input[0] == 'l' || input[0] == 'L'){
                high = mid - 1;
            }else{
                printf("Invalid input.\n");
            }
        }else{
            printf("Invalid input.\n");
        }
    }

    printf("Number not found.\n");
    return -1;
}