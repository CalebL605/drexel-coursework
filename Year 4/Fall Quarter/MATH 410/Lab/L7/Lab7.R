# Math 410 Lab 7

# Section 2 Normal Probabilities

# Exercise 2.1
# By R
pnorm(2.5, 3.25, .75)

# By Hand
z = (2.5 - 3.25) / .75
z
prob = .3413
prob = .5 - .3413
prob

# Exercise 2.2
# By R
pnorm(50, 37, 3.5)
1 - pnorm(50, 37, 3.5)

# By Hand
z = (50 - 37) / 3.5
z
# P(z <= 3.71)
prob = 0.9999
1 - prob

# Exercise 2.3
# By R
pnorm(77, 69, 3)
pnorm(79, 69, 3)
pnorm(79, 69, 3) - pnorm(77, 69, 3)

# By Hand
z1 = (77 - 69) / 3
z2 = (79 - 69) / 3
z1
z2

# P(z1 <= 2.67)
# P(z2 <= 3.33)
prob1 = 0.99621
prob2 = 0.99957
prob = prob2 - prob1
prob

# Exercise 2.4
# By R
# This gets you very close to ninety percent, as expected from the solution using
# the table.
pnorm(88:100, 86, 4)
pnorm(91.2, 86, 4)

# By Hand
x = (1.29 * 4) + 86
x

# Exercise 2.5
# By R
pnorm(1, 69, 3)
pnorm(0, 69, 3)
pnorm(-1, 69, 3)
# This probability is astronomically small.

# Exercise 2.6a
# By R
pnorm(42, 34.29, 5.49)

# By Hand
z = (42 - 34.29) / 5.49
z
# P(z <= 1.40)
prob = 0.91924
prob

# Exercise 2.6b
# By R
stderr = 5.49 / sqrt(10)
stderr
pnorm(42, 34.29, stderr)

# By Hand
z = (42 - 34.29) / stderr
z
# P(z <= 4.44)
prob = 0.99999
prob

# Exercise 2.6c
# By R
pnorm(31, 34.29, 5.49)
pnorm(43, 34.29, 5.49)
pnorm(43, 34.29, 5.49) - pnorm(31, 34.29, 5.49)

# By Hand
z1 = (31 - 34.29) / 5.49
z2 = (43 - 34.29) / 5.49
z1
z2

# P(z1 <= -0.60)
# P(z2 <= 1.59)
prob1 = 0.27425
prob2 = 0.94408
prob = prob2 - prob1
prob

# Exercise 2.7
# By R
mean = 162
stdev = 14
sample_size = 12
minval = 160
maxval = 165

stderr = stdev / sqrt(sample_size)
stderr

pnorm(minval, mean, stderr)
pnorm(maxval, mean, stderr)
pnorm(maxval, mean, stderr) - pnorm(minval, mean, stderr)

# By Hand
z1 = (minval - mean) / stderr
z2 = (maxval - mean) / stderr
z1
z2

# P(z1 <= -0.49)
# P(z2 <= 0.74)
prob1 = 0.31207
prob2 = 0.77035
prob = prob2 - prob1
prob

# Section 3 Sampling Distributions

# Exercise 3.1
mosquitofish = read.csv(file.choose(), header=T)
# mosquitofish

# Part a
fish_length = mosquitofish$FishLength
# fish_length

mean(fish_length)
sd(fish_length)

hist(fish_length, col="red", main="Histogram of Fish Lengths in mm", 
     xlab="Fish Length (mm)")

# This data does not appear to be normally distributed, it is skewed to the 
# right and has a tail.

# Part b
set.seed(10)

n = 100 # Sample size, can adjust to 50 or 100 for part f
means = 1:500 # Stores 500 sample means

for(i in 1:500){
  fish_sample = sample(fish_length, n, replace=F)
  means[i] = mean(fish_sample)
}

means

hist(means, col="blue", xlab="Fish Length (mm)",
     main="Histogram of Sampling Distribution (Sample Size = 100)")

# Part c
# The sampling distribution of the means does appear to be normally distributed.

# Part d
mean(means)
sd(means)

# Mean of population = 28.76075
# Mean of means = 28.77252

# Standard deviation of population = 6.887353
# Standard deviation of means = 0.6249239
# Takes into account sample size

# Part e
# Standard Error
se = sd(fish_length/sqrt(n))
se

# Lower bound on confidence interval
lb = mean(fish_length) - 1.96 * se
lb

# Upper bound on confidence interval
ub = mean(fish_length) + 1.96 * se
ub

# Count how many sample means are in confidence interval
count = 0
for(x in means){
  if(lb <= x && x <= ub){
    count = count + 1
  }
}

count

# Percentage in interval
count/500

# Section 4 Testing for Normality

# Exercise 4.1
bluegillfish = read.csv(file.choose(), header=T)
#bluegillfish

# Part a
fish_length = bluegillfish$Length
#fish_length

hist(fish_length, col="red", main="Histogram of Fish Lengths in mm", 
     xlab="Fish Length (mm)")

# The histogram is bimodal and the data is not normally distributed. 

# Part b
qqnorm(fish_length)
qqline(fish_length)

# The data does not fall along a straight line and hence, is not normally
# distributed. 

# Part c
library(moments)

skewness(fish_length)
kurtosis(fish_length)

# The skewness is -0.07396541; close to 0
# The kurtosis is 1.630142; far from 3

# Part d
# H0: The fish lengths are normally distributed
# HA: The fish lengths are not normally distributed
shapiro.test(fish_length)

# p-value = 2.2e-16
# p-value << 0.05
# reject the null hypothesis of normality 

# Part e
# The bluegill dataset does not contain values which are normally distributed