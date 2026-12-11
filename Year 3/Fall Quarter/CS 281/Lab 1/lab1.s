.text
    .globl _start

_start:
    li t0, 0                # Initialize t0 to 0
    li t1, 10               # Load constant 10 decimal into t1
    li t2, 0x14             # Load constant 0x14 into t2
    add t0, t1, t2          # t0 = t1 + t2 (t0 = 10 + 0x14)
    addi t0, t0, 0b1000110  # Add binary constant 0b1000110 to t0

    li a0, 10               # Exit code for ecall
    ecall                   # Make syscall to exit program