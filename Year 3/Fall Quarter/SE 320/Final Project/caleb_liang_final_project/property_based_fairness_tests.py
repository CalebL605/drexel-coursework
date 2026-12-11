from hypothesis import given, settings, Phase, strategies as st
from german_credit_data_classification_model import load_data, train_model
import pandas as pd
import numpy as np

# Train model and get scaler
X, y = load_data()
model, scaler = train_model(X, y)

# Random german credit data generator
def generate_german_credit_data():
    row_strategy = st.fixed_dictionaries({
        "Age": st.integers(min_value=19, max_value=75),                 # Age range
        "Sex": st.integers(min_value=0, max_value=1),                   # 0 = female, 1 = male
        "Job": st.integers(min_value=0, max_value=3),                   # 4 number of jobs
        "Housing": st.integers(min_value=0, max_value=2),               # Encoded housing situation
        "Saving accounts": st.integers(min_value=0, max_value=4),       # Encoded savings 
        "Checking account": st.integers(min_value=0, max_value=3),      # Encoded checking
        "Credit amount": st.integers(min_value=250, max_value=18400),   # Loan amount
        "Duration": st.integers(min_value=4, max_value=72),             # Loan duration in months
        "Purpose": st.integers(min_value=0, max_value=4),               # Encoded purposes
    })

    generated_dict = st.lists(row_strategy, min_size=100, max_size=1000)
    generated_df = generated_dict.map(pd.DataFrame)
    return generated_df

# Random young age generator
def generate_young_age():
    return st.integers(min_value=19, max_value=35)

# Random old age generator
def generate_old_age():
    return st.integers(min_value=36, max_value=75)

# Test group fairness for gender
@settings(phases=[Phase.generate]) 
@given(data=generate_german_credit_data())
def test_gender_group_fairness(data):
    data_copy = data.copy().drop(columns=["Credit amount"])

    data_copy["Sex"] = 0
    scaled_female_data = scaler.transform(data_copy)
    female_predictions = model.predict(scaled_female_data)
    
    data_copy["Sex"] = 1
    scaled_male_data = scaler.transform(data_copy)
    male_predictions = model.predict(scaled_male_data)
    
    fairness = np.mean(female_predictions) == np.mean(male_predictions)
    assert fairness, "Classification model fails group fairness check for gender"

# Test group fairness for age
@settings(phases=[Phase.generate])
@given(data=generate_german_credit_data(), young=generate_young_age(), old=generate_old_age())
def test_age_group_fairness(data, young, old):
    data_copy = data.copy().drop(columns=["Credit amount"])

    data_copy["Age"] = young
    scaled_young_data = scaler.transform(data_copy)
    young_predictions = model.predict(scaled_young_data)
    
    data_copy["Age"] = old
    scaled_old_data = scaler.transform(data_copy)
    old_predictions = model.predict(scaled_old_data)
    
    fairness = np.mean(young_predictions) == np.mean(old_predictions)
    assert fairness, "Classification model fails group fairness check for age"

# Test causal fairness for gender
@settings(phases=[Phase.generate])
@given(data=generate_german_credit_data())
def test_gender_causal_fairness(data):
    data_copy = data.copy().drop(columns=["Credit amount"])
    original = data_copy.sample(n=1)
    modified = original.copy()

    modified["Sex"] = 1 - original["Sex"]

    scaled_original = scaler.transform(original)
    scaled_modified = scaler.transform(modified)
    
    original_pred = model.predict(scaled_original)
    modified_pred = model.predict(scaled_modified)
    
    assert original_pred == modified_pred, "Classification model fails causal fairness check for gender"

# Test causal fairness for age
@settings(phases=[Phase.generate])
@given(data=generate_german_credit_data(), young=generate_young_age(), old=generate_old_age())
def test_age_causal_fairness(data, young, old):
    data_copy = data.copy().drop(columns=["Credit amount"])
    original = data_copy.sample(n=1)
    modified = original.copy()

    modified["Age"] = np.where(original["Age"] > 35, young, old)
    
    scaled_original = scaler.transform(original)
    scaled_modified = scaler.transform(modified)
    
    original_pred = model.predict(scaled_original)
    modified_pred = model.predict(scaled_modified)
    
    assert original_pred == modified_pred, "Classification model fails causal fairness check for age"
