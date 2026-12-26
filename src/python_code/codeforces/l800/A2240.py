t = int(input())

def contarValor(num):
    linha = bin(num)[2:]
    soma = linha.count('1')
    return soma

for i in range(t):
    linha = input()
    partes = linha.split()

    n = int(partes[0])
    k = int(partes[1])

    maiorBin = 0
    custo = 1

    while n > 0:
        quantidadePossivel = n / custo 
        quantidade = 0

        if quantidadePossivel > k:
            quantidade = k
        else:
            quantidade = quantidadePossivel

        maiorBin += quantidade

        n -= quantidade * custo
        custo *= 2

    print(int(maiorBin))

    

        


    


