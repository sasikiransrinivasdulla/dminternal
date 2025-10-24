import math

data = [
    [1,2],
    [2,3],
    [3,5],
    [6,8]
]

def euclidean_distance(p1, p2): 
    return math.sqrt((p1[0] - p2[0])**2 + (p1[1] - p2[1])**2)

n = len(data)
matrix = [[0.0 for _ in range(n)] for _ in range(n)]

for i in range(n):
    for j in range(n):
        matrix[i][j] = round(euclidean_distance(data[i], data[j]),2)

print("Dissimilarity Matrix\n")

for row in matrix:
    print(row)
