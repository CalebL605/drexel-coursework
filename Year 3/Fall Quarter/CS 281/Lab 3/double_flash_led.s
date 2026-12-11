.text           
	.globl  main 

main:
loop:
    jal flash_led       # calls the flash_led function
    li a0, 1000         # sets sleep timer
    jal sleep           # calls the sleep function
j loop                  # jumps back to the loop

flash_led:
    addi sp, sp, -12    # makes three spaces in the stack pointer
    sw ra, 0(sp)        # stores the return address in the stack
    sw s0, 4(sp)        # stores s0 into the stack
    sw s1, 8(sp)        # stores s1 into the stack

    li s0, 0            # set counter to 0
    li s1, 2            # set flash limit to 2
flash_loop:
    beq s0, s1, flash_done  # check to see if counter has reached the limit
    addi s0, s0, 1      # update counter

    #turn on both LEDs
    li a0, 0x121
    li a1, 0b11
    ecall
    #wait a little
    li a0, 250
    jal sleep

    #turn off both LEDs
    li a0, 0x121
    li a1, 0b00
    ecall

     #wait a little
    li a0, 250
    jal sleep

    j flash_loop        # jumps back to flash loop

flash_done:
    lw ra, 0(sp)        # restore the return address from the stack
    lw s0, 4(sp)        # restore s0 from the stack
    lw s1, 8(sp)        # restore s1 from the stack
    addi sp, sp, 12     # restore the stack pointer
    ret                 # returns the where the function was called

sleep:
    mv t0, a0
    sleep_loop:
        addi t0, t0, -1     # Decrement counter
        bnez t0, sleep_loop # Continue loop if t0 is not zero
ret                         # return to where the function was called