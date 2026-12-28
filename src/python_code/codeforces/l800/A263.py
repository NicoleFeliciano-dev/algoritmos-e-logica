matriz = []

linha = 0
coluna = 0

for _ in range(5):
    linhas = list(map(int,input().split()))

    for i in range(5):
        if linhas[i] != 0:
            linha = i
            coluna = len(matriz)

    matriz.append(linha)

print(abs(2-linha)+abs(2-coluna))