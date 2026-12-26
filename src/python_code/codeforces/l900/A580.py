n = int(input())
valores = list(map(int,input().split()))

maximo = 1
atual = 1

for i in range(1,n):
    if valores[i] < valores[i-1]:
        atual = 0

    atual += 1
    
    if atual > maximo:
        maximo = atual

print(maximo)

