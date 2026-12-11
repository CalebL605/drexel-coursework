---
  output: pdf_document
---
```{r}
# JunJie Jiang
# Math 410 - 063
# Final Exam - Spring 2025

# Initialize All Data For Lab
StudentData = read.csv('/home/USER/Library/CloudStorage/OneDrive-Personal(2)/Documents/VSCode/Homework 3/MATH 410/Student Data(7).csv')
Stickleback = read.csv('/home/USER/Library/CloudStorage/OneDrive-Personal(2)/Documents/VSCode/Homework 3/MATH 410/stickleback_data.csv')
Perch = read.csv('/home/USER/Library/CloudStorage/OneDrive-Personal(2)/Documents/VSCode/Homework 3/MATH 410/perch_data.csv')
Phos = read.csv('/home/USER/Library/CloudStorage/OneDrive-Personal(2)/Documents/VSCode/Homework 3/MATH 410/phosphorous_data.csv')

# Question 1

aerobic = subset(StudentData$Reaction, StudentData$Aerobic == 'yes')
non_aerobic = subset(StudentData$Reaction, StudentData$Aerobic == 'no')

hist(aerobic, xlim = c(0,400), col = 'red', main = 'Students With Regular Aerobic Exercise')
hist(non_aerobic, xlim = c(0,400), col = 'red', main = 'Students With Regular Aerobic Exercise')

# Yes the distributions are similar, both are relativly normally distributed centered around a mean of 170

boxplot(aerobic, non_aerobic, names = c('Exercise', 'No Exericse'), col = c('red', 'red'), main = 'Boxplot of Reaction Speed')

# We notice that both box plots are relativly similar, with the non exercise plot having an outlier 
# We can infer that the reaction speed of the people with no exericse is slightly higher than the people with exericse

# Question 2


table(Perch$Length)
bin = seq(0,50,by=5)
perch_length = cut(Perch$Length, bin)
hist(table(perch_length), col = 'red', main = 'Histogram of Perch Length', xlab = 'Perch Length')

table(perch_length)
cum_length = cumsum(table(perch_length))
cum_length
barplot(cum_length, col = 'red', main = 'Cululative Frequencies for Perch Lengths', xlab = 'Perch Length')

library(LearningStats)
freq.pol(Perch$Length, main = "Polygon of Cululative Frequencies for Perch Lengths")


# Question 3

stick_length = Stickleback$Length

hist(stick_length, main = 'Histogram of Stickleback Lengths', xlab = 'Stickleback Length', col = 'red')
boxplot(stick_length, col = 'red', main = 'Boxplot of Stickleback Lengths')

mean(stick_length)
median(stick_length)
table(stick_length)
# The mode is 32 with an occurance of 16 times
range(stick_length)
IQR(stick_length)
quantile(stick_length, c(.15, .85))
sd(stick_length)
var = sd(stick_length)^2
coeff = sd(stick_length)/mean(stick_length)

# Question 4

# H0 - Results are in line with expected
# HA - Results differ from expected

obs = c(20,42,18)
exp = c(1,2,1)
exp = exp/4
chisq.test(x=obs, p=exp, correct=F)

curve(dchisq(x, df=2), from =0, to = 40)

# p-value = 0.8607
# Since the p-value of 0.8607 > 0.05, we accept the H0

# X-sq = 1.75
# Crit value = 5.991
# Since the X-sq value 1.7052 < Crit value we accept the H0


# Question 5

# H0 - nutrient enrichment increases the susceptibility of ponds to invasion by a nuisance aquatic plan
# HA - nutrient doesn't enrichment increases the susceptibility of ponds to invasion by a nuisance aquatic plan

R1 = c(9,16)
R2 = c(15,10)
data=matrix(c(R1,R2), nrow=2, byrow=T)
rownames(data) = c('Low nutrients', 'High nutrients')
colnames(data) = c('Established', 'Failed to Establish')
fisher.test(data)

# p value 0.1564
# alpha 0.05
# Reject HO b/c p-value < alpha

# Accept HA nutrient doesn't enrichment increases the susceptibility of ponds to invasion

# Question 6

# H0 - Phosphorus is normally distributed
# HA - Phosphours is not normally distributed

phos_lv = Phos$Level

hist(phos_lv, main = 'histogram of Phosphorus Levels', col = 'red')

# It does not appear to be a normal curve since the left side is cut off at 0

qqnorm(phos_lv)
qqline(phos_lv)

# The data does deviate from a straight line

library(moments)

skewness(phos_lv)
kurtosis(phos_lv)

# Expected skewness and kurtosis of [-1,1]
# Skewness is greater than 1
# Kurtosis greater than 1

shapiro.test(phos_lv)

# p value is less than 0.05 so we reject the H0

# We can conclude that the Phosphorus level is not normally distributed

# Question 7

adults = 1000
p_insomnia = 0.3
sample_size = 125
successes = c(0:33)

sum(pbinom(successes, sample_size, p_insomnia))

mu = p_insomnia * sample_size
sigma = sqrt(sample_size * p_insomnia * (1 - p_insomnia))
dbinom(successes, size = successes, prob = p_insomnia)
dnorm(successes, mean = mu, sd = sigma)


barplot(successes, dbinom(successes, size = sample_size, prob = p_insomnia), col = 'red', main = "Binomial vs Normal Approximation", xlab = 'Number of People With Insomnia', ylab = 'Probability')
barplot(successes, dnorm(successes, mean = mu, sd = sigma), col = "red")


# Question 8

tuna_number = 35
u = 1.086
o = 0.114
df = 34

pnorm(tuna_number, u, o)

# df = 30 - 1.697
# df = 40 - 1.684

df30 = 1.697
df40 = 1.684

c_val = df30 + (df40-df30) * 4 / 10
c_val

qt(0.05,34, lower.tail = F)

# They are very close together ~1.691 

upper = u+o*c_val
lower = u-o*c_val

# Question 9

# H0 - Hen can stay
# HA - Hen leaves

avg_weight = 105
u_weight = 102
hens = 50
o_weight = 2.5

pt(avg_weight-u_weight, hens-1)

# p value less than 0.05, reject H0, remove the hen


# Question 10

# H0 - Treatment has no effect
# HA - Treatment has an effect

pre_treat = c(1.05, 1.01, 0.78, 0.98, 0.81, 0.95, 1.00, 0.83, 0.78, 1.05, 1.04, 1.03, 0.95, 1.46, 0.78)
post_treat = c(3.48, 5.02, 5.37, 5.45, 5.37, 3.92, 6.54, 3.42, 3.72, 3.25, 3.66, 3.12, 4.22, 2.53, 4.39)

t.test(pre_treat, post_treat, paired = T)

# p value less than 0.05, reject H0, treatment has an effect on hen


# Question 11

# H0 - drugs have no effect
# HA - drugs have an effect

pre_drugs = c(5, 8, 2, 7, 5, 2, 9, 3, 9, 6)
post_drugs = c(7, 9, 1, 9, 5, 9, 9, 9, 10, 7)

t.test(pre_drugs, post_drugs, paired = T)

# p value of 0.046 less than 0.05, reject H0, the drugs have an effect (little effect)

# Question 12

# H0 - no preference
# HA - yes preference

total_votes = 36
deranged_people = 14
coke = 18
no_pref = 4

binom.test(deranged_people, deranged_people+coke, p = 0.5)

# p value of 0.599 > 0.05, there is a preference

```