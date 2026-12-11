# Math 410 Lab 6

# Section 2 Chi-Square Goodness of Fit Test

# Example

# H0: All sides are equally likely to occur
# HA: All sides are not equally likely to occur

# Observed Frequencies
observed = c(15, 16, 24, 12, 20, 13)

# Expected Probabilities
expected = c(1/6, 1/6, 1/6, 1/6, 1/6, 1/6)

chisq.test(x=observed, p=expected, correct=F)

# p-value of 0.2872 > alpha value of 0.05
# accept H0

# chisq critical value is 11.07

# chisq statistic of 6.2 < chisq critical value of 11.07
# accept H0

# Conclusion: All sides are equally likely to occur at the alpha=0.05 level

curve(dchisq(x, df=5), from=0, to=40)

# Exercise 2.1
# H0: there is no preference between the striped and black sunflower seeds
# HA: there is preference between the striped and black sunflower seeds

# By hand
# Chi Squared = Sum of ((Observed - Expected)^2 / Expected)
chi_squared = (36-50)^2 / 50 + (64-50)^2 / 50
chi_squared

# Using R
observed = c(36, 64)
expected = c(1/2, 1/2)

chisq.test(x=observed, p=expected, correct=F)

# p-value of 0.00511 < alpha value of 0.05
# reject H0

# chisq critical value is 3.84

# chisq statistic of 7.84 > chisq critical value of 3.84
# reject H0

# Conclusion: The tweetie birds have a preference for black sunflower seeds at 
# the alpha=0.05 level

curve(dchisq(x, df=1), from=0, to=40)

# Exercise 2.2
# H0: The number of males and females in groups of three individuals observed 
# was expected
# HA: The number of males and females in groups of three individuals observed 
# was due to chance alone

observed = c(9, 35, 5, 3)
expected = dbinom(0:3, size=3, prob=0.5)
# expected

chisq.test(x=observed, p=expected, correct=F)

# p-value of 9.776e-06 < alpha value of 0.05
# reject H0

# chisq critical value is 7.815

# chisq statistic of 25.949 > chisq critical value of 7.815
# reject H0

# Conclusion: The number of males and females in groups of three individuals 
# observed was due to chance alone at the alpha=0.05 level

curve(dchisq(x, df=3), from=0, to=40)

# Exercise 2.3
# H0: The Binomial distribution, Binomial(n=4, p=0.24), can predict the number 
# of people with the disease in a family
# HA: The Binomial distribution, Binomial(n=4, p=0.24), can not predict the 
# number of people with the disease in a family

observed = c(142, 206, 114, 32, 6)
expected = dbinom(0:4, size=4, prob=0.24)
# expected

chisq.test(x=observed, p=expected, correct=F)

# p-value of 0.0001314 < alpha value of 0.05
# reject H0

# chisq critical value is 9.488

# chisq statistic of 22.919 > chisq critical value of 9.488
# reject H0

# Conclusion: The Binomial distribution, Binomial(n=4, p=0.24), can not predict 
# the number of people with the disease in a family at the alpha=0.05 level

curve(dchisq(x, df=4), from=0, to=40)

# Exercise 2.4
# H0: The colors of the eyes of rabbits should occur in a ratio of 9:3:3:1
# HA: the colors of the eyes of rabbits does not occur in a ratio of 9:3:3:1

observed = c(110, 45, 35, 12)
expected = c(9/16, 3/16, 3/16, 1/16)

chisq.test(x=observed, p=expected, correct=F)

# p-value of 0.6358 > alpha value of 0.05
# accept H0

# chisq critical value is 7.815

# chisq statistic of 1.7052 < chisq critical value of 7.815
# accept H0

# Conclusion: The colors of the eyes of rabbits should occur in a ratio of 
# 9:3:3:1 at the alpha=0.05 level.

curve(dchisq(x, df=3), from=0, to=40)

# Section 3 Test of Association

# Example
R1 = c(1,10)
R2 = c(9,2)

data = matrix(c(R1,R2), nrow=2, byrow=T)
data

chisq.test(data, correct=F)

# Exercise 3.1
# H0: Negative associative mating does not occur in the species
# HA: Negative associative mating does occur in the species

# By Hand
# Expected value of cell = row total * column total / overall total
R1_total = 36 # 7 + 29
R2_total = 24 # 19 + 5
C1_total = 26 # 7 + 19
C2_total = 34 # 29 + 5
total = 60 # 7 + 29 + 19  +5

E1 = R1_total * C1_total / total
E2 = R1_total * C2_total / total
E3 = R2_total * C1_total / total
E4 = R2_total * C2_total / total

# Chi Squared = Sum of ((Observed - Expected)^2 / Expected)
chi_squared = (7-E1)^2 / E1 + (29-E2)^2 / E2 + (19-E3)^2 / E3 + (5-E4)^2 / E4
chi_squared

# Using R
R1 = c(7,29)
R2 = c(19,5)

data = matrix(c(R1,R2), nrow=2, byrow=T)
data

chisq.test(data, correct=F)

# p-value of 4.798e-06 < alpha value of 0.05
# reject H0

# chisq critical value is 3.841

# chisq statistic of 20.916 > chisq critical value of 3.841
# reject H0

# Conclusion: Negative associative mating does occur in the species at the 
# alpha=0.05 level

# Exercise 3.2
# H0: There is no association between gender and length for mosquito fishes
# HA: There is an association between gender and length for mosquito fishes

mosquitofish_data = read.csv(file.choose())

male_fish = subset(mosquitofish_data, Gender == "M")
female_fish = subset(mosquitofish_data, Gender == "F")

bins = seq(16, 56, by = 4)

cut_male_data = cut(male_fish$FishLength, bins, include.lowest=T)
male_table = transform(table(cut_male_data))
male_data = male_table$Freq
# male_data

cut_female_data = cut(female_fish$FishLength, bins, include.lowest=T)
female_table = transform(table(cut_female_data))
female_data = female_table$Freq
# female_data

data = matrix(c(male_data, female_data), nrow=2, byrow=T)
data

chisq.test(data, correct=F)

# p-value of 2.2e-16 < alpha value of 0.05
# reject H0

# chisq critical value is 16.919

# chisq statistic of 1289.7 > chisq critical value of 16.919
# reject H0

# Conclusion: There is an association between gender and length for mosquito 
# fishes at the alpha=0.05 level

# Section 4 Fisher's Exact Probability Test

# Exercise 4.1
# H0: There is no association between responsiveness of neonatal garter snakes
# and levels of stimuli 
# HA: There is association between responsiveness of neonatal garter snakes and
# levels of stimuli 

R1 = c(6,1)
R2 = c(1,6)

data = matrix(c(R1,R2), nrow=2, byrow=T)
rownames(data) = c("Overhead", "Lateral")
colnames(data) = c("Responded", "No_Response")
data

fisher.test(data, alternative="greater")

# p-value of 0.01457 < alpha value of 0.05
# reject H0

# Conclusion: Reject H0, there is association between responsiveness of neonatal 
# garter snakes and levels of stimuli at alpha=0.05 level

# Exercise 4.2
# H0: Negative associative mating does not occur in the species
# HA: Negative associative mating does occur in the species

R1 = c(1,5)
R2 = c(6,2)

data = matrix(c(R1,R2), nrow=2, byrow=T)
rownames(data) <- c("Female_White", "Female_Brown")
colnames(data) <- c("Male_White", "Male_Brown")
data

fisher.test(data)

# p-value of 0.1026 > alpha value of 0.05
# accept H0

# Conclusion: Negative associative mating does not occur in the species at the 
# alpha=0.05 level