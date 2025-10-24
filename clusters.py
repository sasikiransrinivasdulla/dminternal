import math

data = [(1,1), (2,1),(4,3), (5,4), (3,3), (6,5)]
k = 2
def dist(a,b):
    return math.sqrt((a[0]-b[0])**2 + (a[1] - b[1])**2)

centers = [data[0],data[1]]

while True:
    clusters = [[],[]]
    for p in data:
        d = [dist(p,c) for c in centers]
        clusters[d.index(min(d))].append(p)
    new_centers = []
    for cluster in clusters:
        x = sum(p[0] for p in cluster)/len(cluster)
        y = sum(p[1] for p in cluster)/len(cluster)
        new_centers.append((round(x,2),round(y,2)))
    if new_centers == centers:
        break
    centers = new_centers
print("The Centers are:",centers)
print("Teh clusters:",clusters)
