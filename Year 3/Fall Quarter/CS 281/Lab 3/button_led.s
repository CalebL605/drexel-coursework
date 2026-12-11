.data

.text           
	.globl  main 

main:
loop:
    li a0, 0x122        # syscall to interact with the push buttons
    ecall               
    jal update_led      # calls the update_led functions
j loop                  # jumps back to the loop


update_led:
    addi sp, sp, -4     # Make spaces in the stack pointer
    sw ra, 0(sp)        #  Save the return address on the stack

    mv a1 ,a0           # a1 is what led to update
    li a0, 0x121        # syscall to interaction with the LEDs
    ecall

    #wait a little
    li a0, 500          # set timer for the sleep function
    jal sleep           # calles the sleep functions

    lw ra, 0(sp)        # Restore the return address from the stack
    addi sp, sp, 4      # Restore the stack pointer

    ret                 # returns to where the funtion is called

sleep:
    mv t0, a0
    sleep_loop:
        addi t0, t0, -1     # Decrement counter
        bnez t0, sleep_loop # Continue loop if t0 is not zero
ret                         # returns to where the function is called

