;;
;; DO NOT REMOVE THESE TWO LINES
;;
#lang racket
(provide (all-defined-out))

;;
;; Problem 1
;;
;; Number Integer -> Number
;;
;; Compute the falling factorial x to the n falling
;;

(define (falling x n)
  (if (= n 0)
      1
      (* x (falling (- x 1) (- n 1)))))

;;
;; Problem 2
;;
;; Integer Integer -> Integer
;;
;; Compute the Stirling number of the second kind, n subset k
;;

(define (S n k)
  (if (= n k)
      1
      (if (or (= n 0) (= k 0))
          0
          (+ (* k (S (- n 1) k)) (S (- n 1) (- k 1))))))

;;
;; Problem 3
;;
;; List List -> List
;;
;; Produce a list of pairs where the first element of each pair is take from
;; the first arguments xs and the second element of each pair is taken from the
;; second argument, ys.
;;

(define (zip xs ys)
  (if (null? xs)
      null
      (cons (cons (car xs) (car ys)) (zip (cdr xs) (cdr ys)))))

;;
;; Problem 4
;;
;; ((Any -> Any) -> Integer) -> (Any -> Any)
;;
;; Compute f composed with itself n times.
;; (pow f 0) is the identity function
;; (pow f 1) is f
;;

(define (pow f n)
  (if (= n 0)
      (lambda (x) x)
      (lambda (x) (f ((pow f (- n 1)) x)))))

;;
;; Problem 5
;;
;; (Any -> Number) -> List -> Any
;;
;; Compute the element x in xs for which (f x) is greatest.
;;

(define (argmax f xs)
  (if (null? (rest xs))
    (first xs)
    (let ([best_of_rest (argmax f (rest xs))])
      (if (> (f (first xs)) (f best_of_rest))
        (first xs)
        best_of_rest))))
