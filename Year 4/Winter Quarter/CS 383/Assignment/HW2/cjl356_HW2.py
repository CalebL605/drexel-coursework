import sys
import numpy as np
import pandas as pd
from sklearn.linear_model import LinearRegression
from sklearn.model_selection import train_test_split

# Root Mean Squared Error implementation
def rmse(y_true, y_pred):
    return np.sqrt(np.mean((y_true - y_pred) ** 2))

# Symmetric Mean Absolute Percentage Error implementation
def smape(y_true, y_pred):
    numerator = np.abs(y_true - y_pred)
    denominator = np.abs(y_true) + np.abs(y_pred)
    return np.mean(numerator / denominator)

# Main function
def main(csv_path):
    # Load the CSV file into a pandas DataFrame
    data = pd.read_csv(csv_path)

    # Get the features(X) and target(y)
    X = data.iloc[:, 0:6]
    y = data.iloc[:, 6]

    # Preprocess categorical & binary variables using one-hot encoding
    X = pd.get_dummies(X, columns=["sex", "smoker", "region"], drop_first=True)

    # Split data into train and test sets (2/3 train, 1/3 test, seed=0, shuffled)
    X_train, X_test, y_train, y_test = train_test_split(
        X,
        y,
        test_size=1/3,
        random_state=0,
        shuffle=True
    )

    # Create and train the Linear Regression model with bias term
    model = LinearRegression(fit_intercept=True)
    model.fit(X_train, y_train)

    # Make predictions
    y_train_pred = model.predict(X_train)
    y_test_pred = model.predict(X_test)

    # Evaluate predictions
    # Find RMSE
    train_rmse = rmse(y_train, y_train_pred)
    test_rmse = rmse(y_test, y_test_pred)
    # Find SMAPE
    train_smape = smape(y_train, y_train_pred)
    test_smape = smape(y_test, y_test_pred)

    # Output results
    print("===== Linear Regression Results =====")
    print(f"Training RMSE: {train_rmse:.2f}")
    print(f"Testing RMSE : {test_rmse:.2f}")
    print()
    print(f"Training SMAPE: {train_smape * 100:.2f}%")
    print(f"Testing SMAPE : {test_smape * 100:.2f}%")

    # Print parameters of the model
    print("\nBias:", model.intercept_)
    print("Number of Weights:", len(model.coef_))

# Entry point
if __name__ == "__main__":
    # Command-line argument parsing
    if len(sys.argv) != 2:
        print("Usage: python cjl356_HW2.py <insurance.csv>")
        sys.exit(1)

    # Run main function with provided CSV path
    main(sys.argv[1])