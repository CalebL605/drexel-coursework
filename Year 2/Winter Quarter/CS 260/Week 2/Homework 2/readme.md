|    Size |     Bubble |     Insert |      Merge |      Quick |
|       8 |     0.0000 |     0.0000 |     0.0000 |     0.0000 |
|      16 |     0.0000 |     0.0000 |     0.0000 |     0.0000 |
|      32 |     0.0000 |     0.0000 |     0.0000 |     0.0000 |
|      64 |     0.0000 |     0.0000 |     0.0000 |     0.0000 |
|     128 |     0.0000 |     0.0000 |     0.0000 |     0.0000 |
|     256 |     0.0000 |     0.0000 |     0.0000 |     0.0000 |
|     512 |     1.0000 |     0.0000 |     0.0000 |     0.0000 |
|    1024 |     1.0000 |     1.0000 |     0.0000 |     0.0000 |
|    2048 |     5.0000 |     2.0000 |     0.0000 |     0.0000 |
|    4096 |    17.0000 |    10.0000 |     1.0000 |     0.0000 |
|    8192 |    84.0000 |    47.0000 |     1.0000 |     1.0000 |
|   16384 |   493.0000 |   194.0000 |     2.0000 |     3.0000 |
|   32768 |  3181.0000 |   996.0000 |     6.0000 |     6.0000 |
|   65536 | 11031.0000 |  3533.0000 |    11.0000 |    10.0000 |
|  131072 | 52614.0000 | 12290.0000 |    22.0000 |    20.0000 |

Q1) The fastest algorithm was the quicksort, it was a tiny bit 
    faster than mergesort, which could be said that they were 
    around the same in speed. 

Q2) The slowest algorithm was bubble sort, no surprise there. 

Q3) The timings did match the analysis in class, Bubble being 
    O(n^2), Insert being O(n) or O(n^2), Merge being O(nlog(n)), 
    and Quick being O(nlog(n)) or worst case scenario, O(n^2).

Q4) The hardest part was implementing randomized index selection
    into the quicksort function. It took a while for me to find a
    way to implement it without having the pivot lost in the for 
    loop. 