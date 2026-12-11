1. 
2) 
It was necessary to save 8 bytes (2 words) on the stack for each call to multiply() because we need to first save the return address and the value that gets recursively added. We need to save the return address because jal gets called a lot in this recursive function, so we need to know which return address to jump to since it changes each recursive call. We need to save the value because each recursive call will save the value to stack which then when we get the stack, it will return the right amount of the value to be added to complete the multiplication. 

3) 
The line of code 'sw a0, 4(sp)' helps to achieve this because on each recursive call, the input value at a0 gets stored into the stack pointer, so when we finally add enough input values into stack, the recursive call will then modify a0 to hold the return value since we do not need the input value anymore since what we need is already in the stack pointer.

4) Stack Values Are Below: 
START
ra = 0x00000024, a0 = 5

ra = 0x00000024, a0 = 5
ra = 0x00000068, a0 = 5

ra = 0x00000024, a0 = 5
ra = 0x00000068, a0 = 5
ra = 0x00000068, a0 = 5

ra = 0x00000024, a0 = 5
ra = 0x00000068, a0 = 10

ra = 0x00000024, a0 = 15
END


3. 
2) Stack Values Are Below:
START
ra = 0x00000014, a0 = 4

ra = 0x00000014, a0 = 4
ra = 0x00000054, a0 = 3

ra = 0x00000014, a0 = 4
ra = 0x00000054, a0 = 3
ra = 0x00000054, a0 = 2

ra = 0x00000014, a0 = 4
ra = 0x00000054, a0 = 3
ra = 0x00000054, a0 = 2
ra = 0x00000054, a0 = 1

ra = 0x00000014, a0 = 4
ra = 0x00000054, a0 = 3
ra = 0x00000054, a0 = 2

ra = 0x00000014, a0 = 4
ra = 0x00000054, a0 = 6

ra = 0x00000014, a0 = 24
END

3) 
I attempled the extra credit enhancement.