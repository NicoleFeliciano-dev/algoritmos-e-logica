cidades,ruas = map(int,input().split())
filhos = [[] for _ in range(cidades)]

for i in range(ruas):
    e,q = map(int,input().split())

    filhos[e-1].append(q-1)
    filhos[q-1].append(e-1)

visitados = [False] * cidades

ultimo = 0
primeiro = 0

construcoes = []

for i in range(cidades):
    if not visitados[i]:
        construcoes.append(i+1)

        pilha = [i]
        visitados[i] = True

        while pilha:
            atual = pilha.pop()
            ultimo = atual

            for filho in filhos[atual]:
                if not visitados[filho]:
                    pilha.append(filho)
                    visitados[filho] = True

print(len(construcoes)-1)
for c in range(len(construcoes)-1):
    print(construcoes[c],construcoes[c+1])