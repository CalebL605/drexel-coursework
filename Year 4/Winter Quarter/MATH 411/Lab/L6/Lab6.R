# Math 411 Lab 6
# Section 063

# Section 2

# Exercise 2.1

data = read.csv(file.choose())

# Part a): Scatter plot

par(mfrow = c(1,2))
plot(data$Teaching.Method, data$Test.Score, xlab = "Teaching Method", 
     ylab = "Test Score", main = "Test Score vs Teaching Method")
plot(data$Teaching.Method, data$Satisfaction.Score, xlab = "Teaching Method", 
     ylab = "Satisfaction Score", main = "Satisfaction Score vs Teaching Method")
par(mfrow = c(1,1))

# Part b): One Way ANOVA Test

# Hypotheses: Test Score vs Teaching Method
# H0: There is no difference in the mean test score among the three different 
# teaching methods. 
# HA: There is a significant difference in at least one of the mean test score 
# among the three different teaching methods. 

# Assumptions:
model = aov(Test.Score ~ Teaching.Method, data = data)

# Normality Check
qqnorm(resid(model)); qqline(resid(model))
# QQ plot looks approximately normal.

# Shapiro-Wilk Test
shapiro.test(resid(model))
# Since p-value = 0.34 > alpha = 0.05, we failed to reject normality.

# Bartlett’s Test
bartlett.test(Test.Score ~ Teaching.Method, data = data)
# # Since p-value = 0.0911 > alpha = 0.05, we failed to reject normality.

# Run ANOVA test
summary(model)

# Conclusion:
# From the one-way Anova test, we get p-value = 0.126 > alpha = 0.05, therefore 
# we failed to reject H0 and conclude that there is no difference in the mean 
# test score among the three different teaching methods. 

# Hypotheses: Satisfaction Score vs Teaching Method
# H0: There is no difference in the mean satisfaction score among the three 
# different teaching methods. 
# HA: There is a significant difference in at least one of the mean satisfaction 
# score among the three different teaching methods. 

# Assumptions:
model = aov(Satisfaction.Score ~ Teaching.Method, data = data)

# Normality Check
qqnorm(resid(model)); qqline(resid(model))
# QQ plot looks approximately normal.

# Shapiro-Wilk Test
shapiro.test(resid(model))
# Since p-value = 0.1474 > alpha = 0.05, we failed to reject normality.

# Bartlett’s Test
bartlett.test(Test.Score ~ Teaching.Method, data = data)
# # Since p-value = 0.0911 > alpha = 0.05, we failed to reject normality.

# Run ANOVA test
summary(model)

# Conclusion:
# From the one-way Anova test, we get p-value = 0.715 > alpha = 0.05, therefore 
# we failed to reject H0 and conclude that there is no difference in the mean 
# satisfaction score among the three different teaching methods.

# Part c): Association
# Because we failed to reject H0 on both tests, there is no association between 
# either test score or satisfaction score and teaching method.

# Part d): Scatter plot
cols = c("1" = 1, "2" = 2, "3" = 3)
plot(data$Test.Score, data$Satisfaction.Score,
     pch = 19,
     col = c("red", "blue", "green"),
     xlab = "Test Score",
     ylab = "Satisfaction Score",
     main = "Test Score vs Satisfaction Score (by Teaching Method)")
legend("topleft", legend = cols, col = c("red", "blue", "green"), pch = 19, 
       title = "Teaching Method")

# Part e): Correlation Test

# Hypotheses:
# H0: There is no correlation between the test score and satisfaction score.
# HA: There is a correlation between the test score and satisfaction score.

# Run Pearson Test:
cor.test(data$Test.Score, data$Satisfaction.Score, method = "pearson")

# Conclusion:
# The Pearson Correlation Test gives us p-value < 2.2e-16 < alpha = 0.05. 
# Therefore, we reject H0 and conclude that there is a correlation between the 
# test score and satisfaction score. 
# The test also gives us a correlation coefficient of 0.9142546, therefore we 
# conclude that there is sufficient evidence of a positive correlation between 
# the test score and satisfaction score.

# Part f): One Way MANOVA

# Hypotheses:
# H0: There is no difference in the mean test score and mean satisfaction score 
# among the three different teaching methods. 
# HA: There is a significant difference in at least one of the mean test score 
# and mean satisfaction score among the three different teaching methods.

# Run MANOVA Test
model = manova(cbind(Test.Score, Satisfaction.Score) ~ Teaching.Method, data = data)
summary(model)

# Part g): Conclusion
# From the one-way MANOVA test, we get p-value = 1.05e-06 < alpha = 0.05. 
# Therefore we reject H0 and conclude that there is a significant difference in 
# at least one of the mean test score and mean satisfaction score among the 
# three different teaching methods.
# This means that the MANOVA test does highlight an association between the 
# teaching method and the two dependent variables (test and satisfaction score).

# Exercise 2.2

data = read.csv(file.choose())

# Part a): Scatter plot

par(mfrow = c(1,2))
data$HMO <- as.factor(data$HMO)
plot(data$HMO, data$Ease_of_Use_Score, xlab = "HMO", ylab = "Ease of Use Score", 
     main = "Ease of Use Score vs HMO")
plot(data$HMO, data$Days_Waiting_for_Care_Score, xlab = "HMO", 
     ylab = "Days Waiting for Care Score", main = "Days Waiting for Care Score vs HMO")
par(mfrow = c(1,1))

# Part b): One Way ANOVA Test

# Hypotheses: Ease of Use Score vs HMO
# H0: There is no difference in the mean ease of use score among the three 
# different HMOs. 
# HA: There is a significant difference in at least one of the mean ease of use 
# score among the three different HMOs. 

# Assumptions:
model = aov(Ease_of_Use_Score ~ HMO, data = data)

# Normality Check
qqnorm(resid(model)); qqline(resid(model))
# QQ plot looks approximately normal.

# Shapiro-Wilk Test
shapiro.test(resid(model))
# Since p-value = 0.05166 > alpha = 0.05, we failed to reject normality.

# Bartlett’s Test
bartlett.test(Ease_of_Use_Score ~ HMO, data = data)
# # Since p-value = 0.4426 > alpha = 0.05, we failed to reject normality.

# Run ANOVA test
summary(model)

# Conclusion:
# From the one-way Anova test, we get p-value = 3.8e-14 < alpha = 0.05. 
# Therefore, we reject H0 and conclude that there is a significant difference in 
# at least one of the ease of use scores among the three different HMOs. 

# Hypotheses: Days Waiting for Care Score vs HMO
# H0: There is no difference in the mean days waiting for care score among the 
# three different HMOs. 
# HA: There is a significant difference in at least one of the mean days waiting 
# for care score among the three different HMOs. 

# Assumptions:
model = aov(Days_Waiting_for_Care_Score ~ HMO, data = data)

# Normality Check
qqnorm(resid(model)); qqline(resid(model))
# QQ plot looks approximately normal.

# Shapiro-Wilk Test
shapiro.test(resid(model))
# Since p-value = 0.05165 > alpha = 0.05, we failed to reject normality.

# Bartlett’s Test
bartlett.test(Days_Waiting_for_Care_Score ~ HMO, data = data)
# # Since p-value = 0.6332 > alpha = 0.05, we failed to reject normality.

# Run ANOVA test
summary(model)

# Conclusion:
# From the one-way Anova test, we get p-value = 0.532 > alpha = 0.05, therefore 
# we failed to reject H0 and conclude that there is no difference in the mean 
# days waiting for care score among the three different HMOs. 

# Part c): Association
# There is only an association between the ease of use score and HMO because we 
# failed to reject H0 for that test.

# Part d): Scatter plot
cols = c("A", "B", "C")
plot(data$Ease_of_Use_Score, data$Days_Waiting_for_Care_Score,
     pch = 19,
     col = c("red", "blue", "green"),
     xlab = "Ease of Use Score",
     ylab = "Days Waiting For Care Score",
     main = "Ease of Use Score vs Days Waiting For Care Score (by HMO)")
legend("topleft", legend = cols, col = c("red", "blue", "green"), pch = 19, 
       title = "HMO")

# Part e): Correlation Test

# Hypotheses:
# H0: There is no correlation between the ease of use score and days waiting for
# care score.
# HA: There is a correlation between the ease of use score and days waiting for
# care score.

# Run Pearson Test:
cor.test(data$Ease_of_Use_Score, data$Days_Waiting_for_Care_Score, method = "pearson")

# Conclusion:
# The Pearson Correlation Test gives us p-value = 0.7841 > alpha = 0.05. 
# Therefore, we failed to reject H0 and conclude that there is no correlation 
# between the ease of use score and days waiting for care score.

# Part f): One Way MANOVA

# Hypotheses:
# H0: There is no difference in the mean ease of use score and mean days waiting 
# for care score among the three different HMOs. 
# HA: There is a significant difference in at least one of the mean ease of use 
# score and mean days waiting for care score among the three different HMOs.

# Run MANOVA Test
model = manova(cbind(Ease_of_Use_Score, Days_Waiting_for_Care_Score) ~ HMO, data = data)
summary(model)

# Part g): Conclusion
# From the one-way MANOVA test, we get p-value = 5.893e-07 < alpha = 0.05. 
# Therefore we reject H0 and conclude that there is a significant difference in 
# at least one of the mean ease of use score and mean days waiting for care score 
# among the three different HMOs.
# This means that the MANOVA test does highlight an association between the 
# HMO and the two dependent variables (ease-of-use and days-waiting-for-care score).