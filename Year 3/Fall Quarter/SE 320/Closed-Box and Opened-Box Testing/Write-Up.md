1. 
When I did closed-box testing on my search routine, I first started with using equivalence partitioning. 
For invalid inputs, I created test cases for different combinations of invalid inputs to make sure I got 
the desired outcome when my search routine comes across them, and I also tested unsorted arrays. For
valid inputs, I tested arrays with various sizes while also testing to see if my search routine works 
when the searched for element appeared in different positions of the array. I also created multiple test 
cases for arrays containing duplicate elements, and because I decided to test my search routine with 
integers, I also tested negative elements. Next, I applied boundary value analysis and also tested edge 
cases. I considered array size boundaries, such as odd and even sized arrays, as well as super-large 
arrays to stress-test the algorithm. For the element to be searched for, I tested the smallest and 
largest positions in the array, along with minimum and maximum integer values. This ensured that edge 
conditions like the smallest and largest possible integer values were properly tested. 

Because I did open-box testing after my closed-box testing, I knew exactly what tests to use to get full 
code coverage. I first tested all three illegal argument exceptions. Then I tested an element found in a 
position of the array where all three paths in the loop are accessed in the code. Lastly, I tested the 
last path that wasn't accessed, the exception where an element was not found. And with these five test 
cases in my open-box testing, I got 100% branch coverage. 


2. 
The requirements regarding how to handle unsorted arrays were underspecified. I decided to not do 
anything to address this situation and to just ignore the fact that arrays can be unsorted. Usually, the 
search routine would not find the element to be searched for in an unsorted array, but there were 
circumstances where the search routine would be able to find the element in an unsorted array, which I 
included in my tests. Not only that, I also tested reversed sorted arrays to show that in most cases, 
binary search does not work on arrays that are not sorted from smallest to biggest.

These test cases are in closed-box tests because they were written based on the specification without 
any reference to the internal implementation of the binary search function. The tests simply checked the 
inputs and outputs, verifying that when an unsorted array was passed as input, the function would 
usually not find the element, or by luck, find the element in the array. 


3. 
Both of the approaches did not find any bugs in my implementation of the binary search routine. 
Closed-box tests focused on input and output behavior and can catch specification issues. In some 
scenarios, this can be useful because it ensures that the code works as expected according to the 
requirements. This way, when users who do not know anything about the implementation uses the function, 
it works without any error. Code-coverage-driven open-box tests ensured that all internal code paths 
were tested. In a scenario that this might be useful is that it could uncover potential logic bugs in 
rarely executed paths that closed-box testing might miss. This also shows why both these approaches 
complement each other as open-box testing might overlook potential discrepancies between actual and 
expected outputs but close-box testing fixes that problem.