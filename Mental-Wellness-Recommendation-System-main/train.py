import pandas as pd
import numpy as np
from sklearn.model_selection import train_test_split, GridSearchCV
from sklearn.ensemble import RandomForestClassifier
from sklearn.metrics import classification_report, accuracy_score
from sklearn.preprocessing import LabelEncoder
from imblearn.over_sampling import SMOTE
import joblib

# Load the dataset
df = pd.read_csv("mental_health_dataset.csv")

# Encode labels
le = LabelEncoder()
df["Label"] = le.fit_transform(df["Label"])

# Features and labels
X = df.drop("Label", axis=1)
y = df["Label"]

# Handle class imbalance with SMOTE
smote = SMOTE(random_state=42)
X_resampled, y_resampled = smote.fit_resample(X, y)

# Train/test split
X_train, X_test, y_train, y_test = train_test_split(X_resampled, y_resampled, test_size=0.2, random_state=42)

# Hyperparameter tuning
param_grid = {
    "n_estimators": [50, 100, 200],
    "max_depth": [None, 10, 20],
    "min_samples_split": [2, 5],
    "min_samples_leaf": [1, 2]
}
model = RandomForestClassifier(random_state=42, class_weight="balanced")
grid_search = GridSearchCV(model, param_grid, cv=5, scoring="accuracy", n_jobs=-1)
grid_search.fit(X_train, y_train)

# Best model
best_model = grid_search.best_estimator_
print("Best Parameters:", grid_search.best_params_)

# Evaluate
y_pred = best_model.predict(X_test)
y_pred_labels = le.inverse_transform(y_pred)
y_test_labels = le.inverse_transform(y_test)
print("Accuracy:", accuracy_score(y_test, y_pred))
print("Classification Report:\n", classification_report(y_test_labels, y_pred_labels))

# Save model and label encoder
joblib.dump(best_model, "mental_health_model.pkl")
joblib.dump(le, "label_encoder.pkl")

# Test with sample inputs to verify varied predictions
test_answers = np.array([
    [3, 1, 0, 0, 0, 0, 0],  # Likely Anxiety
    [0, 3, 0, 0, 0, 0, 0],  # Likely Stress
    [0, 0, 3, 0, 0, 0, 0],  # Likely Suicide
    [0, 0, 0, 3, 0, 0, 0],  # Likely Addiction
    [0, 0, 0, 0, 3, 0, 0],  # Likely Loneliness
    [0, 0, 0, 0, 0, 3, 0],  # Likely Personality
    [0, 0, 0, 0, 0, 0, 3],  # Likely Sleep
])
predictions = best_model.predict(test_answers)
print("Sample Predictions:", le.inverse_transform(predictions))