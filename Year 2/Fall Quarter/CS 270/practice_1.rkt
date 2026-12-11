#|
  CS 270 Math Foundations of CS
  Jeremy Johnson and Mark Boady
  Recursive implementations of some functions operating on lists.
  list?, length, append, reverse, numatoms, size, order, flatten
|#

#lang racket


(require rackunit)
(require rackunit/text-ui)


; A predicate to check if the input is a list
; Input: any
; Output: (boolean? (list? l)) which is #t if l is a list and #f otherwise

(define (list? l)
 (cond
     [(null? l) #t]
     [(cons? l) (list? (rest l))]
     [else #f]))

; Note that list? can be defined without cond but it is easier to
; read with cons.
; (define (list? l)
;     (if (null? l) #t (if (cons? l) (list? (rest l)) #f)

(define (listver2? l)
     (if (null? l) #t (if (cons? l) (listver2? (rest l)) #f)))

; Compute the length of the list L
; Input:  (list? L)
; Output:  (and (integer? (length l)) (not (negative? (length l))))
;   The length of a list is 0 if it is empty.
;   Otherwise it is 1 plus the length of the rest of the list.
;
(define length (lambda (L)
  (if (null? L)
      0
      (+ (length (rest L)) 1))))

; Determine if x is in l
; Input:  x any, (list? l)
; Output: (boolean? (member x l)) #t if x is in l and #f otherwise
(define (member x l)
  (cond
   [(null? l) #f]
   [(equal? x (first l)) #t]
   [else (member x (rest l))]))

; append two lists
; Input: (and (list? x) (list? y))
; Output: (list? (append x y)), which contains the elements of x followed
;         by the elements of y.
(define (append x y)
  (if (null? x)
    y
    (cons (first x) (append (rest x) y))))

; reverse the elements of a list
; Input: (list? l)
; Output: (list? (reverse l)) a list whose elements are those of l but
;         in the reverse order
(define (reverse l)
  (if (null? l)
    null
    (append (reverse (rest l)) (cons (first l) null))))

; reverse the elements of a list
; Input: (list? l)
; Output: (list? (reverse-aux x y)) a list whose elements are those
;         of x in reverse order followed by those in y
;         i.e. (append (reverse x) y)
(define (reverse-aux x y)
  (if (null? x)
    y
    (reverse-aux (rest x) (cons (first x) y))))

; reverse the elements of a list
; Input: (list? l)
; Output: (list? (reverselinear l)) a list whose elements are those
;         of l but in the reverse order
; Note: reimplementation using the tail recursive function reverse-aux
;       This implementation is O(n) instead of O(n^2)
(define (reverselinear x)
   (reverse-aux x null))

; A predicate to check if the input is an atom
; Input: any
; Output: (boolean? (atom? x)) #t if x is an atom #f otherwise
(define (atom? x)
  (not (cons? x)))

; return number of non-null atoms in x
; Input: any
; Output: (and (integer? (numatoms x)) (not (negative? (numatoms x))))
;         equal to the number of non-null atoms in x.
(define (numatoms x)
  (cond 
   [(null? x) 0]
   [(atom? x) 1]
   [(cons? x) (+ (numatoms (first x))
                 (numatoms (rest x)))]))

; Compute the size of the input
; Input: any
; Output: (and (integer? (size x)) (not (negative? (size x))))
;         equal to size of x, i.e. the number of calls to cons to
;         build x.
(define (size x)
  (cond 
   [(atom? x) 0]
   [(null? x) 0]
   [(cons? x)  (+ 1 (size (first x)) (size (rest x)))]))

; return the order = maximum depth of a list
; Input: any
; Output:  (and (integer? (order x)) (not (negative? (order x))))
;          equal to 0 if x is an atom and the maximum depth if x
;          is a list.
(define (order x)
  (cond 
   [(null? x) 0]
   [(atom? x) 0]
   [(cons? x)  (max (+ 1 (order (first x)))
                                (order (rest x)))]))

; return the order = maximum depth of a list
; Input: any
; Output:  (and (integer? (ordermap x)) (not (negative? (ordermap x))))
;          equal to 0 if x is an atom and the maximum depth if x
;          is a list.
; Note: reimplementation using map/reduce paradigm.
(define (ordermap x)
  (cond 
   [(null? x) 0]
   [(atom? x) 0]
   [(cons? x) (+ 1 (foldr max 0 (map ordermap x)))]))

; return a first order list containing all atoms in x
; Input: any
; Output: (list? (flatten x)) that contains all of the atoms in x
(define (flatten x)
  (cond
    [(null? x) x]
    [(atom? x) (list x)]
    [(cons? x) (foldr append '() (map flatten x))]))

(define-test-suite list-suite
  (check-equal? 
    (list? null) #t)

  (check-equal? 
    (list? 3) #f)

  (check-equal?
    (list? '(1 2 3)) #t)

  (check-equal?
     (length '()) 0)

  (check-equal?
     (length '(1 2 3)) 3)

  (check-equal?
     (append '(1 2 3) '(4 5 6)) '(1 2 3 4 5 6))

  (check-equal?
     (reverse '(1 2 3)) '(3 2 1))

  (check-equal?
     (reverse-aux '(1 2 3) '(4 5 6)) '(3 2 1 4 5 6))

  (check-equal?
     (reverselinear '(1 2 3)) '(3 2 1))

  (check-equal?
     (numatoms '(1 2 (3))) 3)

  (check-equal?
     (size '(1 2 (3))) 4)

  (check-equal?
     (order '(1 2 3)) 1)

  (check-equal?
     (order '(1 2 (3))) 2)

  (check-equal?
     (ordermap '(1 2 (3))) 2)

  (check-equal?
     (flatten '(1 2 (3))) '(1 2 3))
)
  
(run-tests list-suite 'verbose)
