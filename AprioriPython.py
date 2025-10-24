from itertools import combinations

def find_L1(D, minsup):
    count = {}
    for t in D:
        for i in t:
            count[i] = count.get(i, 0) + 1
    return {frozenset([i]): c for i, c in count.items() if c >= minsup}

def apriori_gen(Lprev):
    Ck = set()
    Llist = list(Lprev)
    for i in range(len(Llist)):
        for j in range(i + 1, len(Llist)):
            l1, l2 = sorted(Llist[i]), sorted(Llist[j])
            if l1[:-1] == l2[:-1]:
                c = frozenset(l1) | frozenset(l2)
                if all(frozenset(s) in Lprev for s in combinations(c, len(c) - 1)):
                    Ck.add(c)
    return Ck

def apriori(D, minsup):
    L, Lk = [], find_L1(D, minsup)
    while Lk:
        L.append(Lk)
        Ck = apriori_gen(Lk.keys())
        count = {c: sum(1 for t in D if c.issubset(t)) for c in Ck}
        Lk = {c: v for c, v in count.items() if v >= minsup}
    return L

# ---------- MAIN ----------
D = [set(input(f"T{i+1}: ").split(',')) for i in range(int(input("Enter no. of transactions: ")))]
minsup = int(input("Enter min support count: "))
for i, Lk in enumerate(apriori(D, minsup), 1):
    for s, c in Lk.items():
        print(f"L{i}: {list(s)} => {c}")
