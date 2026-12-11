# STAT 202 - Homework 3
# Caleb Liang

# Setup - Import Data From Saved File
library(readr)
food_delivery <- read_csv("C:/home/USER/College/Drexel/Year 4/Winter Quarter/STAT 202/Assignment/HW4/food_delivery.csv")
gym_times <- read_csv("C:/home/USER/College/Drexel/Year 4/Winter Quarter/STAT 202/Assignment/HW4/gym_times.csv")

# Problem 1

# Using/referencing only the scatterplot, comment on the relationship between 
# wait_time_minutes and workout_time_minutes?

summary(gym_times)
plot(gym_times$wait_time_minutes, gym_times$workout_time_minutes, 
     main = "Impact of Wait Time on Workout Time")
# As the wait time for the cardio machine increases, the average workout time for
# a person using it decreases. 

# What is the correlation between wait_time_minutes and workout_time_minutes? 

cor(gym_times$wait_time_minutes, gym_times$workout_time_minutes)
# -0.4948

# Is the correlation statistically significant? 

cor.test(gym_times$wait_time_minutes, gym_times$workout_time_minutes)
# Yes, p-value < 2.2e-16

# Type out the regression equation (this means to type out the equation for a 
# line that can be directly used to provide estimates) 

model = lm(gym_times$workout_time_minutes~gym_times$wait_time_minutes)
model
# workout_time = -1.005(wait_time) + 50.308

# What is the average workout_time_minutes if wait_time_minutes is 0?

# 50.308
 
# What is the impact on average workout_time_minutes when wait time increases by  1 minute? 

# -1.005

# Is this value statistically significant? 

summary(model)
# Yes, p < 2e-16

# You were asked the impact on average workout_time_minutes when wait time 
# increases by 1 minute. Understanding this is an estimate, what is the largest 
# expected impact that 1 minute of wait time could have on workout_time_minutes? 

confint(model)
# -1.226284

# You were asked the impact on average workout_time_minutes when wait time 
# increases by 1 minute. Understanding this is an estimate, what is the smallest 
# expected impact that 1 minute of wait time could have on workout_time_minutes? 

# -0.7845546

# How much variation in workout_time_minutes can be explained by wait_time_minutes?

# 0.2448, adjusted = 0.2417

# Insert your histogram of model residuals. Does this plot generally exhibit the 
# characteristics that it should? 

hist(model$residuals, main="Histogram of Residuals", xlab="Residuals")

# Explain why you said yes/no. 

# Yes because the histogram of residuals looks approximately normally distributed
# because it has a bell shape, look symmetric, and it peaks at the middle, so it 
# passes the assumption check that the errors are normally distributed.

# Insert your plot of the independent variable versus the model residuals. Does 
# this plot generally exhibit the characteristics that it should? 

plot(gym_times$wait_time_minutes, model$residuals, main="Gym Wait Time vs Residuals", 
     ylab="Residuals", xlab="Wait Time (minutes)")

# Explain why you said yes/no.

# No because the plot has a fan-out pattern instead of the expected no-pattern
# where the spread of all residual values should be equal for each wait time to
# show that errors has equal variance.


# Problem 2

food_delivery$promo_code_used = as.factor(food_delivery$promo_code_used)
food_delivery$time_slot = as.factor(food_delivery$time_slot)
levels(food_delivery$promo_code_used)
levels(food_delivery$time_slot)
food_delivery$promo_code_used = relevel(food_delivery$promo_code_used, ref="No")
food_delivery$time_slot = relevel(food_delivery$time_slot, ref="Morning")

# Type out the regression equation (this means to type out the equation for a 
# line that can be directly used to provide estimates) 

model = lm(food_delivery$delivery_time_minutes~food_delivery$order_total_dollars+
           food_delivery$distance_to_location_miles+food_delivery$promo_code_used
           +food_delivery$time_slot)
summary(model)
# delivery_time = 35.14809 + (-0.09257)(order_total_amount) + 1.47723(distance_to_location) + 
# 0.82007(yes_promo_code_used) + 5.62769(evening_time_slot) + 0.20092(late_night_time_slot) +
# 9.66648(weekend_evening_time_slot)

# What is the intercept? 

# 35.14809

# What situation does the intercept represent? (you cannot simply state the value 
# of y when x=0. It should be stated in the context of the model) 

# The estimate delivery time is 35.14809 minutes in the morning when the promo
# code is not used, the delivery distance is 0 miles, and the total amount of
# the order is 0 dollars. 

# What is the impact on average delivery time minutes if the order total increases by $1? 

# -0.09257

# Is this amount statistically significant? 

# Yes, p = 4.19e-14

# What is the impact on average delivery time minutes if the distance to location 
# gets 1 mile closer? 

# 1.47723

# Is this amount statistically significant? 

# Yes, p < 2e-16 
 
# What is the coefficient of promo code used yes?

# 0.82007

# Is this amount statistically significant? 

# Yes, p = 0.0277

# Explain what the coefficient of promo code used yes means.

# When the customer uses promo code, the estimate food delivery time gets increased by 0.82007 minute.

# What can you say about differences in average delivery times based on time slot?

# Morning: Baseline
# Evening: Statistically Significant Increase
# Late Night: Not Statistically Significant
# Weekend Evening: Statistically Significant Increase

# Which time slots have a statistically lower average delivery time than the morning? 

# None

# Which time slots have a statistically higher average delivery time than the morning? 

# Weekend Evening

# What is the estimated average delivery time for an order that: 
# a. Cost $44
# b. Is for a customer that lives 3.2 miles from the restaurant  
# c. Is for a customer that ordered without a promo code 
# d. Is for a customer that ordered during late night 

# delivery_time = 35.14809 + (-0.09257)(44) + 1.47723(3.2) + 0.20092(1)
# delivery_time = 36.003066
 
# What is the estimated average delivery time for an order that: 
# a. Cost $28
# b. Is for a customer that live 6 miles from the restaurant 
# c. Is for a customer that ordered with a promo code 
# d. Is for a customer that ordered during the morning

# delivery_time = 35.14809 + (-0.09257)(28) + 1.47723(6) + 0.82007(1)
# delivery_time = 42.23958