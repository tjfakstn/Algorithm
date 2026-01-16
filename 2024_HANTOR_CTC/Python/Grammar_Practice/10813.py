# n, m = map(int, input().split(' '))
# print(n, m)
# busket = [i for i in range(1, n+1)]
# print(*busket)
# for i in m:
#     a, b = map(int, input().split())
#     busket.insert(a-1, b)
#     busket.insert(b-1, a)

# print(*busket)

# test = [1, 2, 3, 4]
# print(*test)

n, m=map(int, input().split())
box = [i for i in range(1,n+1)]

for _ in range(m):
    i, j = map(int, input().split())
    temp = box[i-1]
    box[i-1]=box[j-1]
    box[j-1]=temp

for b in box:
  print(b, end=' ')