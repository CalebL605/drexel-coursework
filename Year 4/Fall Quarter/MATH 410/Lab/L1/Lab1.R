# MATH 410 Lab 1 Section 064

# Section 3.1

# Exercise 1
sample(1:10, 7, replace=F)

# Exercise 2
sample(1:10, 7, replace=T)

# Exercise 3
# sample(1:10, 15, replace=F)
# Error in sample.int(length(x), size, replace, prob) : 
# cannot take a sample larger than the population when 'replace = FALSE'

# Exercise 4
cod_data=c(6,12,7,9,15,8,7,11,20,10,
           8,18,5,12,7,8,5,15,10,9,
           5,8,72,7,21,10,12,9,6,6,
           14,12,21,11,5,9,6,12,8,8,
           12,6,9,4,19,32,9,11,16,5)
sample(cod_data, 5, replace=F)
sampled_cod_data = sample(cod_data, 5, replace=F)
sampled_cod_data
mean(sampled_cod_data)

# Section 3.3

# Exercise 1
data = c(1, 10, 100, 1000, 10000)
log10(data)

# Exercise 2
rank(cod_data)

# Exercise 3
cod_data[17]
cod_data[1:5]

# Section 3.4

# Exercise 1
data = c(1,3,5,7,9,11,13,15,17,19)
data
data = data + 1
data 
location = sample(1:10, 1, replace=F)
location
data[location]