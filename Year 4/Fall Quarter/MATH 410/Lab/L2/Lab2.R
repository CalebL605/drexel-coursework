# Math 410 Section 64 Lab 2

# Section 2
# Frequency Tables

freq_data = read.csv(file.choose())
freq_data

table(freq_data)

transform(table(freq_data))

sample_data = sample(1:100, 1000, replace=T)
sample_data
bins = seq(0, 100, by=10)
bins
cut_data = cut(sample_data, bins)
cut_data
table(cut_data)
transform(table(cut_data))

# Exercise 2.1
sample_data = sample(1:10, 1000, replace=T)
sample_data
bins = seq(0, 10, by=1)
bins
cut_data = cut(sample_data, bins)
cut_data
table(cut_data)
transform(table(cut_data))

# Exercise 2.2
table_data = table(cut_data)
table_data
cumsum(table_data)

# Section 3
# Bar Graphs

x = c(0, 1, 2, 3, 4, 5, 6, 7, 8, 9)
f = c(4, 4, 6, 8, 4, 7, 3, 4, 6, 3)

barplot(f, names.arg=x, ylim=c(0,10), col="blue",
        xlab="Number", ylab="Frequency", main="Test Bar Chart")

# Exercise 3.1
cod_data=c(6,12,7,9,15,8,7,11,20,10,8,18,5,12,7,8,5,
           15,10,9,5,8,72,7,21,10,12,9,6,6,14,12,21,
           11,5,9,6,12,8,8,12,6,9,4,19,32,9,11,16,5)

min(cod_data)
max(cod_data)
length(cod_data)

table_data = table(cod_data)
table_data
cumsum(table_data)

barplot(table_data, ylim=c(0,6), col="green", xlab="Weight (kg)",
        ylab="Frequency", main="Cod Weight Frequencies")

bins = seq(0, 80, by=10)
bins
cut_data = cut(cod_data, bins)
table_data = table(cut_data)
table_data
cumsum(table_data)

barplot(table_data, ylim=c(0,35), col="red", xlab="Weight (kg)",
        ylab="Frequency", main="Cod Weight")

# Exercise 3.2
death_data=read.csv(file.choose(),header=T)
c=death_data$Cause #Stores the column labeled "Cause" into the vector c
f=death_data$Deaths #Stores the column labeled "Deaths" into the vector f

barplot(f / 100000, names.arg=c, col="orange", xlab="Causes Of Death", cex.names=.5, 
        ylab="Deaths (hundreds of thousands)", main="Top Causes of Death in the U.S. (2019)")

# Section 4
# Histograms

norm_data = rnorm(1000, 50, 13)
norm_data

hist(norm_data, breaks=20, main="Random Numbers", col="red", 
     xlim=c(0,100), ylim=c(0,200), xlab="Number", ylab = "Frequency")

# Exercise 4.1
hist(cod_data, breaks=10, main="Cod Weight Histogram", col="purple", 
     xlim=c(0, 80), xlab="Weight (kg)", ylab = "Frequency")

# Exercise 4.2
bluegill_data = read.csv(file.choose())
f=bluegill_data$Length

hist(f, breaks=20, main="Bluegill Sunfish Length Histogram", col="yellow", 
     xlim=c(0,250), ylim=c(0,200), xlab="Length", ylab = "Frequency")

# Section 5
# Scatter Plots

x = c(1, 2, 3, 4, 5)
y = c(2, 5, 6, 9, 11)
plot(x, y)
plot(x, y, type="l")

# Exercise 5.1
age = c(5, 7, 10, 12, 15, 18)
hgt = c(100, 116, 136, 149, 160, 175)
plot(age, hgt)