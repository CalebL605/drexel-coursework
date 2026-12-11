[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/zlv0FHY2)
# CS 360 Homework 8: A Lambda Calculus Evaluator

Put anything else you want us to know here.

## Problem 1: Equational Reasoning

Prove that for all lists xs, sum (double xs) = 2 * sum xs.

Base Case: (xs = [])

    sum (double [])
    = {applying double}
    sum []
    = {applying sum}
    0
    = {zero property of multiplication}
    2 * 0
    = {unapplying sum}
    2 * sum []

Inductive Hypothesis:

    sum (double xs) = 2 * sum xs  

Inductive Case: 

    sum (double (x:xs))
    = {applying double}
    sum (2*x : double xs)
    = {applying sum}
    2*x + sum(double xs)
    = {inductive hypothesis}
    2*x + 2 * sum xs
    = {distributive law of multiplication}
    2 * (x + sum xs)
    = {unapplying sum}
    2 * sum(x:xs)

This proves the inductive case, so therefore by induction, we have shown that sum (double xs) = 2 * sum xs.

## Problem 5: Homework statistics

Please let us know how much time you spent on each problem. You may enter time using any format described [here](https://github.com/wroberts/pytimeparse). Please put your time estimates *on the same line* as the problem label, not on the following line.

Problem 1: 15m 

Problem 2: 10m

Problem 3: 45m

Problem 4: 15m
