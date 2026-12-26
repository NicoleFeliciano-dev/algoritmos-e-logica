import sys

def main():
    dados = sys.stdin.read().split()
    if not dados:
        return
    
    n = int(dados[0])
    m = int(dados[1])

    amizades = [[] for _ in range(n)]
    ind = 2

    for _ in range(m):
        e = int(dados[ind])
        q = int(dados[ind+1])

        ind += 2
        
        amizades[e-1].append(q-1)
        amizades[q-1].append(e-1)

    times = ['1'] * n
    visitados = [False] * n

    possivel = True

    for i in range(n):
        if not visitados[i]:
            visitados[i] = True
            index = 0

            time_atual = '1'

            pilha = [i]
            visitados[i] = True

            while index < len(pilha) and possivel:
                atual = pilha[index]

                if times[atual] == '1':
                    time_atual = '2'
                else:
                    time_atual = '1'

                for filho in amizades[atual]:
                    if visitados[filho] and times[filho] != time_atual:
                        possivel = False
                        break

                    if not visitados[filho]:
                        visitados[filho] = True
                        pilha.append(filho)
                        times[filho] = time_atual

                index += 1
            

    if not possivel:
        print('IMPOSSIBLE')
    else:
        print(" ".join(times))

if __name__ == '__main__':
    main()