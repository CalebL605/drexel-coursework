# STAT 202 - Homework 3
# Caleb Liang

# Setup - Import Data From Saved File
library(readr)
call_handling_times <- read_csv("C:/home/USER/College/Drexel/Year 4/Winter Quarter/STAT 202/Assignment/HW3/call_handling_times.csv")
dining_wait_times <- read_csv("C:/home/USER/College/Drexel/Year 4/Winter Quarter/STAT 202/Assignment/HW3/dining_wait_times.csv")
order_totals_promo <- read_csv("C:/home/USER/College/Drexel/Year 4/Winter Quarter/STAT 202/Assignment/HW3/order_totals_promo.csv")

# Problem 1

# One Factor ANOVA Test

# H0: The mean wait time is the same across the three dining locations. 
# H1: The mean wait time is different for at least one dining location.

model = aov(wait_time_min ~ location, data = dining_wait_times)
summary(model)

# alpha = 0.05
# f-value = 59.43
# p-value < 2e-16

# We reject H0 since p-value < alpha
# There is significant evidence that mean wait times differ by dining location.

TukeyHSD(model)

# Food Court vs Campus Cafe and Food Court vs Dining Hall are significantly different.
# Food Court is significantly different compared to Campus Cafe and Dining Hall.

# Problem 2

# Two Factor ANOVA Test With Replication

# Factor A
# H0: The mean call handling time is the same for both the standard process and the AI-assisted process.
# H1: The mean call handling time of the standard process is different than the AI-assisted process. 

# Factor B
# H0: The mean call handling time is the same across the three type of calls.
# H1: The mean call handling time is different for at least one type of call.

# Interaction Effect
# H0: All interactions between process and type of call are equal to 0.
# H1: At least one interaction between process and type of call exists. 

model=aov(handle_time_min~process*call_type, data=call_handling_times)
summary(model)

# alpha = 0.05

# Factor A
# f-value = 1.212
# p-value = 0.2733

# Factor B
# f-value = 61.676
# p-value < 2e-16

# Interaction Effect
# f-value = 4.655
# p-value = 0.0114

# Failed to reject Factor A H0 since p-value > alpha
# Reject Factor B H0 since p-value < alpha
# Reject Interaction Effect H0 since p-value < alpha

# There is no significant evidence that using the standard or AI-assisted process impacts call handling times.
# There is significant evidence that the type of calls impacts call handling times. 
# There is significant evidence that the impact of the process depends on the type of call.

TukeyHSD(model)

# Problem 3

# Two Factor ANOVA Test With Replication

# Factor A
# H0: The average transaction amount is the same for all types of promotion.
# H1: The average transaction amount is different for at least one type of promotion. 

# Factor B
# H0: The average transaction amount is the same for transactions made on phones and desktops.
# H1: The average transaction amount for transactions made on phones is different than desktops.

# Interaction Effect
# H0: All interactions between type of promotion and type of device are equal to 0.
# H1: At least one interaction between type of promotion and type of device exists. 

model=aov(order_total~promotion*device, data=order_totals_promo)
summary(model)

# alpha = 0.05

# Factor A
# f-value = 14.113
# p-value = 2.65e-06

# Factor B
# f-value = 0.011
# p-value = 0.917

# Interaction Effect
# f-value = 1.476
# p-value = 0.232

# Reject Factor A H0 since p-value < alpha
# The average transaction amount is significantly different for types of promotion, while controlling for type of device.

# Failed to reject Factor B H0 since p-value > alpha
# The average transaction amount is not significantly different for types of device, while controlling for type of promotion.

# Failed to reject Interaction Effect H0 since p-value > alpha
# We do not find enough evidence that either of these effects are different when combined.

TukeyHSD(model)

# Do different promotion strategies lead to different spending amounts?
# Yes

# If so, which promotion strategies lead to higher spending amounts? 
# Free Shipping and Buy 2 Get 1 Free promotion strategies leads to higher spending amount.

# Does it matter if the order was placed on a phone or a desktop computer? 
# No

# If promotion strategies do lead to different spending amounts, are the effects different for customers who use phones versus desktop computers to place their orders?
# No