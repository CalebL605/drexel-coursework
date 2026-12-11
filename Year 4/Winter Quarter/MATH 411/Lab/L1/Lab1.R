# Math 411 Lab 1
# Section 063

# Section 2

# Exercise 2.1
# Part a
# H0: The mean fish length does not differ between the largemouth bass and 
# the smallmouth bass in this lake.
# HA: The mean fish length does differ between the largemouth bass and the
# smallmouth bass in this lake.

# Part b
# Given summary statistics
xbar1 = 272.8; s1 = 96.4; n1 = 127
xbar2 = 164.8; s2 = 40.0; n2 = 95
alpha = 0.05

# Pooled SD
sp = sqrt(((n1-1)*s1^2 + (n2-1)*s2^2)/(n1+n2-2))
sp

# Test statistic and degrees of freedom
t_stat = (xbar1 - xbar2) / (sp*sqrt(1/n1 + 1/n2))
df = n1 + n2 - 2
t_stat; df

# Two-sided p-value
p_val <- 2*pt(-abs(t_stat), df=df)
p_val

# Part c
# 95% CI for mu1 - mu2
crit <- qt(1 - alpha/2, df=df)
ci <- (xbar1 - xbar2) + c(-1, 1)*crit*sp*sqrt(1/n1 + 1/n2)
ci

# Part d
# Conclusion:
# The confidence interval is (87.28199, 128.71801) which means that I am 95% 
# confident that the mean difference in fish length between largemouth bass and 
# smallmouth bass will be between 87.28199 and 128.71801 millimeters. 
# 
# Since our p-value is 1.778582e-20 < 0.05, we reject the null hypothesis and 
# conclude that the mean fish length does differ between the largemouth bass and 
# the smallmouth bass in this lake.
#
# The results are consistent since the confidence interval is in the positive 
# which means the largemouth bass is consistently longer than the smallmouth
# bass.

# Part e
set.seed(411)  # makes class results reproducible
A = rnorm(n1, mean = xbar1, sd = s1)
B = rnorm(n2, mean = xbar2, sd = s2)
t.test(A, B, var.equal = TRUE, conf.level = 0.95)

# Conclusion:
# The output of the two sample t-test tells us that the p-value is 2.2e-16 which
# is less than 0.05 so we reject the null hypothesis and conclude that the mean 
# fish length does differ between the largemouth bass and the smallmouth bass 
# in this lake.


# Exercise 2.2
# Part a
# H0: The mean reaction does not differ between men and women in this population.
# HA: The mean reaction does differ between men and women in this population.

# Part b
# Given summary statistics
xbar1 = 172.31; s1 = 32.643; n1 = 58
xbar2 = 180.41; s2 = 45.988; n2 = 68
alpha = 0.05

# Pooled SD
sp = sqrt(((n1-1)*s1^2 + (n2-1)*s2^2)/(n1+n2-2))
sp

# Test statistic and degrees of freedom
t_stat = (xbar1 - xbar2) / (sp*sqrt(1/n1 + 1/n2))
df = n1 + n2 - 2
t_stat; df

# Two-sided p-value
p_val <- 2*pt(-abs(t_stat), df=df)
p_val

# Part c
# 95% CI for mu1 - mu2
crit <- qt(1 - alpha/2, df=df)
ci <- (xbar1 - xbar2) + c(-1, 1)*crit*sp*sqrt(1/n1 + 1/n2)
ci

# Part d
# Conclusion:
# The confidence interval is (-22.394084, 6.194084) which means that I am 95% 
# confident that the mean difference in reaction time between men and women will 
# be between -22.394084 and 6.194084 milliseconds. 
# 
# Since our p-value is 0.2642021 > 0.05, we failed to reject the null hypothesis 
# and conclude that the mean reaction time does not differ between men and women
# in this population.
#
# The results are consistent since the 95% confidence interval has negative to 
# positive values so we are not that confident that there is a difference in 
# mean reaction times between men and women in this population.

# Part e
set.seed(411)  # makes class results reproducible
A = rnorm(n1, mean = xbar1, sd = s1)
B = rnorm(n2, mean = xbar2, sd = s2)
t.test(A, B, var.equal = TRUE, conf.level = 0.95)

# Conclusion:
# The output of the two sample t-test tells us that we failed to reject the null 
# hypothesis and conclude that the mean reaction time does not differ between men 
# and women in the population.


# Exercise 2.3
A = c(14.2, 12.3, 11.6, 14.8, 10.0, 15.2)
B = c(9.0, 9.8, 10.2, 8.7, 9.2, 13.5)

# Part a
# H0: The growth regulator does not affect internode growth for pea plants. 
# HA: The growth regulator does affect internode growth for pea plants.

# Checking assumption
qqnorm(A - B)
qqline(A - B)
# Assumptions checks

# Part b - e
mean(A); sd(A);
mean(B); sd(B);
t.test(A, B, var.equal = TRUE, alternative = "two.sided", conf.level = 0.95)

# Conclusion:
# The confidence interval is (0.4888842, 5.4111158) which means that I am 95% 
# confident that the mean difference in plant growth between treated pea
# plants and untreated pea plants will be between 0.4888842 and 5.4111158 mm.
# 
# Since our p-value is 0.02346 < 0.05, we reject the null hypothesis and 
# conclude that the growth regulator does affect internode growth for pea plants.
#
# The results are consistent since the 95% confidence interval is in the 
# positive which means that the treated pea plants is consistently growing taller
# than the untreated pea plants.


# Exercise 2.4
data = read.csv(file.choose())
female_smokers = data[data$Gender == 'female' & data$Smoke == 'yes', ]
female_non_smokers = data[data$Gender == 'female' & data$Smoke == 'no', ]
A = female_smokers$Pulse
B = female_non_smokers$Pulse

# Part a
# H0: Female smokers does not have faster pulse rates than female non-smokers. 
# HA: Female smokers have faster pulse rates than female non-smokers.

# Checking assumption
qqnorm(A - B)
qqline(A - B)
# Assumptions checks

# Part b - e
mean(A); sd(A);
mean(B); sd(B);
t.test(A, B, var.equal = TRUE, alternative = "two.sided", conf.level = 0.95)

# Conclusion:
# The confidence interval is (-5.648101, 13.414335) which means that I am 95% 
# confident that the mean difference in pulse rates between female smokers and
# female non-smokers will be between -5.648101 and 13.414335 beats per minute.
# 
# Since our p-value is 0.4202 > 0.05, we failed to reject the null hypothesis 
# and conclude that the female smokers does not have faster pulse rates than 
# female non-smokers.
#
# The results are consistent since the 95% confidence interval has negative to 
# positive values so we are not that confident that there is a difference in 
# mean pulse rates between female smokers and female non-smokers.


# Section 3

# Exercise 3.1
# Part a
# H0: Two male hoop snakes in a protracted ritualized combat encounter does not 
# interact longer in the presence of a female hoop snake.
# HA: Two male hoop snakes in a protracted ritualized combat encounter does 
# interact longer in the presence of a female hoop snake.

# Part b
without_female = c(80, 15, 8, 30, 1, 10)
with_female = c(89, 35, 70, 65, 43, 50)

rank1 = c(1, 2, 3, 4, 5, 11)
rank2 = c(6, 7, 8, 9, 10, 12)

r1 = sum(rank1); r2 = sum(rank2)
n1 = length(rank1); n2 = length(rank2)

u1 = r1 - n1 * (n1 + 1) / 2
u2 = n1 * n2 - u1
u = min(u1, u2)
u

# Conclusion: 
# Since our U value is less than or equal to the critical value (5 <= 5), we 
# reject the null hypothesis and  conclude that when two male hoop snakes meet 
# in a protracted ritualized combat encounter, they do interact longer in the 
# presence of a female hoop snake.

# Part c 
without_female = c(80, 15, 8, 30, 1, 10)
with_female = c(89, 35, 70, 65, 43, 50)
wilcox.test(without_female, with_female, alternative = "two.sided", 
            correct = FALSE, exact = TRUE)

# Conclusion:
# Since our p-value is 0.04113 < 0.05, we reject the null hypothesis and 
# conclude that when two male hoop snakes meet in a protracted ritualized combat 
# encounter, they do interact longer in the presence of a female hoop snake.


# Exercise 3.2
# Part a
# H0: Tomato plants that were treated with chlorogenic acid does not have an 
# increase in the activity of the enzyme o-diphenol oxidase in the leaves.
# HA: Tomato plants that were treated with chlorogenic acid has an increase in
# the activity of the enzyme o-diphenol oxidase in the leaves.

# Part b
untreated = c(12, 18, 8, 29, 17, 8, 1)
treated = c(3, 45, 36, 11, 41, 29, 35)

rank1 = c(1, 3.5, 3.5, 6, 7, 8, 9.5)
rank2 = c(2, 5, 9.5, 11, 12, 13, 14)

r1 = sum(rank1); r2 = sum(rank2)
n1 = length(rank1); n2 = length(rank2)

u1 = r1 - n1 * (n1 + 1) / 2
u2 = n1 * n2 - u1
u = min(u1, u2)
u

# Conclusion: 
# Since our U value is greater than the critical value (10.5 > 8), we failed to
# reject the null hypothesis and  conclude that tomato plants that were treated 
# with chlorogenic acid does not have an increase in the activity of the enzyme 
# o-diphenol oxidase in the leaves.

# Part c 
untreated = c(12, 18, 8, 29, 17, 8, 1)
treated = c(3, 45, 36, 11, 41, 29, 35)
wilcox.test(untreated, treated, alternative = "two.sided", correct = FALSE, 
            exact = TRUE)

# Conclusion:
# Since our p-value is 0.07301 > 0.05, we failed to reject the null hypothesis 
# and conclude that tomato plants that were treated with chlorogenic acid does 
# not have an increase in the activity of the enzyme o-diphenol oxidase in the 
# leaves.