# Starter template for Lab 3
# I attempted all three extra credit options
.data
                   #76543210
    digits: .word 0b00111111,   # 0
            .word 0b00000110,   # 1   
            .word 0b01011011,   # 2
            .word 0b01001111,   # 3
            .word 0b01100110,   # 4
            .word 0b01101101,   # 5
            .word 0b01111101,   # 6
            .word 0b00000111,   # 7
            .word 0b01111111,   # 8
            .word 0b01100111    # 9
    digit_msk : .word 0b111111111111111
    digit_max : .word 100
    digits_sz : .word 10

    blink_times : .word 5       # extra credit #1 : blink amount

.text   
# some useful constants that you might want to use in your program to improve
#readability    
.equ LEFT_PRESS, 0b10
.equ RIGHT_PRESS, 0b01
.equ NO_PRESS, 0b00

.equ MIN_VAL, 0
.equ MAX_VAL, 99    
	.globl  main 

main:

#start by initializing the LCD, write 0 to the display
li s0, 0
mv a0,s0
jal write_lcd

#this is the main loop that will run forever
loop:
    #we will be using register s0 to hold the current counter value
    #the adjust_counter function will render the next value and return
    #it in a0.  Note the adjusted value will be INCREMENTED if the
    #left button is pressed, and DECREMENTED if the right button is
    #pressed. Note that we start by getting the current state of the
    #pushbutton by making ecall 0x122.
    li a0, 0x122
    ecall
    mv a1, s0
    jal adjust_counter  #adjust_counter(button_state, current_counter)
    mv s0, a0
j loop
  
    ret                 #you will never get here but its god practice

#this function accepts the state of the buttons in a0, and the current counter 
#value in a1 and will adjust it based on the button press state.  
adjust_counter:

    #you can change this, but in my implmentation I saved s0 and ra on the stack
    addi sp, sp, -8
    sw s0, 4(sp)
    sw ra, 0(sp)

    #STEP 1, take the appropriate action based on the button press
    mv s0, a1 #hold the current counter in s0
    li t0, NO_PRESS
    beq a0, t0, exit_adj_counter
    li t0, LEFT_PRESS
    beq a0, t0, dec_counter
    li t0, RIGHT_PRESS
    beq a0, t0, inc_counter
    j err_counter

    # function to decrement counter
    dec_counter:
        li t1, MIN_VAL              # load minimum value, 0, to t1
        beq s0, t1, err_counter     # If counter is at 0, show error
        addi s0, s0, -1             # Otherwise, decrement counter
        mv a0, s0                   # Update a0 with new counter to display
        jal write_lcd               # Update display
        j flash_even_odd_led        # Jump to flash_even_odd_led

    # function to increment counter
    inc_counter:        
        li t1, MAX_VAL              # load maximum value, 99, to t1
        beq s0, t1, err_counter     # If counter is at 99, show error
        addi s0, s0, 1              # Otherwise, increment counter
        mv a0, s0                   # Update a0 with new counter
        jal write_lcd               # Update display to display
        j flash_even_odd_led        # Jump to flash_even_odd_led
    
    # function to handle increment error
    err_counter:
        la a0, blink_times          # set a0 to address of blink_times
        lw a0, 0(a0)                # set the flash limit to blink times
        jal flash_led               # call the flash_led function

# Update the LEDs based on odd/even
flash_even_odd_led:
    li t0, 1                # Load immediate 1 to t0
    and t1, s0, t0          # Check if s0 is odd
    beqz t1, even_value     # If its zero, call the even_value function

    # Odd value - turn on red LED
    li a0, 0x121            # Syscall to interact with LEDs
    li a1, 0b10             # Set red LED on and green LED off
    ecall

    j exit_adj_counter      # Jump to exit_adj_counter

# Even value - turn on green LED
even_value:
    li a0, 0x121            # Syscall to interact with LEDs
    li a1, 0b01             # Set green LED on and red LED off
    ecall

# Check if current value is a power of 2
check_power_of_2:
    beqz s0, exit_adj_counter       # If s0 is 0, call exit_adj_counter function
    addi t0, s0, -1                 # t0 = s0 - 1
    and t0, s0, t0                  # t0 = s0 AND (s0 - 1)
    bnez t0, exit_adj_counter       # If not zero, call exit_adj_counter function

    # If it is a power of 2, turn on both LEDs
    li a0, 0x121                    # Syscall to interact with LEDs
    li a1, 0b11                     # Turn on both LEDs
    ecall

#we are done restore the stack properly and return the next counter state in
#register a0   
exit_adj_counter:
    mv a0, s0
    lw ra, 0(sp)
    lw s0, 4(sp)
    addi sp, sp, 8
    ret

#This function writes the counter value passed in register a0 to the LCD
write_lcd:
    #setup stack, again you can change this if you want. 
    addi sp, sp, -4
    sw ra, 0(sp)

    #digit is in a0
    jal extract_bcd     # a0 = 10's place, a1 = 1's place
    jal encode_digit    # a0 = encoded for 7 segment display
    mv a1, a0           # a1 = argument for 7 segment display update

    #now get the mask
    la t0, digit_msk
    lw a2, 0(t0)

    #a1 and a2 args are now setup
    li a0, 0x120        # syscall for the 7 segment display
    ecall

    #restore the stack
    lw ra, 0(sp)
    addi sp, sp, 4
    ret

#accepts a number and returns the bitfield for the 
#seven segment display
extract_bcd:
    # Load the input number from a0
    mv t0, a0           # t0 = input number

    # Extract the 10's place by dividing by 10
    li t1, 10           # t1 = 10
    div t2, t0, t1      # t2 = t0 / 10 (10's place)
    rem t3, t0, t1      # t3 = t0 % 10 (1's place)

    # Store the results in a0 and a1
    mv a0, t2           # a0 = 10's place
    mv a1, t3           # a1 = 1's place

    # Return from the function
    ret

encode_digit:
    # Load the input 10s place from a0
    
    # Calculate the address of the digit table
    la t0, digits       # t1 = &digits[0]

    # Calculate the offset for the digit table
    slli a0, a0, 2      # Table offset for 10's place
    slli a1, a1, 2      # Table offset for 1's place

    add t1, t0, a0      # address of 10's place digit
    add t2, t0, a1      # address of 1's place digit
    lw a0, 0(t1)        # a0 = 10's place digit
    lw a1, 0(t2)        # a1 = 1's place digit

    # Combine the 10's and 1's place digits
    slli a0, a0, 8      # Shift 10's place to the left
    or a0, a0, a1       # Combine 10's and 1's place

    #a0 now has the bitfield for the seven segment display
    # [ digit 10's place ][ digit 1's place ]
    ret

flash_led:
    addi sp, sp, -12    # makes three spaces in the stack pointer
    sw ra, 0(sp)        # stores the return address in the stack
    sw s0, 4(sp)        # stores s0 into the stack
    sw s1, 8(sp)        # stores s1 into the stack

    li s0, 0            # set counter to 0
    mv s1, a0           # set flash limit to a0

    flash_loop:
        beq s0, s1, flash_done  # check to see if counter has reached the limit
        addi s0, s0, 1          # update counter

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

        j flash_loop            # jumps back to flash loop

flash_done:
    lw ra, 0(sp)        # restore the return address from the stack
    lw s0, 4(sp)        # restore s0 from the stack
    lw s1, 8(sp)        # restore s1 from the stack
    addi sp, sp, 12     # restore the stack pointer
    ret                 # returns the where the function was called

#you might find it helpful to include the sleep helper I have been using
#in my sample code. 
sleep:
    mv t0, a0
    sleep_loop:
        addi t0, t0, -1  # Decrement counter
        bnez t0, sleep_loop  # Continue loop if t0 is not zero
ret