|  Size  |    Merge   |    Quick   |    Heap    |
| ------ | ---------- | ---------- | ---------- |
|      8 |     0.0000 |     0.0000 |     0.0000 |
|     16 |     0.0000 |     0.0000 |     0.0000 |
|     32 |     0.0000 |     0.0000 |     0.0000 |
|     64 |     0.0000 |     0.0000 |     0.0000 |
|    128 |     0.0000 |     0.0000 |     0.0000 |
|    256 |     0.0000 |     0.0000 |     0.0000 |
|    512 |     0.0000 |     0.0000 |     0.0000 |
|   1024 |     0.0000 |     0.0000 |     0.0000 |
|   2048 |     0.0000 |     0.0000 |     0.0000 |
|   4096 |     1.0000 |     0.0000 |     0.0000 |
|   8192 |     1.0000 |     1.0000 |     0.0000 |
|  16384 |     2.0000 |     3.0000 |     8.0000 |
|  32768 |     6.0000 |     6.0000 |    16.0000 |
|  65536 |    11.0000 |    10.0000 |    24.0000 |
| 131072 |    22.0000 |    20.0000 |    48.0000 |

1) The fastest algorithm was the Quick Sort, it was 
    a tiny bit faster than mergesort, which could 
    be said that they were around the same in speed. 

2) The slowest algorithm was the Heap Sort. 

3) The timings did match the analysis in class because
    Heap Sort is technically O(2nlog2(n)) so it not an
    surprise when the timing in Heap Sort is about
    doubled when compared to Merge and Quick Sort.  

4) The hardest part of this assignment was the upheap
    and downheap functions. I spent quite some time on
    these functions before getting them right. However, 
    once I had those two functions implemented properly,
    implementing the rest of the Heap algorithm became 
    much easier.