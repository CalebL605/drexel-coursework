# Math 411 Lab 2
# Section 063

# Section 2
# Exercise 2.1

# Hypothesis:
# H0: The treatments of river water, deionized water, and sodium water on 
# freshwater mussels affect blood potassium levels the same.
# HA: The treatments of river water, deionized water, and sodium water on 
# freshwater mussels significantly affect blood potassium levels differently.

mussel_data = read.csv(file.choose())
potassium_data = mussel_data$potassium
water = factor(rep(c("river","deionized","sodium"), each = 8))
df = data.frame(potassium = potassium_data, water = water)
aov_model = aov(potassium ~ water, data = df)
anova(aov_model)

# From the Anova test, we can see that at a significance level of alpha = 0.05, 
# we have that p-value < alpha, therefore we reject the null hypothesis and 
# conclude that the treatments of river water, deionized water, and sodium water 
# on freshwater mussels significantly affect blood potassium levels differently.

TukeyHSD(aov_model)

# From the Tukey test, we can see that each of the p-values are less than 0.05
# so all of the difference are significant. 


# Exercise 2.2

# Hypothesis:
# H0: There is no difference in cellulase activity in the four genetic variants 
# of a fungus species.
# HA: There is a significant difference in cellulase activity in the four genetic 
# variants of a fungus species.

variant_data = read.csv(file.choose())
activity_data = variant_data$activity
variant = factor(rep(c("a", "b", "c", "d"), each = 6))
df = data.frame(activity = activity_data, variant = variant)
aov_model = aov(activity ~ variant, data = df)
anova(aov_model)

# From the Anova test, we can see that at a significance level of alpha = 0.05, 
# we have that p-value < alpha, therefore we reject the null hypothesis and 
# conclude that there is a significant difference in cellulase activity in the 
# four genetic variants of a fungus species.

TukeyHSD(aov_model)

# From the Tukey test, we can see that all of the p-values except for the 
# difference between variant D and variant A are less than 0.05. This tells us
# that the variant A and D are similar but the difference amongst the rest are
# significant.


# Section 3
# Exercise 3.1

# Hypothesis:
# H0: Exposures to zero benzene, 50ppm of benzene, and water saturated with 
# benzene does not affect brain size of tadpoles. 
# HA: Exposures to zero benzene, 50ppm of benzene, and water saturated with 
# benzene does significantly affect brain size of tadpoles differently. 

frog_data = read.csv(file.choose())
brain_size = frog_data$brain.size
format = factor(rep(c("zero", "fifty", "saturated"), each = 6))
df = data.frame(brain_size = brain_size, format = format)
kruskal.test(brain_size ~ format, data = df)

# Conclusion:
# From the Kruskal-Wallis test, we can see that p-value = 0.0006865 < alpha = 0.05
# so that we reject the null hypothesis and conclude that exposure to different
# levels of benzene does significantly affect brain size of tadpoles differently. 


# Section 4
# Exercise 4.1

# Hypothesis:
# H0: There is no difference in the weight of eggs produced by turkey hens on
# different diets.
# HA: There is a significant difference in the weight of eggs produced by turkey 
# hens on different diets.

# Assumptions:
egg_weights = c(123, 117, 119, 126, 114, 125, 118, 
                99, 101, 96, 103, 106, 102, 100,
                115, 96, 99, 88, 97, 117, 98)
diet = factor(rep(c("A", "B", "C"), each = 7))
df = data.frame(egg_weights = egg_weights, diet = diet)
aov_model = aov(egg_weights ~ diet, data = df)

# Normality Check
qqnorm(residuals(aov_model), main = "QQ Plot of ANOVA Residuals")
qqline(residuals(aov_model))
# QQ plot looks normal.

# Shapiro-Wilk Test
shapiro.test(residuals(aov_model))
# Since p-value = 0.1766 > alpha = 0.05, we failed to reject normality.

# Bartlett’s Test
bartlett.test(egg_weights ~ diet, data = df)
# Since p-value = 0.01278 < alpha = 0.05, we reject normality.

# Transform Data
transformed_egg_weights = sqrt(egg_weights)
transformed_df = data.frame(transformed_egg_weights = transformed_egg_weights, 
                            diet = diet)
transformed_aov_model = aov(transformed_egg_weights ~ diet, data = df)

# Normality Check
qqnorm(residuals(transformed_aov_model), main = "QQ Plot of ANOVA Residuals")
qqline(residuals(transformed_aov_model))
# QQ plot looks normal.

# Shapiro-Wilk Test
shapiro.test(residuals(transformed_aov_model))
# Since p-value = 0.1398 > alpha = 0.05, we failed to reject normality.

# Bartlett’s Test
bartlett.test(transformed_egg_weights ~ diet, data = transformed_df)
# Since p-value = 0.01051 < alpha = 0.05, we reject normality.

# Assumptions are violated, using Kruskal-Wallis test on original data.
kruskal.test(egg_weights ~ diet, data = df)

# Conclusion
# From the Kruskal-Wallis test, we can see that p-value = 0.002173 < alpha = 0.05
# so that we reject the null hypothesis and conclude that there is a significant 
# difference in the weight of eggs produced by turkey hens on different diets.
