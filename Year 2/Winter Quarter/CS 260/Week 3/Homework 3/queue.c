/**
		@file
		@author Caleb Liang <cjl356@drexel.edu>
		@date 1/22/2024
		@section DESCRIPTION

		This is the implementation file for a classic queue data structure 
        and the solution to the josephus puzzle using queues.
 */

#include "queue.h"
#include <stdio.h>
#include <stdlib.h>

Queue *newQueue(){
    Queue *queue = (Queue *)malloc(sizeof(Queue));
    queue->head = NULL;
    queue->tail = NULL;
    return queue;
}

char isEmpty(Queue *Q){
    return Q->head == NULL;
}

void enqueue(int v, Queue *Q){
    Node *newNode = (Node *)malloc(sizeof(Node));
    newNode->value = v;
    newNode->next = NULL;

    if(isEmpty(Q)){
        Q->head = newNode;
        Q->tail = newNode;
    }else{
        Q->tail->next = newNode;
        Q->tail = Q->tail->next;
    }
}

int front(Queue *Q){
    if(isEmpty(Q)){
        return -1;
    }else{
        return Q->head->value;
    }
}

void dequeue(Queue *Q){
    if(isEmpty(Q)){
        return;
    }

    Node *temp = Q->head;
    Q->head = Q->head->next;
    free(temp);

    if(isEmpty(Q)){
        Q->tail = NULL;
    }
}

void printQueue(Queue *Q){
    if(isEmpty(Q)){
        printf("Queue is empty.\n");
        return;
    }

    printf("Queue: ");
    Node *current = Q->head;
    while (current != NULL) {
        printf("%d ", current->value);
        current = current->next;
    }
    printf("\n");
}

void josephus(int n, int m){
    Queue *queue1 = newQueue();
    Queue *queue2 = newQueue();

    for(int i = 0; i < n; i++){
        enqueue(i, queue1);
    }
    
    //printf("Order Eliminated:\n");
    int index = 1;
    while(!isEmpty(queue1)){
        while(!isEmpty(queue1)){
            if(index == m){
                printf("%d ", front(queue1));
                index = 1;
            }else{
                enqueue(front(queue1), queue2);
                index++;
            }
            dequeue(queue1);
        }

        while(!isEmpty(queue2)){
            if(index == m){
                printf("%d ", front(queue2));
                index = 1;
            }else{
                enqueue(front(queue2), queue1);
                index++;
            }
            dequeue(queue2);
        }
    }
    printf("\n");
}