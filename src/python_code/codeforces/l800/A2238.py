t = int(input())

for i in range(t):
    limites = list(map(int,input().split()))
    arrayA = list(map(int,input().split()))
    arrayB = list(map(int,input().split()))

    custoOrdenado = limites[1]
    ordenacaoObrigatoria = False

    custoTotal = 0

    for i in range(len(arrayA)):
        if arrayA[i] < arrayB[i]:
            ordenacaoObrigatoria = True
            break
        else:
            custoTotal += arrayA[i] - arrayB[i]

    if not ordenacaoObrigatoria:
        print(custoTotal)
    else:
        custoTotal = 0

        arrayA.sort()
        arrayB.sort()

        impossivel = False

        for i in range(len(arrayA)):
            if arrayA[i] < arrayB[i]:
                impossivel = True
                break
            else:
                custoTotal += arrayA[i] - arrayB[i]

        if impossivel:
            print(-1)
        else:
            print(custoTotal+custoOrdenado)