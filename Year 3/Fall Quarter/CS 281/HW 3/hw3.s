.data

    A : .word 5, 4, 3, 2, 1, 10, 9, 8, 7, 6
    newline: .asciiz "\n"
    space: .asciiz " "

    .equ sz_A, 10


.text
    .globl main     # assembly directive that makes the symbol main
                    # global and this is where execution starts

main:
    #its a good practice to setup the arguments prior to making
    #a function call, sometimes this is not necessary but it is
    #a good habit to get into.
    la a0, A                # a0 = &A[0]
    li a1, sz_A             # a1 = sz_A
    jal print_array         # Call the print array function

    la a0, A                # a0 = &A[0]
    li a1, sz_A             # a1 = sz_A
    jal reverse             # Call the reverse function

    la a0, A                # a0 = &A[0]
    li a1, sz_A             # a1 = sz_A
    jal print_array         # Call the print array function
ret

# This is the reverse function...
# Reverse (a0 = &A[0], a1 = sz_A)
# After the call to reverse, the array A will be reversed
reverse:
    addi sp, sp, -4         # Make space in the stack pointer
    sw ra, 0(sp)            # Store the return address in stack

    li t0, 0                # Store first index of array in t0 (i)
    li t1, sz_A             # Load the size of array
    addi t1, t1, -1         # Store ast index of array in t1 (j)

    reverse_loop:
        bge t0, t1, reverse_end # If t0 >= t1, end loop

        mv a1, t0               # a1 = i (t0)
        mv a2, t1               # a2 = j (t1)
        jal swap                # Call swap function

        addi t0, t0, 1          # Increment i (t0)
        addi t1, t1, -1         # Decrement j (t1)
        j reverse_loop          # Jump back to the start of the loop

    reverse_end:
        lw ra, 0(sp)            # Restore the return address from stack
        addi sp, sp, 4          # Restore the stack pointer
        jr ra                   # Go back to main

# This is the swap function...
# swap (a0 = &A[0], a1 = i, a2 = j)
# After the call to swap, the elements at A[i] and A[j] will be swapped
swap:
    slli t2, a1, 2           # t2 = i * 4 (offset in bytes for A[i])
    slli t3, a2, 2           # t3 = j * 4 (offset in bytes for A[j])
    
    add t2, a0, t2           # t2 = address of A[i]
    add t3, a0, t3           # t3 = address of A[j]

    lw t4, 0(t2)             # Load A[i] into t4
    lw t5, 0(t3)             # Load A[j] into t5

    sw t5, 0(t2)             # Store t5 at A[i]
    sw t4, 0(t3)             # Store t4 at A[j]

    jr ra                   # Return to reverse

# This is the print_array function...
# print_arrray(a0 = &A[0], a1 = sz_A)
# This function should print the array. Use a space between 
# printing out each element and print a newline at the end.
print_array:
    addi sp, sp, -12        # Make space for three on the stack pointer
    sw ra, 0(sp)            # Store the return address from stack
    sw a0, 4(sp)            # Store a0 in the stack
    sw a1, 8(sp)            # Store a1 in the stack
    
    li t0, 0                # Initialize register t0 as index
    mv s0, a0               # Move the array address to s0

    print_loop:
        lw t1, 0(s0)        # Load word from array

        li a0, 1            # 1 is syscall for print_int
        mv a1, t1           # Load a1 with the int to print
        ecall

        li a0, 4            # 4 is syscall for print_str
        la a1, space        # Load a1 to print space
        ecall

        addi t0, t0, 1          # Increment the index t0 by 1
        addi s0, s0, 4          # Increment s0 by 4, which moves to the next array element
        lw a1, 8(sp)            # Reload array size from stack into a1
        bne t0, a1, print_loop  # Loop if index does not equal the size of the array 
    
    li a0, 4                # 4 is syscall for print_str
    la a1, newline          # Load a1 to print new line
    ecall

    lw ra, 0(sp)            # Restore the return address from stack
    lw a0, 4(sp)            # Restore a0 from stack
    lw a1, 8(sp)            # Restore a1 from stack
    addi sp, sp, 12         # Restore the stack pointer

    jr ra                   # Return to main