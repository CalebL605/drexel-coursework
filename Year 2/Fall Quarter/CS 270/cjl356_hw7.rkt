#lang racket
(require rackunit)
(require rackunit/text-ui)

;CS 270
;Homework 7
;Professor B. Char, M. Boady,  J. Johnson, and G. Long

;Important Rules:
;1.) You may not use loop constructs like while/for/sum. If used, your answer will get a zero.
;2.) If the instructions state something must be recursive, you will recieve a zero if it is not recursive.
;    Recursive helper functions are allowed (the main function not being recursive).
;3.) You may not use the set! command. If used, your answer will get a zero.
;4.) Using If/Cond to explicitly pass tests instead of following the instructions
;    will always result in a zero for that question.

;Each of the below questions has two parts.
;First, you will be asked to write a Racket function to solve a problem.
;Secondly, you will be asked to prove by induction that your
;Racket code has some property.


;---------------------------------------------------------------------
;---------------------------------------------------------------------
;---------------------------------------------------------------------
;Question 1a (10 points)
;Write a recursive function to compute
;the sum( 6*x^2 , x = 1..n) for a given n
;You must write a recursive function.
;If you use any iterative commands (for/loop/sum/etc you will receive a 0)

; Computes sum( 6*x^2 , x = 1..n)
; Input:  n an integer >= 1
; Output: an integer, the result of the summation
;Question 1
(define (spec_sum n)
  (if (= n 1)
      6
      (+ (* 6 (expt n 2)) (spec_sum (- n 1)))
  )
)
;end

;Test Bed
(display "Question 1a spec_sum Tests (5 points)\n")
(define-test-suite test_spec_sum
  (check-equal? (spec_sum 1) 6)
  (check-equal? (spec_sum 2) 30)
  (check-equal? (spec_sum 3) 84)
  (check-equal? (spec_sum 4) 180)
  (check-equal? (spec_sum 5) 330)
  (check-equal? (spec_sum 6) 546)
  (check-equal? (spec_sum 7) 840)
  (check-equal? (spec_sum 8) 1224)
  (check-equal? (spec_sum 9) 1710)
  (check-equal? (spec_sum 10) 2310)
)
(define q1a_score (- 10 (run-tests test_spec_sum 'verbose)))

;Question 1b (10 points)
;Prove by induction that
;for all integers n >= 1 -> (spec_sum n) = 2n^3+3n^2+n

;Give your proof below in comments

;Base Case:
;We prove that (spec_sum 1) = 21^3+31^2+1 = 6
;1. (spec_sum 1) ;Premise
;2. (if (= 1 1) 6 (+ (spec_sum  (- 1 1)) (* 6 (* 1 1)))) ; Apply definition of spec_sum
;3. (if #t 6 ...) ; Evaluate equals
;4. 6 ; Evaluate if

; Inductive Hypothesis:
; Assume for any integer m in range 1 <= m <= k
; we know that (spec_sum m) = 2m^3+3m^2+m

;We show this IH causes (spec_sum (+ m 1)) to return 2(m+1)^3+3(m+1)^2+(m+1) = 2m^3+9m^2+13m+6
;1. (spec_sum (+ m 1)) ;Premise
;2. (if (= (+ m 1) 1) 6 (+ (spec_sum  (- (+ m 1) 1)) (* 6 (* (+ m 1) (+ m 1))))) ; Apply definition of spec_sum
;3. (if #f 6 ...) ; Evaluate equals
;4. (+ (spec_sum  (- (+ m 1) 1)) (* 6 (* (+ m 1) (+ m 1)))) ; Evaluate if
;5. (+ (spec_sum  m) (* 6 (* (+ m 1) (+ m 1)))) ; Evaluate subtraction
;6. (+ (* 2 (exp (m 3))) (* 3 (exp (m 2))) m) (* 6 (* (+ m 1) (+ m 1)))) ; By IH
;7. 2m^3+3m^2+m + 6(m+1)^2 ; Rewrite algebraically
;8. 2m^3+3m^2+m + 6(m^2+2m+1) ; Expand
;9. 2m^3+3m^2+m + 6m^2+12m+6 ; Distribution
;10. 2m^3+9m^2+13m+6 ; Addition
;Conclusion: If the IH is true then (spec_sum (+ m 1)) will return 2(m+1)^3+3(m+1)^2+(m+1) = 2m^3+9m^2+13m+6

;By induction we proved that for all integers n >= 1 -> (spec_sum n) = 2n^3+3n^2+n
;---------------------------------------------------------------------
;---------------------------------------------------------------------
;---------------------------------------------------------------------
;Question 2 (10 points)
; Write a recursive function evenzeros to check if a list of integers
; contains an even number of zeros.
; Don't forget the base case and the necessary recursion. 

; Check if a list contains an even number of zeros
; Input:  L is a list of integers.
; Output: a boolean value which is true when an even number of the elements
;          in L is equal to zero and false otherwise.
; 0 is even, so the Null list should return true
;Question 2
(define (countzeros X)
  (if (null? X)
      0
      (if (equal? (first X) 0)
          (+ 1 (countzeros (rest X)))
          (countzeros (rest X))
      )
  )
)

(define (evenzeros X)
  (equal? (remainder (countzeros X) 2) 0)
)
;end
;Test Bed
(display "Question 2a evenzeros Tests (10 points)\n")
(define-test-suite test_even_zeros
  (check-equal? (evenzeros '()) #t)
  (check-equal? (evenzeros '(1)) #t)
  (check-equal? (evenzeros '(0)) #f)
  (check-equal? (evenzeros '(0 0)) #t)
  (check-equal? (evenzeros '(7 0)) #f)
  (check-equal? (evenzeros '(1 -2)) #t)
  (check-equal? (evenzeros '(0 0 1)) #t)
  (check-equal? (evenzeros '(4 0 1)) #f)
  (check-equal? (evenzeros '(1 0 8)) #f)
  (check-equal? (evenzeros '(0 11 0 -9)) #t)
)
(define q2a_score (- 10 (run-tests test_even_zeros 'verbose)))
;Question 2b (10 points)
;Prove by induction, algebra, and equational reasoning that
;If L contains an even number of zeros then (equal? (evenzeros L) #t)
;If L contains an odd number of zeros then (equal? (evenzeros L) #f)
;Hint:
;Assume two different list E with an even number and O with an odd number
;You need 4 cases (cons 0 E), (cons x E), (cons 0 O), (cons x O)
;Where, x!=0, E is a list with an even number of zeros and O is a list
;with an odd number of zeros.

; Base Case:
; 1. (evenzeros '()) ; Premise
; 2. (equal? (remainder (countzeros '()) 2) 0) ; Apply definition of evenzeros
; 3. (equal? (remainder (if (null? '()) 0 ...)) 2) 0) ; Apply definition of countzeros
; 4. (equal? (remainder (if (#t) 0 ...) 2) 0) ; Evaluate null?
; 5. (equal? (remainder 0 2) 0) ; Evaluate if
; 6. (equal? 0 0) ; Evaluate remainder
; 7. #t ; Evaluate equal
; Conclusion: (evenzeros '()) is #t for an empty list.

; Inductive Hypothesis:
; Assume that for any list X with an even number of zeros, (equal? (evenzeros X) #t),
; and for any list Y with an odd number of zeros, (equal? (evenzeros Y) #f).

; Inductive Case 1: (cons 0 E)
; Let E be a list with an even number of zeros and O be a list with an odd number of zeros.
; 1. (evenzeros (cons 0 E)) ; Premise
; 2. (equal? (remainder (countzeros (cons 0 E)) 2) 0) ; Apply definition of evenzeros
; 3. (equal? (remainder (countzeros O) 2) 0) ; (cons 0 E) = O
; 4. (equal? (remainder (odd number) 2) 0) ; Evaluate countzeros by IH
; 5. (equal? 1 0) ; Evaluate remainder
; 6. #f ; Evaluate equal
; Conclusion: (evenzeros (cons 0 E)) is #f.

; Inductive Case 2: (cons x E)
; Let E be a list with an even number of zeros.
; 1. (evenzeros (cons x E)) ; Premise
; 2. (equal? (remainder (countzeros (cons x E)) 2) 0) ; Apply definition of evenzeros
; 3. (equal? (remainder (countzeros E) 2) 0) ; (cons x E) = E
; 4. (equal? (remainder (even number) 2) 0) ; Evaluate countzeros by IH
; 5. (equal? 0 0) ; Evaluate remainder
; 6. #t ; Evaluate equal
; Conclusion: (evenzeros (cons x E)) is #t.

; Inductive Case 3: (cons 0 O)
; Let E be a list with an even number of zeros and O be a list with an odd number of zeros.
; 1. (evenzeros (cons 0 O)) ; Premise
; 2. (equal? (remainder (countzeros (cons 0 O)) 2) 0) ; Apply definition of evenzeros
; 3. (equal? (remainder (countzeros E) 2) 0) ; (cons 0 O) = E
; 4. (equal? (remainder (even number) 2) 0) ; Evaluate countzeros by IH
; 5. (equal? 0 0) ; Evaluate remainder
; 6. #t ; Evaluate equal
; Conclusion: (evenzeros (cons 0 O)) is #t.

; Inductive Case 4: (cons x O)
; Let O be a list with an odd number of zeros.
; 1. (evenzeros (cons x O)) ; Premise
; 2. (equal? (remainder (countzeros (cons x O)) 2) 0) ; Apply definition of evenzeros
; 3. (equal? (remainder (countzeros O) 2) 0) ; (cons x O) = O
; 4. (equal? (remainder (odd number) 2) 0) ; Evaluate countzeros by IH
; 5. (equal? 1 0) ; Evaluate remainder
; 6. #f ; Evaluate equal
; Conclusion: (evenzeros (cons x O)) is #f.

; By induction, we have shown that if L contains an even number of zeros, then (equal? (evenzeros L) #t),
; and if L contains an odd number of zeros, then (equal? (evenzeros L) #f).

;---------------------------------------------------------------------
;---------------------------------------------------------------------
;---------------------------------------------------------------------
;Q3a (10 Points)
;Write a recursive function duplicate that takes every element in a list
;and makes a second copy of the item.
;For example if we started with (1 2 3)
;then the duplicated list would be (1 1 2 2 3 3)


; Duplicates Elements in a list
; Input:  X a list
; Output: A new list with two copies of even value in X
;Question 3
(define (duplicate X)
  (if (null? X)
      null
      (cons (first X) (cons (first X) (duplicate (rest X)))))
)
;end
(display "Question 3a duplicate Tests (10 points)\n")
(define-test-suite test_duplicate
  (check-equal? (duplicate '()) '())
  (check-equal? (duplicate '(1)) '(1 1))
  (check-equal? (duplicate '(1 2)) '(1 1 2 2))
  (check-equal? (duplicate '(4 6)) '(4 4 6 6))
  (check-equal? (duplicate '((1) (2 3))) '((1) (1) (2 3) (2 3)))
  (check-equal? (duplicate '(4 5 6)) '(4 4 5 5 6 6))
  (check-equal? (duplicate '(7 8 9 10)) '(7 7 8 8 9 9 10 10))
  (check-equal? (duplicate '(1 2 3 4 5)) '(1 1 2 2 3 3 4 4 5 5))
  (check-equal? (duplicate '(9 9 9)) '(9 9 9 9 9 9))
  (check-equal? (duplicate '(1 4 5 6 4 3 4 5))
                '(1 1 4 4 5 5 6 6 4 4 3 3 4 4 5 5))
)
(define q3a_score (- 10 (run-tests test_duplicate 'verbose)))

;Q3b (10 Points)
;Prove By Induction
;(length (duplicate L)) = 2x where x is the length of list L
;You may use the following properties of length
;Length Property 1: (length '()) = 0 
;Length Property 2: If a is an object and B is a list
;(length (cons a B)) = (+ 1 (length B))
;You may Justify lines by saying [By Length Property 1]
;Hint: An equals can be used both ways.

; Base Case:
; For an empty list, the length of the duplicated list is 0.
; 1. (length (duplicate '())) ; Premise
; 2. (length (if (null? '()) null ...)) ; Apply definition of duplicate
; 3. (length (if (#t) null ...)) ; Evaluate null?
; 4. (length null) ; Evaluate if
; 5. (length '()) ; Apply definition of null
; 6. 0 ; By Length Property 1
; Conclusion: (length (duplicate '())) = 2 * 0 = 0

; Inductive Hypothesis:
; Assume that for any list L with length k, (length (duplicate L)) = 2k.

; Inductive Step:
; We need to prove that for any list M with length k+1, (length (duplicate M)) = 2(k+1).

; By Length Property 2: (length (cons a M)) = (+ 1 (length M))
; 1. (length (duplicate (cons a M))) ; Premise
; 2. (length (if (null? (cons a M)) null ...)) ; Apply definition of duplicate
; 3. (length (if (#f) null ...)) ; Evaluate null?
; 4. (length (cons (first (cons a M)) (cons (first (cons a M)) (duplicate (rest (cons a M)))))) ; Evaluate if
; 5. (length (cons a (cons a (duplicate (rest (cons a M)))))) ; Evaluate first
; 6. (length (cons a (cons a (duplicate M)))) ; Evaluate rest
; 7. (+ 1 (+ 1 (length (duplicate M)))) ; By Length Property 2
; 8. (+ 1 (+ 1 (* k 2))) ; By IH
; 9. 2k + 1 + 1 ; Rewrite Algebraically
; 10. 2k + 2 ; Evaluate Addition
; 11. 2(k + 1) ; Factor
; Conclusion: (length (duplicate (cons a M))) = 2(k + 1)

; By induction, we have shown that for any list L, (length (duplicate L)) = 2x where x is the length of list L.

;---------------------------------------------------------------------
;---------------------------------------------------------------------
;---------------------------------------------------------------------
;Question 4a (10pts)
;Write a recursive function (cut_end L) that removes the last element from the list

; Removes the last element in a list
; Input:  X non-empty a list
; Output: A new list with the last element removed
;Question 4
(define (cut_end L)
  (if (null? (rest L))
      null
      (cons (first L) (cut_end (rest L))))
)
;end

(display "Question 4a cut_end Tests (10 points)\n")
(define-test-suite test_cut_end
  (check-equal? (cut_end '(1)) '())
  (check-equal? (cut_end '(1 2)) '(1))
  (check-equal? (cut_end '(3 4 5)) '(3 4))
  (check-equal? (cut_end '( (1) (2) (3) )) '( (1) (2) ))
  (check-equal? (cut_end '((1 2 3 4))) '())
  (check-equal? (cut_end '((1 2) (3 4))) '((1 2)))
  (check-equal? (cut_end '(9 9 8)) '(9 9))
  (check-equal? (cut_end '(AND A B)) '(AND A))
  (check-equal? (cut_end '(NOT X)) '(NOT))
)
(define q4a_score (- 10 (run-tests test_cut_end 'verbose)))

;Question 4b
;Prove by Induction that (length (cut_end L)) = x-1, where x is the output of (length L)
;for all L where (length L) >= 1
;You may use the properties of length from Question 3

; Base Case:
; For a list with a single element, the length of the cut_end list is 0.
; 1. (length (cut_end '(a))) ; Premise
; 2. (length (if (null? (rest '(a)) null ...) ; Apply definition of cut_end
; 3. (length (if (#t) null ...) ; Evaluate null
; 4. (length null) ; Evaluate if
; 5. (length '()) ; Apply definition of null
; 6. 0 ; By Length Property 1
; Conclusion: (length (cut_end '(a))) = 1 - 1 = 0

; Inductive Hypothesis:
; Assume that for any list L with length k, (length (cut_end L)) = k - 1.

; Inductive Step:
; We need to prove that for any list M with length k+1, (length (cut_end M)) = (k + 1) - 1 = k.

; By Length Property 2: (length (cons a M)) = (+ 1 (length M))
; 1. (length (cut_end (cons a M))) ; Premise
; 2. (length (if (null? (cons a M)) null ...)) ; Apply definition of cut_end
; 3. (length (if (#f) null ...)) ; Evaluate null?
; 4. (length (cons (first (cons a M)) (cut_end (rest (cons a M))))) ; Evaluate if
; 5. (length (cons a (cut_end (rest (cons a M))))) ; Evaluate first 
; 6. (length (cons a (cut_end M))) ; Evaluate rest
; 7. (+ 1 (length (cut_end M))) ; By Length Property 2
; 8. (+ 1 (- k 1)) ; By IH
; 9. k - 1 + 1 ; Rewrite Algebraically
; 10. k ; Evaluate Addition
; Conclusion: (length (cut_end (cons a M))) = (k + 1) - 1

; By induction, we have shown that for any list L where (length L) >= 1,
; (length (cut_end L)) = x - 1, where x is the output of (length L).

;---------------------------------------------------------------------
;---------------------------------------------------------------------
;---------------------------------------------------------------------
;Question 5a (10pts)
;Write a recursive function (add_pairs L)
;that adds pairs of numbers.
;You may assume the length of L will always be even.

; Adds pairs of numbers
; Input:  L a list (the list must have even length)
; Output: A new list with pairs of elements added together.
;Question 5
(define (add_pairs L)
  (if (null? L)
      null 
      (cons (+ (first L) (first (rest L))) (add_pairs (rest (rest L)))))
)
;end

(display "Question 5a add_pairs Tests (10 points)\n")
(define-test-suite test_add_pairs
  (check-equal? (add_pairs '()) '())
  (check-equal? (add_pairs '(1 2)) '(3))
  (check-equal? (add_pairs '(1 2 3 4)) '(3 7))
  (check-equal? (add_pairs '(2 2 2 2)) '(4 4))
  (check-equal? (add_pairs '(0 -1 -2 3)) '(-1 1))
  (check-equal? (add_pairs '(1 1 1 1)) '(2 2))
  (check-equal? (add_pairs '(1 2 3 4 5 6 7 8)) '(3 7 11 15))
  (check-equal? (add_pairs '(9 9 9 9 9 9)) '(18 18 18))
  (check-equal? (add_pairs '(7 3 4 6 5 5)) '(10 10 10))
  (check-equal? (add_pairs '(-9 9 -8 8)) '(0 0))
  
)
(define q5a_score (- 10 (run-tests test_add_pairs 'verbose)))

;Question 5b
;Prove by Induction that (length (add_pairs L)) = 1/2*(length L)
;for all L where (even? (length L)) and (length L) >= 0
;You may use the properties of length from Question 3

; Base Case:
; For an empty list, the length of the add_pairs list is 0.
; 1. (length (add_pairs '())) ; Premise
; 2. (length (if (null? '()) null ...)) ; Apply definition of add_pairs
; 3. (length (if (#t) null ...)) ; Evaluate null?
; 4. (length null) ; Evaluate if
; 5. (length '()) ; Apply definition of null
; 6. 0 ; By Length Property 1
; Conclusion: (length (add_pairs '())) = 0 / 2 = 0

; Inductive Hypothesis:
; Assume that for any list L with an even length k, (length (add_pairs L)) = k / 2.

; Inductive Step:
; We need to prove that for any list M with an even length k+2, (length (add_pairs M)) = (k+2) / 2.

; By Length Property 2: (length (cons a M)) = (+ 1 (length M))
; 1. (length (add_pairs (cons a (cons b M)))) ; Premise
; 2. (length (if (null? (cons a (cons b M))) null ...)) ; Apply definition of add_pairs
; 3. (length (if (#f) null ...)) ; Evaluate null?
; 4. (length (cons (+ (first (cons a (cons b M))) (first (rest (cons a (cons b M)))) (add_pairs (rest (rest (cons a (cons b M))))))) ; Evaluate if
; 5. (length (cons (+ (first (cons a (cons b M))) (first (cons b M))) (add_pairs M))) ; Evaluate rest
; 6. (length (cons (+ a b) (add_pairs M))) ; Evaluate first
; 7. (+ 1 (length (add_pairs M))) ; By Length Property 2
; 8. (+ 1 (/ k 2)) ; By IH
; 9. ((k/2) + 1) ; Rewrite Algebraically
; 10. (k+2) / 2 ; Expand
; Conclusion: (length (add_pairs (cons a (cons b M)))) = (k + 2) / 2

; By induction, we have shown that for any list L where (even? (length L)) and (length L) >= 0, (length (add_pairs L)) = (length L) / 2.

;---------------------------------------------------------------------
;---------------------------------------------------------------------
;---------------------------------------------------------------------
;;;;;;;;;;;;;;Grade Summary;;;;;;;;;;;;;;;;;;;;;;;
(display "------Grade Summary------\n")
(display "Q1a Scored: ")
(display q1a_score)
(display "/10\n")
(display "Q1b Scored: ?/10 (Graded by TA)\n")
(display "Q2a Scored: ")
(display q2a_score)
(display "/10\n")
(display "Q2b Scored: ?/10 (Graded by TA)\n")
(display "Q3a Scored: ")
(display q3a_score)
(display "/10\n")
(display "Q3b Scored: ?/10 (Graded by TA)\n")
(display "Q4a Scored: ")
(display q4a_score)
(display "/10\n")
(display "Q4b Scored: ?/10 (Graded by TA)\n")
(display "Q5a Scored: ")
(display q5a_score)
(display "/10\n")
(display "Q5b Scored: ?/10 (Graded by TA)\n")


(define grand_total (+ q1a_score q2a_score q3a_score q4a_score q5a_score))
(display "\n")
(display "Total: ")
(display grand_total)
(display "/100\n")