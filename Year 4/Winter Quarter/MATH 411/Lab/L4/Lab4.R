# Math 411 Lab 4
# Section 063

# Section 2
# Exercise 2.1
data = read.csv(file.choose())

plot(Test1 ~ Test2, data = data,
     xlab = "Test 1 Score", ylab = "Test 2 Score",
     main = "Test 1 vs Test 2")
abline(lm(Test1 ~ Test2, data = data))

# Pearson Assumption Check:
# 1. Continuous: This assumption is satisfied here because “Test 1” and "Test 2" 
# are both non-discrete values since test scores can be any value or decimal.
# 2. Linear: This assumption is not satisfied because we see in the plot above 
# that the points are really far apart from the line of best fit, thus the data 
# is not linear.
# 3. Normality of Residuals: We test Q-Q plot and Shapiro-Wilk below:

m1 = lm(Test1 ~ Test2, data = data)
qqnorm(resid(m1)); qqline(resid(m1))
shapiro.test(resid(m1))

# The Q-Q plot looks normal.
# The Shapiro-Wilk test tells us that p-value < alpha, so we conclude that the 
# residuals are not normally distributed.

# Because we fail the linear and normality of residuals assumptions, we will use
# the Spearman Test. 

# Hypothesis: 
# H0: There is no significant association between the scores on the two tests.
# HA: There is a significant association between the scores on the two tests.

cor.test(data$Test1, data$Test2, method = "spearman")

# Conclusion:
# The Spearman Correlation Test gives us p-value = 0.01069 < alpha = 0.05. 
# Therefore, we reject H0 and conclude that there is a significant association 
# between the scores on the two tests. 
# The Test also gives us a correlation coefficient of 0.3769685, therefore we 
# conclude that there is sufficient evidence of a positive association between 
# the scores of the two tests. 


# Exercise 2.2
data = read.csv(file.choose())

plot(Elevation ~ Temperature, data = data,
     xlab = "Elevation", ylab = "Temperature",
     main = "Elevation vs Temperature")
abline(lm(Elevation ~ Temperature, data = data))

# Pearson Assumption Check:
# 1. Continuous: This assumption is satisfied here because “Elevation” and 
# "Temperature" both contains non-discrete values since elevation and temeperature
# can be measure in decimals.
# 2. Linear: This assumption is satisfied because we can see in the plot above 
# that the points are really close to the line of best fit, thus the data is 
# approximately linear.
# 3. Normality of Residuals: We test Q-Q plot and Shapiro-Wilk below:

m1 = lm(Elevation ~ Temperature, data = data)
qqnorm(resid(m1)); qqline(resid(m1))
shapiro.test(resid(m1))

# The Q-Q plot looks normal.
# The Shapiro-Wilk test tells us that p-value > alpha, so we conclude that the 
# residuals are normally distributed.

# Because we pass all the assumptions, we will use the Pearson Test. 

# Hypothesis: 
# H0: There is no significant association between elevation and temperature.
# HA: There is a significant association between elevation and temperature.

cor.test(data$Elevation, data$Temperature, method = "pearson")

# Conclusion:
# The Pearson Correlation Test gives us p-value = 1.537e-12 < alpha = 0.05. 
# Therefore, we reject H0 and conclude that there is a significant association 
# between elevation and temperature for Denver, Colorado in the summer. 
# The test also gives us a correlation coefficient of -0.9930989, therefore we 
# conclude that there is sufficient evidence of a negative association between 
# elevation and temperature. 


# Exercise 2.3
data = read.csv(file.choose())

plot(Pulse ~ Reaction, data = data,
     xlab = "Pulse Rate", ylab = "Reaction Time",
     main = "Pulse Rate vs Reaction Time")
abline(lm(Pulse ~ Reaction, data = data))

# Pearson Assumption Check:
# 1. Continuous: This assumption is satisfied here because pulse rate and reaction
# time are both measure in non-discrete values.
# 2. Linear: This assumption is not satisfied because we see in the plot above 
# that the points are really far apart from the line of best fit, thus the data 
# is not linear.
# 3. Normality of Residuals: We test Q-Q plot and Shapiro-Wilk below:

m1 = lm(Pulse ~ Reaction, data = data)
qqnorm(resid(m1)); qqline(resid(m1))
shapiro.test(resid(m1))

# The Q-Q plot looks normal.
# The Shapiro-Wilk test tells us that p-value < alpha, so we conclude that the 
# residuals are not normally distributed.

# Because we fail the linear and normality of residuals assumptions, we will use
# the Spearman Test. 

# Hypothesis: 
# H0: There is no significant association between pulse rate and reaction time 
# in humans.
# HA: There is a significant association between pulse rate and reaction time in 
# humans.

cor.test(data$Pulse, data$Reaction, method = "spearman")

# Conclusion:
# The Spearman Correlation Test gives us p-value = 0.1346 > alpha = 0.05. 
# Therefore, we failed to reject H0 and conclude that there is no significant 
# association between pulse rate and reaction time in humans.


# Exercise 2.4
data = read.csv(file.choose())

pairs(data, main = "Baby Turkey Weight Measurements (pairs plot)")

# Pearson Assumption Check:
# 1. Continuous: This assumption is satisfied here because body weight, spleen 
# weight, and bursa weight are just weights so they are all measured in 
# non-discrete values.
# 2. Linear: This assumption is not satisfied because we see in the paired plot 
# above that the points in each graph does not form any sort of linear line.
# 3. Normality of Residuals: We test Q-Q plot and Shapiro-Wilk below for each:

m1 = lm(Body_Weight ~ Spleen_Weight, data = data)
qqnorm(resid(m1)); qqline(resid(m1))
shapiro.test(resid(m1))

# The Q-Q plot look normal.
# The Shapiro-Wilk test tells us that p-value > alpha, so we conclude that the 
# residuals are normally distributed.

m2 = lm(Body_Weight ~ Bursa_Weight, data = data)
qqnorm(resid(m2)); qqline(resid(m2))
shapiro.test(resid(m2))

# The Q-Q plot look normal.
# The Shapiro-Wilk test tells us that p-value > alpha, so we conclude that the 
# residuals are normally distributed.

m3 = lm(Spleen_Weight ~ Bursa_Weight, data = data)
qqnorm(resid(m3)); qqline(resid(m3))
shapiro.test(resid(m3))

# The Q-Q plot doesn't look normal.
# The Shapiro-Wilk test tells us that p-value < alpha, so we conclude that the 
# residuals are not normally distributed.

# Because we fail at least one of the three linear assumptions, we will use the 
# Spearman Test for all three.

# Hypothesis: 
# H0: There is no significant association between body weight and spleen weight 
# in newly hatched turkeys.
# HA: There is a significant association between body weight and spleen weight 
# in newly hatched turkeys.

cor.test(data$Body_Weight, data$Spleen_Weight, method = "spearman")

# Conclusion:
# The Spearman Correlation Test gives us p-value = 0.9816 > alpha = 0.05. 
# Therefore, we failed to reject H0 and conclude that there is no significant 
# association between body weight and spleen weight in newly hatched turkeys.


# Hypothesis: 
# H0: There is no significant association between body weight and bursa weight 
# in newly hatched turkeys.
# HA: There is a significant association between body weight and bursa weight 
# in newly hatched turkeys.

cor.test(data$Body_Weight, data$Bursa_Weight, method = "spearman")

# Conclusion:
# The Spearman Correlation Test gives us p-value = 0.8801 > alpha = 0.05. 
# Therefore, we failed to reject H0 and conclude that there is no significant 
# association between body weight and bursa weight in newly hatched turkeys.


# Hypothesis: 
# H0: There is no significant association between spleen weight and bursa weight 
# in newly hatched turkeys.
# HA: There is a significant association between spleen weight and bursa weight 
# in newly hatched turkeys.

cor.test(data$Spleen_Weight, data$Bursa_Weight, method = "spearman")

# Conclusion:
# The Spearman Correlation Test gives us p-value = 0.0968 > alpha = 0.05. 
# Therefore, we failed to reject H0 and conclude that there is no significant 
# association between spleen weight and bursa weight in newly hatched turkeys.


# Exercise 2.5
data = read.csv(file.choose())

pairs(data, main = "Killdeer Eggs Measurements (pairs plot)")

# Pearson Assumption Check:
# 1. Continuous: This assumption is satisfied here because weight, width, and 
# height are all measured in non-discrete values.
# 2. Linear: This assumption is not satisfied because we see in the paired plot 
# above that the points in each graph does not form any sort of linear line.
# 3. Normality of Residuals: We test Q-Q plot and Shapiro-Wilk below for each:

m1 = lm(Weight ~ Width, data = data)
qqnorm(resid(m1)); qqline(resid(m1))
shapiro.test(resid(m1))

# The Q-Q plot look normal.
# The Shapiro-Wilk test tells us that p-value > alpha, so we conclude that the 
# residuals are normally distributed.

m2 = lm(Width ~ Length, data = data)
qqnorm(resid(m2)); qqline(resid(m2))
shapiro.test(resid(m2))

# The Q-Q plot look normal.
# The Shapiro-Wilk test tells us that p-value > alpha, so we conclude that the 
# residuals are normally distributed.

m3 = lm(Weight ~ Length, data = data)
qqnorm(resid(m3)); qqline(resid(m3))
shapiro.test(resid(m3))

# The Q-Q plot look normal.
# The Shapiro-Wilk test tells us that p-value > alpha, so we conclude that the 
# residuals are normally distributed.

# Because all three passes the linear assumptions, we will use the Pearson Test 
# for all three.

# Hypothesis: 
# H0: There is no significant correlation between weight and width in killdeer eggs. 
# HA: There is a significant correlation between weight and width in killdeer eggs.  

cor.test(data$Weight, data$Width, method = "pearson")

# Conclusion:
# The Pearson Correlation Test gives us p-value = 0.001208 < alpha = 0.05. 
# Therefore, we reject H0 and conclude that there is significant correlation
# between weight and width in killdeer eggs.
# The test also gives us a correlation coefficient of 0.47229, therefore we 
# conclude that there is sufficient evidence of a positive association between 
# weight and width in killdeer eggs.

# Hypothesis: 
# H0: There is no significant correlation between width and length in killdeer eggs. 
# HA: There is a significant correlation between width and length in killdeer eggs.

cor.test(data$Width, data$Length, method = "pearson")

# Conclusion:
# The Pearsopn Correlation Test gives us p-value = 0.4125 > alpha = 0.05. 
# Therefore, we failed to reject H0 and conclude that there is no significant 
# correlation between width and length in killdeer eggs.


# Hypothesis: 
# H0: There is no significant correlation between weight and length in killdeer eggs. 
# HA: There is a significant correlation between weight and length in killdeer eggs.

cor.test(data$Weight, data$Length, method = "pearson")

# Conclusion:
# The Pearson Correlation Test gives us p-value = 0.005418 < alpha = 0.05. 
# Therefore, we reject H0 and conclude that there is significant correlation
# between weight and length in killdeer eggs.
# The test also gives us a correlation coefficient of 0.4123025, therefore we 
# conclude that there is sufficient evidence of a positive association between 
# weight and length in killdeer eggs.


# Exercise 2.6
data = read.csv(file.choose())

# Pearson Assumption Check:
# It was stated in the problem that "this particular variable tends not to follow 
# a normal distribution" and from the dataset we can see that the data is also 
# not continuous.

# Because this problem does not follow a normal distribution, we will use the 
# Spearman Test. 

# Hypothesis:
# H0: The number of curled feathers is not significantly correlated between 
# members of a social pair.
# HA: The number of curled feathers is significantly correlated between members 
# of a social pair.

cor.test(data$female, data$male, method = "spearman")

# Conclusion:
# The Spearman Correlation Test gives us p-value = 0.06378 > alpha = 0.05. 
# Therefore, we failed to reject H0 and conclude that the number of curled 
# feathers is not significantly correlated between members of a social pair.


# Exercise 2.7
data = read.csv(file.choose())

plot(Size ~ Activity_Change, data = data,
     xlab = "Size (mm)", ylab = "Activity Change",
     main = "Size vs Activity Change")
abline(lm(Size ~ Activity_Change, data = data))

# Pearson Assumption Check:
# 1. Continuous: This assumption is satisfied here because size and change in 
# activity are both measured in non-discrete values.
# 2. Linear: This assumption is satisfied in my opinion because we see in the 
# plot above that the points are pretty close to the line of best fit expect for 
# one outlier, thus the data is approximately linear.
# 3. Normality of Residuals: We test Q-Q plot and Shapiro-Wilk below:

m1 = lm(Size ~ Activity_Change, data = data)
qqnorm(resid(m1)); qqline(resid(m1))
shapiro.test(resid(m1))

# The Q-Q plot looks normal.
# The Shapiro-Wilk test tells us that p-value > alpha, so we conclude that the 
# residuals are normally distributed.

# Because we pass all the assumptions, we will use the Pearson Test. 

# Hypothesis: 
# H0: There is no significant association between the size of larval ringed 
# salamanders and its response to the odor of predatory newts.
# HA: There is a significant association between the size of larval ringed 
# salamanders and its response to the odor of predatory newts.

cor.test(data$Size, data$Activity_Change, method = "pearson")

# Conclusion:
# The Pearson Correlation Test gives us p-value = 0.06773 > alpha = 0.05. 
# Therefore, we failed to reject H0 and conclude that there is no significant 
# association between the size of larval ringed salamanders and its response to 
# the odor of predatory newts. 
