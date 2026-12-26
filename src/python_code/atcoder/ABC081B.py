n = int(input())
valores = list(map(int,input().split()))

maximo = 0
rodando = True

while True:
    for i in range(n):
        if valores[i] % 2 != 0:
            rodando = False
            break
        valores[i] //= 2

    if not rodando:
        break
    
    maximo += 1

print(maximo)