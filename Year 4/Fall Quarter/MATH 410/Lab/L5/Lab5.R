---
output: pdf_document
---
```{r}
# Math 410 Lab 5

# Section 2

#prob = dpois(x, mu) where mu = lambda * t

# Example
x = 70
lambda = 100
t = 0.5

mu = lambda * t
mu

prob = dpois(x, mu)
prob

# Exercise 2.1
lambda = 4
t = 5

mu = lambda * t
mu

x = 0:9
dpois(x, mu)
sum(dpois(x, mu))
prob = 1 - sum(dpois(x, mu))
prob

x = 10:100
dpois(x, mu)
prob = sum(dpois(x, mu))
prob

# Exercise 2.2
# x = 0 to 10

# Part A
binomial_prob = dbinom(0:10, 785, 0.002)
binomial_prob
sum(binomial_prob)
barplot(binomial_prob, names.arg=0:10, main="Binomial Distribution for Typos",
        xlab="Number of Typos", ylab="Probability", col="blue")

# Part B
lambda = 0.002
t = 785

mu = lambda * t
mu

poisson_prob = dpois(0:10, mu)
poisson_prob
sum(poisson_prob)
barplot(poisson_prob, names.arg=0:10, main="Poisson Distribution for Typos",
        xlab="Number of Typos", ylab="Probability", col="red")

# Exercise 2.3
# Part A
lambda = 3
t = 250/1000

mu = lambda * t
mu

dpois(2, mu)

# Part B
sum(dpois(0:1, mu))
prob = 1 - sum(dpois(0:1, mu))
prob

# Part C
lambda = 3
t = 2

mu = lambda * t
mu

sum(dpois(6:9, mu))

# Exercise 2.4
lambda = 3
t = 1

mu = lambda * t
mu

prob = dpois(0:6, mu)
prob
sum(prob)

barplot(prob, names.arg=0:6, main="Poisson Distribution for Earthquakes",
        xlab="Number of Earthquakes", ylab="Probability", col="green")

# Section 3

# Example

# Let Event A = Person has diabetes
# Let Event A' = Person does not have diabetes

# Let Event B = Person tests positive
# Let Event B' = Person does not test positive

# P(A) = .12
# P(A') = 1 - .12 = .88

# P(B|A) = .86
# P(B|A') = .10

# Compute P(A|B)
num = .86 * .12
den = .86 * .12 + .10 * .88
cond_prob = num / den
cond_prob

# Exercise 3.1

# Let Event A = Person drives car
# Let Event B = Person walks
# Let Event C = Person ride the bus

# Let Event D = Person was late
# Let Event D' = Person was not late

# P(A) = .30
# P(B) = .30
# P(C) = .40

# P(D|A) = .03
# P(D|B) = .10
# P(D|C) = .07

# Part A
# Finding P(C|D)
num = .07 * .40
den = .03 * .30 + .10 * .30 + .07 * .40
cond_prob = num / den
cond_prob

# Part B
# Finding P(B|D')

# P(D'|B) = 1 - .10 = .90
# P(D') = 1 - P(D)

num = .90 * .30
den = 1 - (.03 * .30 + .10 * .30 + .07 * .40)
cond_prob = num / den
cond_prob

# Exercise 3.2

# Let Event A = Part contains defects
# Let Event A' = Part does not contain defects

# Let Event B = Machine spots defects
# Let Event B' = Machine does not spot defects

# P(A) = .02
# P(A') = 1 - .02 = .98

# P(B|A) = .97
# P(A|B) = .96

# Finding P(B|A')
# .96 = (.97 * .02) / (.97 * .02 + ans * .98)
num = .97 * .02
den = num / .96
ans = (den - num) / .98
ans
```