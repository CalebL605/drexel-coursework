/**
 * @file sequenceTask.h
 * @author Caleb Liang <cjl356@drexel.edu>
 * @date 2025-12-05
 * @section Description
 * 
 * The worker pool task that checks Rules 5 & 6 of the NS1D0 sequence and sends the valid sequences 
 * to the output channel.
 */
#ifndef _SEQUENCE_TASK_H_
#define _SEQUENCE_TASK_H_

#include <vector>
#include <queue>
#include "task.h"
#include "channel.h"

/**
 * A task that checks Rules 5 & 6 of the NS1D0 sequence.
 */
class sequenceTask : public task {
private:
    std::vector<int> seq; /**< The NS1D0 sequence to validate. */
    channel<std::vector<int>>* outChannel; /**< The channel to send valid sequences to. */
    int n; /**< The order of the sequence. */ 
    std::vector<std::pair<int, int>> rule5Pairs; /**< The pairs to check for in Rule 5. */
    std::vector<std::pair<int, int>> rule6Pairs; /**< The pairs to check for in Rule 6. */
 
public:
    /**
     * Create a new NS1D0 sequence validation task.
     * @param seq The NS1D0 sequence to validate.
     * @param outChannel The channel to send valid sequences to.
     * @param n The order of the sequence.
     * @param rule5Pairs The pairs to check for in Rule 5.
     * @param rule6Pairs The pairs to check for in Rule 6.
     */
    sequenceTask(const std::vector<int>& seq, channel<std::vector<int>>* outChannel, int n, 
                 const std::vector<std::pair<int, int>>& rule5Pairs,
                 const std::vector<std::pair<int, int>>& rule6Pairs);
    /**
     * Destroy the sequence validation task.
     */
    ~sequenceTask();
    /**
     * Run the validation task in a thread.
     * @return nullptr because no new tasks should be produced.
     */
    std::queue<task*>* runTask() override;

private:
    /**
     * Check if the sequence passes Rule 5.
     * @return true if the sequence passes Rule 5, false otherwise.
     */
    bool passesRule5();
    /**
     * Check if the sequence passes Rule 6.
     * @return true if the sequence passes Rule 6, false otherwise.
     */
    bool passesRule6();
};

#endif