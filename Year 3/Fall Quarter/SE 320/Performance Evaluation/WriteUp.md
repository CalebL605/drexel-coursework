1. The benchmark harness is structured as it is because the operational profile is defined so we know the statistical approximation of what methods gets executed. Then is the initial run which is the warmup phase where the benchmark is executed once. This doesn't count toward the the min/max/average because as the warmup phase, it is to establish stable memory management and caching which produces an extremely slow run. Then it gets run ten times which gets measured to see the min/max/average of the runtime. The reason why there are multiple runs is because it accounts for outliers and allows for more robust statistics.


2. Reasonable Operational Profile:
    1. Logging Data Structure:
        1. Insert: 80%
        2. Delete: 10%
        3. Lookup: 10%

    2. Read-Heavy Database:
        1. Insert: 10%
        2. Delete: 10%
        3. Lookup: 80%

    3. Read-Only Database:
        1. Insert: 0%
        2. Delete: 0%
        3. Lookup: 100%


3. Performance Results:
    1. Logging Data Structure:
        1. Warmup time:             320572000ns
        2. Minimum iteration time:  110695100ns
        3. Maximum iteration time:  169948300ns
        4. Average iteration time:  130216310ns

    2. Read-Heavy Database:
        1. Warmup time:             193112400ns
        2. Minimum iteration time:  68073400ns
        3. Maximum iteration time:  148374800ns
        4. Average iteration time:  87826030ns  

    3. Read-Only Database:
        1. Warmup time:             80795200ns
        2. Minimum iteration time:  14999400ns
        3. Maximum iteration time:  18020900ns
        4. Average iteration time:  16357040ns


4. The operational profile with the highest throughput is the read-only profile because it executes the iterations the fastest out of the three operational profiles. The red-black tree might explain this outcome because insertions and deletions require the red-black tree to balance itself by rotating left or right, but reading doesn't need to. VisualVM confirms my hypothesis because when I ran CPU profiling on the read-heavy profile, the CPU profiling returned a 45.3% deletion, 37.4% insertion, and 12% read. This is a vast difference compared to the hard-coded operational profile of 10% deletion, 10% insertion, and 80% read. This shows that insertion and deletion slow down the profile which makes sense why the read-only profile has the highest throughput.


5. Yes, my warmup times are noticeably different from the "main" iteration times. We expect this significant difference because the cache hasn't been warmed yet so the first run is the warm-up which is the process of populating the cache so that later accesses to the cache are faster. 


6. The numbers for the operational profile tell us nothing about the performance of using the BST in a real application for a read-only workload because when the red-black tree gets instantiated for each run, it is initially empty. And because of that, in a read-only profile, where no inserts occur, the tree remains empty for the entire benchmark run. That means there are no real work being done so the numbers doesn't mean anything. 


7. The measurements would slow down by a factor of ten or more with instrumentation-based profiling enabled because it introduces overhead. Instrumentation-base profiling will add extra instructions to track and record a lot of details about each function call which slows the execution. Seeing how the benchmark harness makes a tons of function calls everytime the code is executed, it makes sense that the measurements will slow down by a factor of ten or more.


8. Throughputs based on the average execution time:
    1. Logging Data Structure: 7 requests/second
        130216310 / 1000000000 = 0.13021631
        1 / 0.13021631 = 7.68

    2. Read-Heavy Database: 11 requests/second
        87826030 / 1000000000 = 0.08782603
        1 / 0.08782603 = 11.39

    3. Read-Only Database: 61 requests/second
        16357040 / 1000000000 = 0.01635704
        1 / 0.01635704 = 61.14  


9. Number of concurrent remote users:
    1. Logging Data Structure: 92 concurrent remote users
        5 / 60 = 0.0833
        7.68 / 0.0833 = 92.2

    2. Read-Heavy Database: 136 concurrent remote users
        5 / 60 = 0.0833
        11.39 / 0.0833 = 136.73

    3. Read-Only Database: 733 concurrent remote users
        5 / 60 = 0.0833
        61.14 / 0.0833 = 733.97