t = int(input())

for c in range(t):
    tamanho = int(input())
    mapa = list(map(int,input().split()))

    n = 0
    p = 0

    if tamanho % 2 == 0:
        for i in range(len(mapa)):
            if mapa[i] > 0:
                p += 1
            else:
                n += 1

        if tamanho > 2:
            if abs(p-n)%4 == 0:
                print("YES")
            else:
                print("NO")
        else:
            if p == n:
                print("YES")
            else:
                print("NO")
    else:
        print("NO")

    
