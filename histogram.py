import pandas as pd
import matplotlib.pyplot as plt

data = {
    'Name' : ['A', 'B', 'C', 'D', 'E'],
    'Age' : [20, 21, 22, 23, 24],
    'Salary' : [20000, 22000, 24000, 26000, 28000],
    'Dept' : ['HR', 'IT', 'Test', 'Finance', 'Manager']
}

df = pd.DataFrame(data)
print(df)

# Histogram
plt.hist(df['Age'], color="skyblue", edgecolor="black")
plt.title("Age Distribution")
plt.xlabel("Age")
plt.ylabel("Count")
plt.show()

# Box plot
plt.boxplot(df['Salary'], patch_artist=True)
plt.title("Salary Distribution")
plt.ylabel("Salary")
plt.show()

# Bar chart
plt.bar(df['Name'], df['Salary'], color ="lightgreen", edgecolor="black")
plt.title("Salary By employees")
plt.xlabel("Name")
plt.ylabel("Salary")
plt.show()

#Pie chart
dept_count = df['Dept'].value_counts()
plt.pie(dept_count, labels=dept_count.index, autopct='%1.1f%%' , colors=['gold', 'lightcoral', 'lightskyblue'])
plt.title("Department Distribution")
plt.show()
