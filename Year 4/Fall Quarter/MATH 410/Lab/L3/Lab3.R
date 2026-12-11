# Math 410 Lab 3

# Section 2: Calculating Statistics
# Exercise 2.1
cod_data=c(6,12,7,9,15,8,7,11,20,10,8,18,5,
           12,7,8,5,15,10,9,5,8,72,7,21,10,
           12,9,6,6,14,12,21,11,5,9,6,12,8,
           8,12,6,9,4,19,32,9,11,16,5)
length(cod_data)

# Calculate the mean
mean(cod_data)

# By hand
sum(cod_data) / length(cod_data)

# Calculate the median
median(cod_data)

# By hand
sort(cod_data)[length(cod_data)/2]

# Calculate the mode
table_data = table(cod_data)
table_data
# Multiple modes: 8, 9, and 12

# By hand
sort(cod_data)

# Calculate the first and third quartiles
summary(cod_data)
IQR(cod_data)

# Calculate the range
max(cod_data) - min(cod_data)
range(cod_data)

# Calculate the variance and standard deviation
var(cod_data)
sd(cod_data)

# Exercise 2.2
input_data = read.csv(file.choose())
input_data
length(input_data$Data)

# Using 300 breaks
hist(input_data$Data, main="Dataset 1 Histogram", col="green",
     xlab="Data Value", breaks=300)

mean(input_data$Data)
median(input_data$Data)
range(input_data$Data)
IQR(input_data$Data)
sd(input_data$Data)

# Exercise 2.3
input_data = read.csv(file.choose())
input_data
length(input_data$Data)

hist(input_data$Data, main="Dataset 2 Histogram", col="red",
     xlab="Data Value")

table(input_data$Data)

mean(input_data$Data)
median(input_data$Data)
range(input_data$Data)
IQR(input_data$Data)
sd(input_data$Data)

# Exercise 2.4
input_data = read.csv(file.choose())
input_data
length(input_data$Data)

hist(input_data$Data, main="Dataset 3 Histogram", col="red",
     xlab="Data Value", xlim=c(0,20))

table(input_data$Data)

mean(input_data$Data)
median(input_data$Data)
range(input_data$Data)
IQR(input_data$Data)
sd(input_data$Data)

# Exercise 2.5
length_data = read.csv(file.choose())
length_data
length(length_data$Length)

# Calculate the population mean and standard deviation
mean(length_data$Length)
sd(length_data$Length)

# Sample size of 10
sample_data = sample(length_data$Length, 10, replace=F)
sample_data
mean(sample_data)
sd(sample_data)

# Sample size of 100
sample_data = sample(length_data$Length, 100, replace=F)
sample_data
mean(sample_data)
sd(sample_data)

# Sample size of 500
sample_data = sample(length_data$Length, 500, replace=F)
sample_data
mean(sample_data)
sd(sample_data)

# Section 3: Boxplots
# Exercise 3.1
boxplot(cod_data, main="Cod Weights", color="red", ylab="Weight (kg)")

# Exercise 3.2
length_data = read.csv(file.choose())
length_data
length(length_data$FishLength)

male_fish = subset(length_data, length_data$Gender == "M")
male_fish
length(male_fish$FishLength)

female_fish = subset(length_data, length_data$Gender == "F")
female_fish
length(female_fish$FishLength)

boxplot(male_fish$FishLength, female_fish$FishLength,
        col=c("green","blue"), names = c("Male","Female"),
        ylab="Length (mm)",
        main="Comparison of Mosquitofish Length by Gender")