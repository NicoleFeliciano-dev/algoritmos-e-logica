t = int(input())

for i in range(t):
    linha = input()
    partes = linha.split()

    vetor = []

    for k in range(len(partes)):
        vetor.append(int(partes[k]))

    vetor.sort()

    if vetor[0]+vetor[1] < vetor[2]:
        vetor[2] = vetor[0]+vetor[1]

    print(vetor[2]-vetor[0])


