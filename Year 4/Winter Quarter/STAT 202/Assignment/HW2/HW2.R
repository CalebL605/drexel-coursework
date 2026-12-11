# STAT 202 - Homework 2
# Caleb Liang

# Setup - Import Data From Saved File
library(readr)
age <- read_csv("C:/home/USER/College/Drexel/Year 4/Winter Quarter/STAT 202/Assignment/HW2/contactless_by_age_group.csv")
reaction <- read_csv("C:/home/USER/College/Drexel/Year 4/Winter Quarter/STAT 202/Assignment/HW2/reaction_times_morning_evening.csv")
process <- read_csv("C:/home/USER/College/Drexel/Year 4/Winter Quarter/STAT 202/Assignment/HW2/task_new_old_process_times.csv")

# Problem 1

# u1: reaction time in the morning
# u2: reaction time in the evening

# H0: There are no differences in reaction times between morning and evening
# H0: u1 - u2 = 0

# H1: There is a difference in reaction time between morning and evening 
# H1: u1 - u2 != 0

# alpha = 0.05

# Two Tailed t.test with a 0.95 confidence interval

t.test(reaction$morning, reaction$evening, var.equal = TRUE, conf.level = 0.95)

# Test Statistic: -1.1514
# P-Value: 0.2566

# We failed to reject the H0 since P-Value > alpha
# There is no significant evidence that there is a difference in reaction times between morning and evening


# Problem 2

# u1: time it takes to do task using old process
# u2: time it takes to do task using new process

# H0: The new processes does not decrease the time it takes to complete the tasks
# H0: u1 - u2 <= 0

# H1: The new process decreases the time it takes to complete the tasks 
# H1: u1 - u2 > 0

# alpha = 0.01

# Paired Right Tailed t.test with a 0.99 confidence interval

t.test(process$old_process, process$new_process, conf.level = 0.99, paired = TRUE, alternative = 'greater')

# Test Statistic: 2.6836

# P-Value: 0.006366

# We reject the H0 since P-Value < alpha
# There is significant evidence that the new process increases the task completion rate


# Problem 3

# p1: proportion of customers using contactless payments 5 years ago
# p2: proportion of customers using contactless payments now

# H0: There is no change in the amount of customers using contactless payments
# H0: p1 - p2 >= 0

# H1: More customers are using contactless payments now compared to 5 years ago 
# H1: p1 - p2 < 0

# alpha = 0.0

success1=435
total1=1450
success2=506
total2=1550

# Normality assumptions are met since there is greater than 10 successes/failures for both cases.

# Calculate the proportions
prop1 <- success1 / total1
prop2 <- success2 / total2

# Calculate the standard error for the z-test
se <- sqrt(prop1 * (1 - prop1) / total1 + prop2 * (1 - prop2) / total2)

# Calculate the z-test statistic
z <- (prop1 - prop2) / se

# Perform the two-sample proportions z-test
p_value <- 2 * (1 - pnorm(abs(z)))

# View the results
ex4_test1 <- list(
  z_statistic = z,
  p_value = p_value
)
ex4_test1

# Test Statistic: -1.562243
# P-Value: 0.1182306
# Alpha: 0.05

# We failed to reject the H0 since P-Value > alpha
# There is no significant evidence that the likelihood of contactless payments are higher than 5 years ago.


# Problem 4: 

# chi-square of independence

# H0: The likelihood of a customer using contactless payment is independent of age group.
# H1: The likelihood of a customer using contactless payment is dependent of age group.

table = table(age$payment_type, age$age_group)

# Probability 
prop.table(table)
# age group        under_35  35_to_55   over_55
# contactless     0.2000000 0.1500000 0.1333333 = 0.4833333
prop.table(table, margin=2)
# age group       under_35 35_to_55 over_55
# contactless         0.60     0.45    0.40     

# Chi Squared Test of indepedence
chisq.test(table)

# Test Statistic: 8.6763
# P-value: 0.01306
# Alpha: 0.05

# Reject H0 because P-value < Alpha 
# There is significant evidence that the likelihood of a customer using 
# contactless payment differs by age group.


# Problem 5:

# chi-square of goodness of fit

# H0: The rate of study room reservations by students is the same for each
# day of the school week. 
# H1: The rate of study room reservations by students is not the same for each 
# day of the school week.

frequency = c(73, 85, 86, 90, 92)
expected_proportions = c(0.2, 0.2, 0.2, 0.2, 0.2)

# Proportions
n = sum(frequency)
actual_proportions = frequency / n
actual_proportions
#       Mon       Tue       Wed       Thu       Fri
# 0.1713615 0.1995305 0.2018779 0.2112676 0.2159624

# Expected
expected = n / length(frequency)
expected
# expected per weekday = 85.2

# chi-square of goodness of fit
chisq.test(frequency, p=expected_proportions)

# Test Statistic: 2.5681
# P-value: 0.6325
# Alpha: 0.05

# Failed to reject H0 because P-value > Alpha
# There is no significant evidence that the rate of study room reservations by
# students is not the same for each day of the school week.