h, m = map(int, input().split(' '))
if m >= 45:
    print(h, m-45)
else:
    if h-1 < 0:
        h = 23
        print(h, 60-(45-m))
    else:
        h -= 1
        print(h, 60-(45-m))


