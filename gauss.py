# Naive Bayesian Classification Example using Iris Dataset

import pandas as pd
from sklearn.model_selection import train_test_split
from sklearn.naive_bayes import GaussianNB
from sklearn.metrics import accuracy_score, confusion_matrix
from sklearn.datasets import load_iris

# Step 1: Load dataset
iris = load_iris()
X = iris.data      # Features
y = iris.target    # Labels

# Step 2: Split data into training and testing sets (70% train, 30% test)
X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=0.3, random_state=42)

# Step 3: Create Gaussian Naive Bayes model
model = GaussianNB()

# Step 4: Train the model
model.fit(X_train, y_train)

# Step 5: Make predictions on test data
y_pred = model.predict(X_test)

# Step 6: Evaluate model
accuracy = accuracy_score(y_test, y_pred)
cm = confusion_matrix(y_test, y_pred)

# Step 7: Display results
print("Accuracy:", round(accuracy, 2))
print("Confusion Matrix:\n", cm)

