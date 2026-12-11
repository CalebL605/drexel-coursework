import os
import numpy as np
import pandas as pd
from PIL import Image
from sklearn.model_selection import train_test_split
from sklearn.naive_bayes import GaussianNB, CategoricalNB
from sklearn.metrics import accuracy_score, confusion_matrix

# Hyperparameter
RANDOM_SEED = 5

# ----------------------------------------------- PART 1 -----------------------------------------------

# read in cartiotocography dataset
ctg_data = pd.read_csv("CTG.csv")

# Remove rows with missing values (first row)
ctg_data = ctg_data.dropna()

# Get features and targets (second to last column is discarded)
X = ctg_data.iloc[:, :-2]  # features (21 features)
Y = ctg_data.iloc[:, -1]   # targets  (class labels: 1, 2, 3)

# Shuffle and split data into train and test sets (2/3 train, 1/3 test)
X_train, X_test, Y_train, Y_test = train_test_split(X, Y, test_size=1/3, random_state=RANDOM_SEED, shuffle=True)

# Train Gaussian Naive Bayes Classifier
model = GaussianNB().fit(X_train, Y_train)

# Make predictions on the training and testing sets
Y_train_pred = model.predict(X_train)
Y_test_pred = model.predict(X_test)

# Calculate class priors (proportion of each class in the training data)
p1 = np.mean(Y_train == 1)  # Prior probability of class 1
p2 = np.mean(Y_train == 2)  # Prior probability of class 2
p3 = np.mean(Y_train == 3)  # Prior probability of class 3

# Calculate the accuracy scores for the training and testing sets
train_acc = accuracy_score(Y_train, Y_train_pred)
test_acc = accuracy_score(Y_test, Y_test_pred)

# Generate confusion matrix for training and testing data
train_cm = confusion_matrix(Y_train, Y_train_pred)
test_cm = confusion_matrix(Y_test, Y_test_pred)

# Print the required outputs
print("======= Part 1: CTG Dataset =======")
print("Class Priors:")
print(f"P(y = 1): {p1:.4f}")
print(f"P(y = 2): {p2:.4f}")
print(f"P(y = 3): {p3:.4f}")
print(f"\nTesting Accuracy: {test_acc:.4f}")
print("\nTesting Confusion Matrix:")
print(test_cm)

# ----------------------------------------------- PART 2 -----------------------------------------------

# get yalefaces dataset directory
imgdir = "./yalefaces"

# initialize X and Y as empty lists
X = []
Y = []

# Read all images in the directory
for filename in sorted(os.listdir(imgdir)):
	# Ignore text files and only process image files
    if filename.endswith('.txt'):
        continue

    # Flatten the image to a size of (1,1600) and append to data matrix X
    img = Image.open(os.path.join(imgdir, filename)).convert('L')   # Convert to grayscale
    img = img.resize((40, 40), Image.NEAREST)                       # Resize to 40x40 using nearest neighbor
    img = np.atleast_2d(np.array(img.getdata(), dtype=np.float64))  # Flatten the image to a 1D array
    X.append(img.flatten())                                         # Append the flattened image to the data matrix X

    # Extract the subject number from the filename as the label and append to Y
    label = int(filename.split('.')[0][7:]) 
    Y.append(label)

# Convert X and Y to numpy arrays
X = np.array(X, dtype=np.uint8) # Shape should be (154, 1600), values in [0, 255]
Y = np.array(Y) # Shape should be (154,)

# Initialize X_train, X_test, Y_train, Y_test as empty lists
X_train = []
X_test = []
Y_train = []
Y_test = []

# Loop through each unique subject in Y
for subject in np.unique(Y):
    indices = np.where(Y == subject)[0]     # Get indices of samples for the current subject
    X_subject = X[indices]                  # Get features for the current subject
    Y_subject = Y[indices]                  # Get labels for the current subject

    # Shuffle and split the data into train and test sets (2/3 train, 1/3 test)
    X_s_train, X_s_test, Y_s_train, Y_s_test = train_test_split(
        X_subject, Y_subject, test_size=1/3, random_state=RANDOM_SEED, shuffle=True)

    # Append the split data for the current subject to the overall train and test sets
    X_train.extend(X_s_train)
    X_test.extend(X_s_test)
    Y_train.extend(Y_s_train)
    Y_test.extend(Y_s_test)

# Convert the lists to numpy arrays
X_train = np.array(X_train)
X_test = np.array(X_test)
Y_train = np.array(Y_train)
Y_test = np.array(Y_test)

# Train Categorical Naive Bayes Classifier
model = CategoricalNB(min_categories=256).fit(X_train, Y_train)

# Make predictions on the training and testing sets
Y_train_pred = model.predict(X_train)
Y_test_pred = model.predict(X_test)

# Calculate class priors (proportion of each class in the training data)
unique_class, counts = np.unique(Y_train, return_counts=True)
class_priors = counts / len(Y_train)

# Calculate the accuracy scores for the training and testing sets
train_acc = accuracy_score(Y_train, Y_train_pred)
test_acc = accuracy_score(Y_test, Y_test_pred)

# Generate confusion matrix for training and testing data
train_cm = confusion_matrix(Y_train, Y_train_pred)
test_cm = confusion_matrix(Y_test, Y_test_pred)

# Print the required outputs
print("\n======= Part 2: Yale Faces Dataset =======")
print("Class Priors:")
for i, (cls, prior) in enumerate(zip(unique_class, class_priors)):
    print(f"P(y = {cls}): {prior:.4f}")
print(f"\nTesting Accuracy: {test_acc:.4f}")
print("\nTesting Confusion Matrix:")
print(test_cm)