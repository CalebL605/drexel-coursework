/**
 * @file sequenceTask.cpp
 * @author Caleb Liang <cjl356@drexel.edu>
 * @date 2025-12-05
 * @section Description
 * 
 * Implementation of the sequenceTask class that checks Rules 5 & 6 of the NS1D0 sequence and sends 
 * valid sequences to the output channel.
 */

#include "sequenceTask.h"

// Constructor
sequenceTask::sequenceTask(const std::vector<int>& seq, channel<std::vector<int>>* outChannel, int n,
                           const std::vector<std::pair<int,int>>& rule5Pairs,
                           const std::vector<std::pair<int,int>>& rule6Pairs){
    this->seq = seq;
    this->outChannel = outChannel;
    this->n = n;
    this->rule5Pairs = rule5Pairs;
    this->rule6Pairs = rule6Pairs;
}

// Destructor
sequenceTask::~sequenceTask(){
    // Nothing to do
}

// Run the validation task
std::queue<task*>* sequenceTask::runTask(){
    // Check if sequence passes Rules 5 & 6
    if(passesRule5() && passesRule6()){
        outChannel->send(seq);
    }
    // Nothing new to return
    return nullptr;
}

bool sequenceTask::passesRule5(){
    // Loop through each pair (x, y) to check
    for(auto& pair : rule5Pairs){
        int x = pair.first; 
        int y = pair.second;
        bool hasX = false;
        bool hasY = false;

        // Check the sequence for x and y
        for(int val : seq){
            if(val == x){
                hasX = true;
            }
            if(val == y){
                hasY = true;
            }
        }

        // If both x and y are present, Rule 5 is violated
        if(hasX && hasY){
            return false;
        }
    }
    // Rule 5 is satisfied
    return true;
}

bool sequenceTask::passesRule6(){
    // Calculate the differences between consecutive elements
    std::vector<int> diffs;
    for(int i = 1; i < seq.size(); i++){
        int diff = seq[i] - seq[i - 1];
        // Adjust for negative differences
        if(diff < 0){
            diff += n;
        }
        diffs.push_back(diff);
    }

    // Make a copy of Rule 6 pairs to track found pairs
    std::vector<std::pair<int, int>> remainingPairs = rule6Pairs;

    // Loop through the differences
    for(int d : diffs){
        bool found = false;

        // Loop through remaining pairs to see if diff matches any
        for(int i = 0; i < remainingPairs.size();){
            int x = remainingPairs[i].first;
            int y = remainingPairs[i].second;

            // Check if the current difference matches the pair (x, y)
            if(d == x || d == y){
                // Remove the found pair from remaining pairs
                remainingPairs.erase(remainingPairs.begin() + i);
                found = true;
                // Do not increment i since we removed an element
            }else{
                i++;
            }
        }

        // If no matching pair was found for this difference, Rule 6 is violated
        if(!found){
            return false;
        }
    }
    // Rule 6 is satisfied
    return true;
}