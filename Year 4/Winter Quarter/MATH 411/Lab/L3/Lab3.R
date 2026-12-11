# Math 411 Lab 3
# Section 063

# Section 2
# Exercise 2.1

# Hypothesis:
# H0: Neither chemicals affect root growth.
# HA: Either or both chemicals affect root growth.

data = c(113, 105, 99, 119, 131, 109, 104, 122, 101, 123, 93, 122, 
         119, 125, 121, 102, 88, 129, 123, 117, 132, 121, 123, 115,
         84, 99, 105, 92, 103, 99, 107, 91, 98, 91, 94, 84)
title = factor(rep(c("Chemical A", "Chemical B", "Control"), each = 12))
df = data.frame(data = data, title = title)
aov_model = aov(data ~ title, data = df)

# Assumptions:
# Q-Q plot of residuals
qqnorm(residuals(aov_model), main = "QQ Plot of ANOVA Residuals")
qqline(residuals(aov_model))
# Q-Q plot looks normal.

# Shapiro-Wilk Test on residuals
shapiro.test(residuals(aov_model))
# Since p-value = 0.3352 > alpha = 0.05, we failed to reject normality.

# Bartlett Test for equal variances across groups
bartlett.test(data ~ title, data = df)
# Since p-value = 0.2789 > alpha = 0.05, we failed to reject normality.

# Assumptions passes, running one-way ANOVA Test
anova(aov_model)

# ANOVA Conclusion:
# From the one-way ANOVA Test, we obtain a p-value of 3.735e-05. At a confidence
# level of alpha = 0.05, we see that p-value < alpha. Therefore we reject H0, and 
# conclude that either or both chemicals affect root growth of pea plants.

# Tukey Test since we reject H0
TukeyHSD(aov_model)

# Tukey Conclusion:
# From the Tukey Test, we can see that there is not a significant difference in
# root growth between pea plants germinated in the presence of Chemical A and B.
# There is a significant difference in root growth when comparing pea plants 
# germinated in Chemical A and B to the control group, and we can see that 
# Chemical B has the greater effect.


# Section 3
# Exercise 3.1

# Hypothesis:
# H0t: Exposure to temperature of 100 degrees Fahrenheit for two hours does not
# affect the rate of photosynthesis in tobacco plants.
# HAt: Exposure to temperature of 100 degrees Fahrenheit for two hours does
# affect the rate of photosynthesis in tobacco plants.
#
# H0t: Different plant does not affect the rate of photosynthesis in tobacco 
# plants.
# HAt: Different plant does affect the rate of photosynthesis in tobacco plants.

data = read.csv(file.choose())
aov_model = aov(data$Photosynthesis ~ data$Treatment + data$Plant, data = data)
anova(aov_model)

# ANOVA Conclusion:
# From the ANOVA Test, we obtain p-values of 0.8503 for effects of different 
# treatment and 0.1595 for effects of different plant. At a confidence level of 
# alpha = 0.05, we see both p-values are greater than alpha. Therefore we failed 
# to reject H0 for both, and conclude that exposure to temperature of 100 degrees 
# Fahrenheit for two hours and different plants does not affect the rate of 
# photosynthesis in tobacco plants.


# Exercise 3.2

# Hypothesis:
# H0t: Treatments of nitrogen does not increase the growth of crops. 
# HAt: Treatments of nitrogen does increase the growth of crops.
#
# H0p: Different plot does not increase the growth of crops.
# HAp: Different plot does increase the growth of crops.

data = read.csv(file.choose())
aov_model = aov(data$Yield ~ data$Fertilizer + data$Plot, data = data)
anova(aov_model)

# ANOVA Conclusion:
# From the ANOVA Test for effects of different treatments of nitrogen, we obtain 
# p-value = 1.938e-05. At a confidence level of alpha = 0.05, we see that p-value 
# is less than alpha. Therefore we reject H0t, and conclude that treatments of 
# nitrogen does increase the growth of crops.
# 
# From the ANOVA Test for effects of different plots, we obtain p-value = 0.7871.
# At a confidence level of alpha = 0.05, we see that p-value > alpha. Therefore
# we failed top reject H0p, and conclude that different plot does not increase 
# the growth of crops.

TukeyHSD(aov_model, which = "data$Fertilizer")

# Tukey Conclusion:
# From the Tukey test for effects of different treatments of nitrogen, we can see
# that there is significant difference when comparing both treatments of nitrogen
# to the plots with no treatment. There is no significant difference when 
# comparing the two treatments to each other, but we can still see that plots
# with more nitrogen has a greater effect in the increase in the growth of crops.
