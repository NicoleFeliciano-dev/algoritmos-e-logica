n = int(input())

for i in range(n):
    linha = input()

    vetor = list(linha)
    alteracoes = 0

    for k in range(len(linha)):
        valorAtual = vetor[k]

        if valorAtual == "u":
            if k > 0 and k < len(linha) - 1:
                if vetor[k+1] != "s":
                    alteracoes += 1
                    vetor[k+1] = 's'
            else:
                alteracoes += 1
                vetor[k] = 's'

    
    print(alteracoes)