t = int(input())

for c in range(t):
    partes = input().split()
    aTamanho = int(partes[0])
    bTamanho = int(partes[1])

    montA = list(map(int,input().split()))
    montB = list(map(int,input().split()))

    indexA = 0
    indexB = 0

    fim = False
    vez = 0

    intervaloA = 0
    intervaloB = 0

    for a in range(aTamanho):
        montanhaAtual = montA[a]

        if a < aTamanho-1:
            if montanhaAtual >= montA[a+1]:
                intervaloA += montanhaAtual-montA[a+1]+1
        else:
            intervaloA += montanhaAtual

    for b in range(bTamanho):
        montanhaAtual = montB[b]

        if b < bTamanho-1:
            if montanhaAtual >= montB[b+1]:
                intervaloB += montanhaAtual-montB[b+1]+1
        else:
            intervaloB += montanhaAtual

    if intervaloA >= intervaloB:
        print(1)
    else:
        print(2)




