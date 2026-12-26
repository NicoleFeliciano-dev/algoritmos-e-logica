import sys

def main():
    dados = sys.stdin.read().split()
    if not dados:
        return
    
    n = int(dados[0])
    m = int(dados[1])

    filhos = [[] for _ in range(n)]
    ind = 2

    for _ in range(m):
        e = int(dados[ind])
        q = int(dados[ind+1])

        ind += 2

        filhos[e-1].append(q-1)
        filhos[q-1].append(e-1)

    nivel = 0
    index = 0

    pilha = [0]

    visitados = [False] * n
    visitados[0] = True

    caminho = []
    pais = [-1] * n

    while index < len(pilha):
        atual = pilha[index]

        if atual + 1 == n:
            break

        for filho in filhos[atual]:
            if not visitados[filho]:
                visitados[filho] = True
                pais[filho] = atual
                pilha.append(filho)

        index += 1

    valor = n-1

    while True:
        caminho.insert(0,str(valor+1))
        valor = pais[valor]

        if valor == -1:
            break

    if not caminho or caminho[0] != '1':
        print('IMPOSSIBLE')
    else:
        print(len(caminho))
        print(" ".join(caminho))

if __name__ == '__main__':
    main()