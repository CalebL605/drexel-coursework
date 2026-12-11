.text           
	.globl  main 

main:
loop:
    li a0, 0x121        # syscall for interact with LEDs
    li a1, 0b01         # command to turn on green LED and off red LED
    ecall               
    li a0, 1000         # timer for sleep function 
    jal sleep           # calls the sleep function
    li a0, 0x121        # syscall for interact with LEDs
    li a1, 0b10         # command to turn on red LED and off green LED
    ecall
    li a0, 1000         # timer for sleep function 
    jal sleep           # calls the sleep function
j loop                  # jumps back to the loop


sleep:
    mv t0, a0               # moves the timer into t0 for safer manipulation
    sleep_loop:
        addi t0, t0, -1     # Decrement counter
        bnez t0, sleep_loop # Continue loop if t0 is not zero
ret                         # returns to where the function is called