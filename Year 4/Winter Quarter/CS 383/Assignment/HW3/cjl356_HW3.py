import numpy as np
from sklearn.model_selection import train_test_split
from sklearn.linear_model import LogisticRegression
from sklearn.metrics import accuracy_score, precision_score, recall_score, f1_score

# Read in dataset that has no header and is comma-separated
data = np.loadtxt("spambase.data", delimiter=",")

# Get features and targets
X = data[:, :-1]   # features (57 features)
y = data[:, -1]    # targets  (class labels: 0, 1)

# Split data into train and test sets (2/3 train, 1/3 test, seed=0, shuffled)
X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=1/3, random_state=0, shuffle=True)

# Calculate the mean and standard deviation of the training features for standardization
mean = np.mean(X_train, axis=0)
std = np.std(X_train, axis=0)

# Z-score the training and testing features using the training mean and std
X_train = (X_train - mean) / std
X_test = (X_test - mean) / std

# Train Logistic Regression model with hyperparameters:
model = LogisticRegression(
    l1_ratio=0,         # L2 regularization (penalty was deprecated)
    tol=1e-6,           # Tolerance for stopping criteria
    max_iter=1000       # Maximum number of iterations for convergence
).fit(X_train, y_train) # Train the model on the training data

# Make predictions on the training and testing sets
y_train_pred = model.predict(X_train)
y_test_pred = model.predict(X_test)

# Calculate class priors (proportion of each class in the training data)
p0 = np.mean(y_train == 0)  # Prior probability of class 0
p1 = np.mean(y_train == 1)  # Prior probability of class 1

# Calculate the performance metrics for the training data
train_acc = accuracy_score(y_train, y_train_pred)
train_precision = precision_score(y_train, y_train_pred)
train_recall = recall_score(y_train, y_train_pred)
train_f1 = f1_score(y_train, y_train_pred)

# Calculate the performance metrics for the testing data
test_acc = accuracy_score(y_test, y_test_pred)
test_precision = precision_score(y_test, y_test_pred)
test_recall = recall_score(y_test, y_test_pred)
test_f1 = f1_score(y_test, y_test_pred)

# Print the performance metrics for the Logistic Regression model
print("===== Logistic Regression Results =====")
print("Class Priors:")
print(f"P(y = 0):   {p0:.3f}")
print(f"P(y = 1):   {p1:.3f}")
print()
print("Training Set Metrics:")
print(f"Accuracy:  {train_acc:.3f}")
print(f"Precision: {train_precision:.3f}")
print(f"Recall:    {train_recall:.3f}")
print(f"F1-score:  {train_f1:.3f}")
print()
print("Testing Set Metrics:")
print(f"Accuracy:  {test_acc:.3f}")
print(f"Precision: {test_precision:.3f}")
print(f"Recall:    {test_recall:.3f}")
print(f"F1-score:  {test_f1:.3f}")