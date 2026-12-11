/**
	@file
	@author Caleb Liang <cjl356@drexel.edu>
	@date February 15 2024
	@section DESCRIPTION

	This is the implementation file to test the average height of the BST.
 */

#include "heightExp.h"
#include "bst.h"
#include <stdio.h>
#include <stdlib.h>

/**
    Generate Random Trees and test heights. Print table of results.
*/
void heightExperiments(){
	printf("Experiments (N=Number Element, Table Shows Height)\n");
    printf("|   N  |   T1  |   T2  |   T3  |   T4  |   T5  |  Average |\n");
    printf("| ---- | ----- | ----- | ----- | ----- | ----- | -------- |\n");

	for(int n = 2; n <= 1024; n *= 2){
		double totalHeight = 0.0;
        printf("|%6d", n);

        for(int i = 0; i < 5; i++){
			BST* tree = newBST();
			for(int j = 0; j < n; j++){
				int value = rand() % 5000;
				insert(tree, value);
			}

            int h = height(tree);
            totalHeight += h;
            printf("|%7d", h);
            deleteBST(tree);
        }

        double averageHeight = totalHeight / 5.0;
        printf("|%10.2f|\n", averageHeight);
	}
}