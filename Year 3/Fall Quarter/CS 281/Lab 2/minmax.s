.data

    A : .word 5, 4, 3, 2, 1, 10, 9, 8, 7, 6
    sz_A : .word 10
    min : .word 0x7FFFFFFF      #max signed value 2^31 - 1
    max : .word 0x80000000      #min signed value -2^31

    prompt_min: .asciiz "The minimum value in the array is: "
    prompt_max: .asciiz "The maximum value in the array is: "
    new_line:   .asciiz "\n"

.text
    .globl main     # assembly directive that makes the symbol main
                    # global and this is where execution starts

main:
    la s0, A        # s0 = &A[0]
    lw s1, sz_A     # s1 = size of array A
    la s2, min      # s2 = &min
    lw s2, 0(s2)    # s2 = min
    la s3, max      # s3 = &max
    lw s3, 0(s3)    # s3 = max
    li t0, 0        # t0 = 0, this is the index

minmax_loop:
    lw t1, 0(s0)            # Load word from memory at address in s0 into register t1
    blt t1, s2, store_min   # Compare smallest number
    bgt t1, s3, store_max   # Compare biggest number
    addi t0, t0, 1          # Increment the index by 1
    addi s0, s0, 4          # Move to the next array element
    bne t0, s1, minmax_loop # Loop if index does not equal the size of the array

# save the minimum and maximum value
    la t2, min
    la t3, max
    sw s2, 0(t2)
    sw s3, 0(t3)

#print the results
    #print the min prompt
    li a0, 4        # 4 is syscall for print_str
    la a1, prompt_min
    ecall

    # Print the min value
    la t1, min
    lw t1, 0(t1)
    li a0, 1        # 1 is syscall for print_int
    mv a1, t1
    ecall

    #print the newline
    li a0, 4        # 4 is syscall for print_str
    la a1, new_line
    ecall

    #print the max prompt
    li a0, 4        # 4 is syscall for print_str
    la a1, prompt_max
    ecall

    # Print the max value
    la t1, max
    lw t1, 0(t1)
    li a0, 1        # 1 is syscall for print_int
    mv a1, t1
    ecall

    #print the newline
    li a0, 4        # 4 is syscall for print_str
    la a1, new_line
    ecall

    #now exit
    li a0, 10       # Exit code for ecall
    ecall

# Method to update the minimum number
store_min:
    mv s2, t1       # Update s2 with the new minimum value
    j minmax_loop   # Jump back to the loop

# Method to update the maximum number
store_max:
    mv s3, t1       # Update s3 with the new maximum value
    j minmax_loop   # Jump back to the loop