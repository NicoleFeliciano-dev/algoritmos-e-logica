livros, tempo = map(int,input().split())
tempo_para_cada = list(map(int,input().split()))

maximo = 0
atual = 0

index_parada = 0
tempo_atual = 0

for i in range(livros):
    while tempo_atual + tempo_para_cada[i] > tempo:
        tempo_atual -= tempo_para_cada[index_parada]
        
        atual -= 1 
        index_parada += 1

    tempo_atual += tempo_para_cada[i]
    atual += 1

    if atual > maximo:
        maximo = atual

print(maximo)
