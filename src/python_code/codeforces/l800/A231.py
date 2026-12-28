n = int(input())
cont = 0

for _ in range(n):
    respostas = list(map(int,input().split()))
    quant = 0

    for r in respostas:
        quant += r

    if quant > 1:
        cont += 1

print(cont)
    