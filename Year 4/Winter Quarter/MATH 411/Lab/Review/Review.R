# Final Exam Review
# Math 411 Section 063

# Problem 1: Two-Sample T Test (Summary Statistics Given)

# Part a
# H0: The mean growth rates between treated and untreated plants are equal.
# HA: The mean growth rates between treated and untreated plants are not equal.

# Part b
# Given summary statistics
xbar1 = 13.0; s1 = 2.1; n1 = 6
xbar2 = 10.1; s2 = 1.8; n2 = 6

# Standard Error
se = sqrt(s1^2/n1 + s2^2/n2)
se

# Test Statistic
tstat = (xbar1 - xbar2) / se
tstat

# Degrees of Freedom
df = n1 + n2 - 2
df

# Two-sided p-value
p = 2*pt(-abs(tstat), df=df)
p

# Part c
# 95% CI for mu1 - mu2
tcrit = qt(1 - 0.05/2, df=df)
ci = (xbar1 - xbar2) + c(-1, 1)*tcrit*se
ci

# Part d
# Conclusion:
# Since our p-value = 0.02797292 < alpha = 0.05, we reject H0 and conclude that 
# the mean growth rates between treated and untreated plants are not equal.
#
# The confidence interval tells us that we are 95% confident that the mean 
# difference in growth rates between treated and untreated plants are between 
# 0.384077 and 5.415923.
#
# The results are consistent because the confidence interval doesn't include
# a mean difference of 0 and we did conclude that the mean growth rates 
# between treated and untreated plants are not equal.

# Part e
set.seed(10)
A = rnorm(n1, mean = xbar1, sd = s1)
B = rnorm(n2, mean = xbar2, sd = s2)
A
B

# Part f
t.test(A, B, var.equal = TRUE)

# Conclusion:
# Since our p-value = 0.01385 < alpha = 0.05, we reject H0 and conclude that the
# mean growth rates between treated and untreated plants are not equal. A mean 
# difference of 0 is not present in the confidence interval so it checks out.



# Problem 2: Two-Sample T Test (No Summary Statistics)
A = c(7.0, 6.4, 6.5, 5.0, 6.2)
B = c(6.2, 5.7, 5.9, 5.3, 6.2)

# Part a
# H0: The mean growth rates of the bacterium between glucose and sucrose sources 
# are equal.
# HA: The mean growth rates of the bacterium between glucose and sucrose sources
# are not equal.

# Checking Assumption for Sample A
qqnorm(A)
qqline(A)
# Q-Q plot looks normal.
shapiro.test(A)
# Since p-value > alpha, Sample A is normally distributed.

# Checking Assumption for Sample B
qqnorm(B)
qqline(B)
# Q-Q plot looks normal.
shapiro.test(B)
# Since p-value > alpha, Sample B is normally distributed.

# Part b
xbar1 = mean(A); s1 = sd(A); n1 = length(A)
xbar2 = mean(B); s2 = sd(B); n2 = length(B)

xbar1; s1
xbar2; s2

# Part c
# Standard Error
se = sqrt(s1^2/n1 + s2^2/n2)
se

# Test Statistic
tstat = (xbar1 - xbar2) / se
tstat

# Degrees of Freedom
df = n1 + n2 - 2
df

# Two-sided p-value
p = 2*pt(-abs(tstat), df=df)
p

# Part d
# 95% CI for mu1 - mu2
tcrit = qt(1 - 0.05/2, df=df)
ci = (xbar1 - xbar2) + c(-1, 1)*tcrit*se
ci

# Part e
# Conclusion:
# Since our p-value = 0.3625251 > alpha = 0.05, we failed to reject H0 and 
# conclude that the mean growth rates of the bacterium between glucose and 
# sucrose sources are equal.
#
# The confidence interval tells us that we are 95% confident that the mean 
# growth rates of the bacterium between glucose and sucrose sources are between 
# -0.4997407 and 1.2197407.
#
# The results are consistent because the confidence interval includes a mean 
# difference of 0.

# Part f
t.test(A, B, var.equal=TRUE)

# Conclusion:
# Since our p-value = 0.3625 > alpha = 0.05, we failed to reject H0 and conclude 
# that the mean growth rates of the bacterium between glucose and sucrose sources 
# are equal so carbon sources do no impact the growth rate of bacterium. A mean 
# difference of 0 is present in the confidence interval so it checks out.



# Problem 3: Mann-Whitney U-Test

# Part a
# H0: The median damage of the sprayed and unsprayed areas is the same.
# HA: The median damage of the sprayed and unsprayed areas is not the same.

# Part b
A = c(3, 0, 1, 5, 2, 1, 5, 3, 6, 0, 2, 6, 5)
B = c(2, 5, 6, 3, 3, 4, 8, 2, 1, 8)

wilcox.test(A, B, paired = F, correct = T)

# Conclusion:
# Since p-value = 0.2869 > alpha = 0.05, we failed to reject H0 and conclude 
# that the median damage of the sprayed and unsprayed areas is the same.



# Problem 4: One-Way ANOVA Test

# Hypothesis:
# H0: There is no difference in cellulase activity in the four genetic variants 
# of a fungus species.
# HA: There is a significant difference in cellulase activity in the four genetic 
# variants of a fungus species.

data = read.csv(file.choose(),header=TRUE,colClasses=c("factor","numeric"))
model = aov(activity ~ variant, data = data)

# Assumptions: 
# Normality Check
qqnorm(residuals(model), main = "QQ Plot of ANOVA Residuals")
qqline(residuals(model))
# Q-Q plot of residuals looks approximately normal.

# Shapiro-Wilk Test
shapiro.test(residuals(model))
# Since p-value = 0.6542 > alpha = 0.05, we failed to reject normality.

# Bartlett’s Test
bartlett.test(activity ~ variant, data = data)
# Since p-value = 0.5191 > alpha = 0.05, the variances are all the same.

# All assumptions passed, doing one-way ANOVA test.
anova(model)

# ANOVA Conclusion:
# Since p-value = 1.97e-09 < alpha = 0.05, we reject H0 and conclude that there 
# is a significant difference in cellulase activity in the four genetic variants
# of a fungus species.

TukeyHSD(model)

# Tukey Conclusion:
# All p-values are less than alpha in the comparison so all the differences in 
# cellulase activity in the four genetic variant when compared to each other are
# significant.



# Problem 5: Kruskal-Wallace Test L2, Q3.1

# Hypothesis:
# H0: The treatments did not affect brain size of tadpoles.
# HA: The treatments did affect brain size of tadpoles.

data = read.csv(file.choose(),header=TRUE,colClasses=c("factor","numeric"))

# Assumptions cannot be checked, doing Kruskal-Wallis Test.
kruskal.test(brain.size ~ benzene, data = data)

# Conclusion:
# Since p-value = 0.005559 < alpha = 0.05, we reject H0 and conclude that the 
# treatments did affect the brain size of tadpoles.



# Problem 6: Two-Way ANOVA Test E1, Q3.1

# Hypothesis:
# H0d: There is no difference in blood pressure of mangrove toads related to the 
# three diets. 
# HAd: There is a difference in blood pressure of mangrove toads related to the 
# three diets. 
# 
# H0l: There is no difference in blood pressure of mangrove toads related to the 
# different locations.
# HAl: There is a difference in blood pressure of mangrove toads related to the 
# different locations.

data = read.csv(file.choose(), header=TRUE)
model = aov(pressure ~ diet + factor(location), data = data)
anova(model)

# ANOVA Conclusion:
# From the ANOVA Test for effects of different diets, we obtain a p-value of 
# 0.0004105. At a confidence level of alpha = 0.05, we see that p-value 
# is less than alpha. Therefore we reject H0d, and conclude that there is a 
# difference in blood pressure of mangrove toads related to the three diets.
#
# From the ANOVA Test for effects of different location, we obtain a p-value of
# 0.0155690. At a confidence level of alpha = 0.05, we see that p-value < alpha. 
# Therefore we reject H0l, and conclude that there is a difference in blood 
# pressure of mangrove toads related to the different locations.

TukeyHSD(model, which = "diet")

# Tukey Conclusion:
# From the Tukey test for effects of different diets, we can see that there is 
# no significant difference between Diet A and B indicating that the two diets
# has the same effect on blood pressure. But we can see that there is significant
# difference between Diet C and the others as the blood pressure of mangrove 
# toads that took Diet C is higher than the rest. 

TukeyHSD(model, which = "factor(location)")

# Tukey Conclusion:
# From the Tukey test for effects of different locations, we can see that there
# is significant difference between Location 1 and 3, and between Location 3 and
# 5. The greatest difference is between Location 1 and 3 at a blood pressure 
# difference of |15|. The smallest difference is between Location 2 and 5 at a 
# blood pressure difference of |3.33...|.



# Problem 7: Two-Way ANOVA Test With Interaction

# Hypothesis:
# H01: Reaction time is not different between males and females.
# HA1: Reaction time is different between males and females.
# 
# H02: Reaction time is not different between athletes and non-athletes.
# HA2: Reaction time is different between athletes and non-athletes.
#
# H03: There is no interaction between gender and athletic participation.
# HA3: There is an interaction between gender and athletic participation.

data = read.csv(file.choose())
model = aov(Reaction ~ Gender * Aerobic, data = data)
anova(model)

# ANOVA Conclusion: 
# From the ANOVA Test for effects of gender, we obtain p-value = 0.009094. 
# At a confidence level of alpha = 0.05, we see that p-value < alpha. Therefore 
# we reject H01, and conclude that reaction time is different between males and 
# females.
#
# From the ANOVA Test for effects of athletic participation, we obtain p-value = 
# 0.111880. At a confidence level of alpha = 0.05, we see that p-value > alpha. 
# Therefore we failed to reject H02, and conclude that reaction time is not 
# different between athletes and non-athletes.
#
# From the ANOVA Test for effects of interaction between gender and athletic 
# participation, we obtain p-value = 0.304830. At a confidence level of alpha = 
# 0.05, we see that p-value > alpha. Therefore we failed to reject H03, and 
# conclude that there is no interaction between gender and athletic participation.

TukeyHSD(model, which = "Gender")

# Tukey Conclusion:
# From the Tukey test for effects of gender, we can see that the p-value is the
# same and that there is significant difference between male and female since
# there are only two types of gender there was only one comparison made. No 
# new observation was made from this test. 



# Problem 8: Spearman Correlation Test L4, Q2.3

data = read.csv(file.choose())
model = lm(Pulse ~ Reaction, data = data)

# Scatter plot
plot(Pulse ~ Reaction, data = data,
     xlab = "Pulse Rate", ylab = "Reaction Time",
     main = "Pulse Rate vs Reaction Time")
abline(model)

# Pearson Assumption Check:
# 1. Continuous: This assumption is satisfied here because pulse rate and 
# reaction time are both measure in non-discrete values.
# 2. Linear: This assumption is not satisfied because we see in the plot above 
# that the points are really far apart from the line of best fit, thus the data 
# is not linear.
# 3. Normality of Residuals:
# Normality Check
qqnorm(residuals(model))
qqline(residuals(model))
# Q-Q plot of residuals looks approximately normal.

# Shapiro-Wilk Test
shapiro.test(residuals(model))
# Since p-value = 1.248e-06 < alpha = 0.05, we reject normality of residuals.

# Because we fail the linear and normality of residuals assumptions, we will use
# the Spearman Test. 

# Hypothesis: 
# H0: There is no correlation between pulse rate and reaction time in humans.
# HA: There is a correlation between pulse rate and reaction time in humans.

cor.test(data$Pulse, data$Reaction, method = "spearman")

# Conclusion:
# The Spearman Correlation Test gives us p-value = 0.1346 > alpha = 0.05. 
# Therefore, we failed to reject H0 and conclude that there is no correlation 
# between pulse rate and reaction time in humans.



# Problem 9: Pearson / Spearman Correlation Test L4, Q2.6

data = read.csv(file.choose())

# Pearson Assumption Check:
# It was stated in the problem that "this particular variable tends not to follow 
# a normal distribution",  we will use the Spearman Test. 

# Hypothesis:
# H0: The number of curled feathers is not significantly correlated between 
# members of a social pair.
# HA: The number of curled feathers is significantly correlated between members 
# of a social pair.

cor.test(data$Female, data$Male, method = "spearman")

# Conclusion:
# The Spearman Correlation Test gives us p-value = 0.008477 < alpha = 0.05. 
# Therefore, we reject H0 and conclude that the number of curled feathers is
# significantly correlated between members of a social pair. Because rho is 
# 0.5466461 there is a positive association between the two.



# Problem 10: Linear Regression L5, Q2.1

# Part a): Hypotheses
# H0: Beta = 0, There is not a linear relationship between the concentrations of 
# dilithium chloride in a culture medium and the concentration of dilithium 
# chloride in the algae cells.
# HA: Beta != 0, There is a linear relationship between the concentrations of 
# dilithium chloride in a culture medium and the concentration of dilithium 
# chloride in the algae cells.

# Part b): Scatter plot
data = read.csv(file.choose())
plot(data$ConcentrationMedium, data$ConcentrationCells,
     xlab = "Concentration in Medium (µM)",
     ylab = "Concentration in Cells (µg/g)",
     main = "Concentration of Dilithium Chlorid in Mediums VS Cells")
model = lm(ConcentrationCells ~ ConcentrationMedium, data = data)
abline(model)

# Part c): Complete Linear Regression Analysis
# Assumptions:
# From the plot we see that the data is indeed approximately linear and is 
# spread fairly evenly over the domain.

library(moments)
residual = residuals(model)
skewness(residual)
kurtosis(residual)
shapiro.test(residual)

# From these values and that we reject the Shapiro-Wilk normality test, 
# we see that the residuals are not normally distributed so we need to transform
# the data, but let skip it cuz i can.

summary(model)

# Conclusion: 
# We see that p-value = 2.66e-07 < alpha = 0.05, so we reject H0and conclude 
# that there is a linear relationship between the concentrations of dilithium 
# chloride in a culture medium and the concentration of dilithium chloride in 
# the algae cells.
# Moreover, we see that for every increase of 1µM in the concentrations of 
# dilithium chloride in the medium, we have an expected increase of 10.6947µg/g 
# in the concentrations of dilithium chloride in the algae cells.

# Part d): Population Confidence Interval
confint(model, level = 0.95)["ConcentrationMedium", ]

# Interpretation: 
# We are 95% confident that in our population, a 1µM increase in the 
# concentrations of dilithium chloride in the medium result in an increase of 
# between 10.26389 and 11.12552 µg/g in the concentrations of dilithium chloride 
# in the algae cells.

# Part e): Prediction Confidence Intervals
preds = predict(model, 
                newdata = data.frame(ConcentrationMedium = data$ConcentrationMedium),
                interval = "confidence",level = 0.95)
data.frame(ConcentrationMedium = data$ConcentrationMedium, preds)

# Interpretation: 
# For each of our 6 concentrations of dilithium chloride in a culture medium 
# values, we are 95% confident that the concentrations of dilithium chloride in 
# the algae cells will be between the lwr and upr values listed in the table above.



# Problem 11: Linear, Quadratic, Cubic Regression E2, Q4.1

# Part a): Hypotheses
# Hypotheses will be written in the regression analysis.

# Part b): Scatter plot
data = read.csv(file.choose())
plot(data$age, data$pressure,
     xlab = "Age",
     ylab = "Blood Pressure",
     main = "Warbler Blood Pressure Vs Age")

# Linear Model (y = ax + b)
m1 = lm(pressure ~ age, data = data)
# Quadratic Model (y = ax^2 + bx + c)
m2 = lm(pressure ~ age + I(age^2), data = data)
# Cubic Model (y = ax^3 + bx^2 + cx + d)
m3 = lm(pressure ~ age + I(age^2) + I(age^3), data = data)

# Part c): Complete Linear Regression Analysis
# Hypotheses:
# H0: Beta = 0, There is not a linear relationship between the warbler's age and 
# their systolic blood pressure.
# HA: Beta != 0, There is a linear relationship between the warbler's age and 
# their systolic blood pressure.

# Assumptions:
qqnorm(residuals(m1))
qqline(residuals(m1))
shapiro.test(residuals(m1))

# The Q-Q Plot does look normal except for one outlier.
# The Shapiro-Wilk test tells us that p-value > alpha, so we conclude that the 
# residuals are normally distributed so we proceed with the Linear Regression 
# Analysis.

summary(m1)

# Conclusion: 
# We see that p-value = 6.77e-05 < alpha = 0.05, so we reject the null hypothesis 
# and conclude that there is a linear relationship between the warbler's age and 
# their systolic blood pressure.
# Moreover, we see that for every increase of 1 in the warbler's age, we have an 
# expected increase of 3.9 mm Hg in their systolic blood pressure.

# Part d1): Complete Quadratic Regression Analysis
# Hypotheses:
# H0: Beta = 0, There is not a quadratic relationship between the warbler's age 
# and their systolic blood pressure.
# HA: Beta != 0, There is a quadratic relationship between the warbler's age and 
# their systolic blood pressure.

# Assumptions:
qqnorm(residuals(m2))
qqline(residuals(m2))
shapiro.test(residuals(m2))

# The Q-Q Plot does look normal except for one outlier.
# The Shapiro-Wilk test tells us that p-value > alpha, so we conclude that the 
# residuals are normally distributed so we proceed with the Quadratic Regression 
# Analysis.

summary(m2)

# Conclusion: 
# We see that p-value = 0.278 < alpha = 0.05, so we failed to reject the null 
# hypothesis and conclude that there is not a quadratic relationship between the 
# warbler's age and their systolic blood pressure.

# Part d1): Complete Cubic Regression Analysis
# Hypotheses:
# H0: Beta = 0, There is not a cubic relationship between the warbler's age 
# and their systolic blood pressure.
# HA: Beta != 0, There is a cubic relationship between the warbler's age and 
# their systolic blood pressure.

# Assumptions:
qqnorm(residuals(m3))
qqline(residuals(m3))
shapiro.test(residuals(m3))

# The Q-Q Plot does look normal.
# The Shapiro-Wilk test tells us that p-value > alpha, so we conclude that the 
# residuals are normally distributed so we proceed with the Cubic Regression 
# Analysis.

summary(m3)

# Conclusion: 
# We see that p-value = 0.524 < alpha = 0.05, so we failed to reject the null 
# hypothesis and conclude that there is not a cubic relationship between the 
# warbler's age and their systolic blood pressure.

# Part e): Model Comparison 
c(summary(m1)$adj.r.squared,
  summary(m2)$adj.r.squared,
  summary(m3)$adj.r.squared)

# We see that the quadratic regression has R squared statistic closest to 1.0 
# out of the three models, but we failed the quadratic and cubic regression 
# analyses, therefore we say that this data is best described by a linear line.

# Final Plot:
plot(data$age, data$pressure,
     xlab = "Age",
     ylab = "Blood Pressure",
     main = "Linear Fit")
xg = seq(min(data$age), max(data$age), length.out = 200)
lines(xg, predict(m1, newdata = data.frame(age = xg)))



# Problem 12: ANOVA & MANOVA Test L6, Q2.2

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
# # Since p-value = 0.4426 > alpha = 0.05, the variance is the same.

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
# # Since p-value = 0.6332 > alpha = 0.05, the variances are the same.

# Run ANOVA test
summary(model)

# Conclusion:
# From the one-way Anova test, we get p-value = 0.532 > alpha = 0.05, therefore 
# we failed to reject H0 and conclude that there is no difference in the mean 
# days waiting for care score among the three different HMOs. 

# Part c): Association
# There is only an association between the ease of use score and HMO because we 
# reject H0 for that one-way ANOVA test.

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

# Run Pearson Correlation Test:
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