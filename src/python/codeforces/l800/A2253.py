t = int(input())

for i in range(t):
    n = int(input())
    maiorCarta = n+1
    
    primo = True
    raiz = maiorCarta**(1/2)

    if n > 2:
        if maiorCarta % 2 == 0:
            primo = False
        else:
            for k in range(3,int(raiz+1),2):
                if maiorCarta % k == 0:
                    primo = False
                    break

    if primo:
        print("YES")
    else:
        print("NO")



