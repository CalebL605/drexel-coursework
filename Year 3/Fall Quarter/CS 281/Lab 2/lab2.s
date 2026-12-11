.data
    A : .word 1, 2, 3, 4, 5, 6, 7, 8, 9, 10
    sum : .word 0

    prompt: .asciiz "The sum of the array is: "
    new_line: .asciiz "\n"

.text
    .globl main     # assembly directive that makes the symbol main
                    # global and this is where execution starts
main:
    la s0, A        # s0 = &A[0]
    
    # Calculate the size of the array A
    la s1, sum      # t0 = address of sum
    sub s1, s1, s0  # s1(sz_A_in_bytes) = &sum - &A 
    srli s1, s1, 2  # s1(sz_A_in_words) = sz_A_in_bytes / 4

    li t0, 0        # t0 = 0 i will be the index
    # we will use t1 to store the current array element
    li t2, 0        # t2 = 0 sum will be stored here

    #for each array element we will be first calculating the
    #address using A[i] = &A + (i * 4)

sum_loop:
    lw t1, 0(s0)            # Load word from memory at address in s0 into register t1
    add t2, t2, t1          # Add the value in t1 to t2 
    addi t0, t0, 1          # Increment the index 't0' by 1
    addi s0, s0, 4          # Increment 's0' by 4, which moves to the next array element
    bne t0, s1, sum_loop    # Loop if index 't0' does not equal the size of the array 's1' 

#now save the total in sum variable which is in t2
    la t0, sum
    sw t2, 0(t0)

#print the results
    #print the prompt
    li a0, 4        # 4 is syscall for print_str
    la a1, prompt
    ecall

    # Print the sum value
    la t1, sum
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