# Math 411 Lab 5
# Section 063

# Section 2

# Exercise 2.1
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

residual = residuals(model)
skewness(residual)
kurtosis(residual)
shapiro.test(residual)

# From these values and that we failed to reject the Shapiro-Wilk normality test, 
# we see that the residuals are normally distributed so we can proceed with a 
# linear regression analysis:

summary(model)

# Conclusion: 
# We see that p-value = 0.8116 < alpha = 0.05, so we reject the null hypothesis 
# and conclude that there is a linear relationship between the concentrations of 
# dilithium chloride in a culture medium and the concentration of dilithium 
# chloride in the algae cells.
# Moreover, we see that for every increase of 1µM in the concentrations of 
# dilithium chloride in the medium, we have an expected increase of 10.75922µg/g 
# in the concentrations of dilithium chloride in the algae cells.

# Part d): Population Confidence Interval
confint(model, level = 0.95)["ConcentrationMedium", ]

# Interpretation: 
# We are 95% confident that in our population, a 1µM increase in the 
# concentrations of dilithium chloride in the medium result in an increase of 
# between 10.50038 and 11.01806 µg/g in the concentrations of dilithium chloride 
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

# Exercise 2.2
# Part a): Hypotheses
# H0: Beta = 0, There is not a linear relationship between the distances from a 
# major highway and the cadmium concentrations of grasses.
# HA: Beta != 0, There is a linear relationship between the distances from a 
# major highway and the cadmium concentrations of grasses.

# Part b): Scatter plot
data = read.csv(file.choose())
plot(data$Distance, data$Cadmium,
     xlab = "Distance (m)",
     ylab = "Cadmium (µg / kg)",
     main = "Distances From a Major Highway VS Cadmium Concentrations of Grass")
model = lm(Cadmium ~ Distance, data = data)
abline(model)

# Part c): Complete Linear Regression Analysis
# Assumptions:
# From the plot above, we see that the data is not linear. This violates the 
# assumptions of linear regression so we will transform the data by taking the 
# logarithm of the cadmium concentrations of grasses and try again.

data$Cadmium = log(data$Cadmium)
plot(data$Distance, data$Cadmium,
     xlab = "Distance (m)",
     ylab = "Log Cadmium (µg / kg)",
     main = "Distances From a Major Highway VS Log Cadmium Concentrations of Grass")
model = lm(Cadmium ~ Distance, data = data)
abline(model)

# The log transformed data does indeed now look linearly distributed, so we will
# proceed by checking to see if the residuals of the model are normal.

residual = residuals(model)
skewness(residual)
kurtosis(residual)
shapiro.test(residual)

# From these values and that we reject the Shapiro-Wilk normality test, we see 
# that the residuals are not normally distributed but I was told to proceed with 
# a linear regression analysis on the transformed data anyways:

# New Hypotheses: 
# H0: Beta = 0, There is not a linear relationship between the distances from a 
# major highway and the log of cadmium concentrations of grasses.
# HA: Beta != 0, There is a linear relationship between the distances from a 
# major highway and the log of cadmium concentrations of grasses.

summary(model)

# Conclusion: 
# We see that p-value = 0.000426 < alpha = 0.05, so we reject the null hypothesis 
# and conclude that there is a linear relationship between the distances from a 
# major highway and the log of cadmium concentrations of grasses.
# Moreover, we see that for every increase of 1m in the distances from a major 
# highway, we have an expected decrease of -0.31648µg/kg in the log of cadmium 
# concentrations of grasses. Equation: log(y) = -0.31648x + 4.65009

# Part d): Population Confidence Interval
confint(model, level = 0.95)["Distance", ]

# Interpretation: 
# We are 95% confident that in our population, a 1m increase in the distances 
# from a major highway result in a decrease of between -0.3983093 and -0.2346543µg/kg
# in the log of cadmium concentrations of grasses.

# Part e): Prediction Confidence Intervals
preds = predict(model, 
                newdata = data.frame(Distance = data$Distance),
                interval = "confidence",level = 0.95)
data.frame(Distance = data$Distance, preds)

# Interpretation: 
# For each of our 6 distances from a major highway values, we are 95% confident 
# that the log of cadmium concentrations of grasses will be between the lwr and 
# upr values listed in the table above.


# Exercise 2.3
# According to the problem, the relationship does not appear to be linear and we
# are told to transform.

# Part a): Hypotheses
# H0: Beta = 0, There is not a linear relationship between the environmental 
# temperature and the body temperature of belted kingfisher nestlings.
# HA: Beta != 0, There is a linear relationship between the environmental 
# temperature and the body temperature of belted kingfisher nestlings.

# Part b): Scatter plot
data = read.csv(file.choose())
plot(data$Environment, data$Body,
     xlab = "Environment Temperature (degrees C)",
     ylab = "Body Temperature (degrees C)",
     main = "Environment Temperature VS Body Temperature of Belted Kingfisher Nestlings")
model = lm(Body ~ Environment, data = data)
abline(model)

# Part c): Complete Linear Regression Analysis
# Assumptions:
# From the plot we see that the data is indeed approximately linear and is 
# spread fairly evenly over the domain.

residual = residuals(model)
skewness(residual)
kurtosis(residual)
shapiro.test(residual)

# From these values and that we failed to reject the Shapiro-Wilk normality test, 
# we see that the residuals are normally distributed so we can proceed with a 
# linear regression analysis:

summary(model)

# Conclusion: 
# We see that p-value = 3.74e-12 < alpha = 0.05, so we reject the null hypothesis 
# and conclude that there is a linear relationship between the environmental 
# temperature and the body temperature of belted kingfisher nestlings.
# Moreover, we see that for every increase of 1 degrees C in the environmental 
# temperature, we have an expected increase of 0.81635 degrees C in the body 
# temperature of belted kingfisher nestlings.

# Part d): Population Confidence Interval
confint(model, level = 0.95)["Environment", ]

# Interpretation: 
# We are 95% confident that in our population, a 1 degrees C increase in the 
# environmental temperature result in an increase of between 0.6838354 and 
# 0.9488660 degrees C in the body temperature of belted kingfisher nestlings.

# Part e): Prediction Confidence Intervals
preds = predict(model, 
                newdata = data.frame(Environment = data$Environment),
                interval = "confidence",level = 0.95)
data.frame(Environment = data$Environment, preds)

# Interpretation: 
# For each of our 26 concentrations of environmental temperature values, we are 
# 95% confident that the body temperature of belted kingfisher nestlings will be 
# between the lwr and upr values listed in the table above.


# Exercise 2.4
# Part a): Hypotheses
# H0: Beta = 0, There is not a linear relationship between the population density
# and the log of serum corticosterone concentrations in juvenile hamsters.
# HA: Beta != 0, There is a linear relationship between the population density
# and the log of serum corticosterone concentrations in juvenile hamsters.

# Part b): Scatter plot
data = read.csv(file.choose())
data$Corticosterone = log(data$Corticosterone)
plot(data$Density, data$Corticosterone,
     xlab = "Density (m)",
     ylab = "Log Serum Corticosterone (ng / ml)",
     main = "Population Density VS Log Serum Corticosterone Concentrations")
model = lm(Corticosterone ~ Density, data = data)
abline(model)

# Part c): Complete Linear Regression Analysis
# Assumptions:
# From the plot above, the log transformed data looks linearly distributed, so 
# we will proceed by checking to see if the residuals of the model are normal.

residual = residuals(model)
skewness(residual)
kurtosis(residual)
shapiro.test(residual)

# From these values and that we failed to reject the Shapiro-Wilk normality test, 
# we see that the residuals are normally distributed so I will proceed with a 
# linear regression analysis on the transformed data:

summary(model)

# Conclusion: 
# We see that p-value = 6.63e-16 < alpha = 0.05, so we reject the null hypothesis 
# and conclude that there is a linear relationship between the population density
# and the log of serum corticosterone concentrations in juvenile hamsters.
# Moreover, we see that for every increase of 1 in population density, we have 
# an expected increase of 1.17972 ng/ml in the log of serum corticosterone 
# concentrations in juvenile hamsters.

# Part d): Population Confidence Interval
confint(model, level = 0.95)["Density", ]

# Interpretation: 
# We are 95% confident that in our population, a 1 increase in the population
# density result in a increase of between 1.125523 and 1.233914 ng/ml in the 
# log of serum corticosterone concentrations in juvenile hamsters.

# Part e): Prediction Confidence Intervals
preds = predict(model, 
                newdata = data.frame(Density = data$Density),
                interval = "confidence",level = 0.95)
data.frame(Density = data$Density, preds)

# Interpretation: 
# For each of our 15 population density values, we are 95% confident that the 
# log of serum corticosterone concentrations in juvenile hamsters will be 
# between the lwr and  upr values listed in the table above.