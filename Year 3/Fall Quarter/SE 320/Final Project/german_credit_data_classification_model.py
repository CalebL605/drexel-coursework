# Source: https://www.kaggle.com/code/heidarmirhajisadati/credit-risk-prediction-using-german-credit-data/notebook
# I manually adapted Jupyter Notebook file version to a python file for property-based fairness testing

import pandas as pd
import numpy as np
from sklearn.preprocessing import LabelEncoder, StandardScaler
from sklearn.ensemble import RandomForestClassifier

# Load and preprocess the data
def load_data():
    df = pd.read_csv("german_credit_data.csv")
    df = df.copy().drop(columns=['#'])
    df['Saving accounts'] = df['Saving accounts'].fillna('unknown')
    df['Checking account'] = df['Checking account'].fillna('unknown')

    label_encoders = {}
    for column in ['Sex', 'Housing', 'Saving accounts', 'Checking account', 'Purpose']:
        le = LabelEncoder()
        df[column] = le.fit_transform(df[column])
        label_encoders[column] = le

    df = df.replace([np.inf, -np.inf], np.nan)

    X = df.drop(columns=['Credit amount'])
    y = df['Credit amount'] > df['Credit amount'].median()

    return X, y

# Train the model 
def train_model(X, y):
    
    scaler = StandardScaler()
    X = scaler.fit_transform(X)

    model = RandomForestClassifier(n_estimators=100, random_state=42)
    model.fit(X, y)

    return model, scaler

if __name__ == "__main__":
    X, y = load_data()
    model, scaler = train_model(X, y)
