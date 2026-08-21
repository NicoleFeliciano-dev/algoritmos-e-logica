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

    dp = [[False] * (n + 1) for _ in range(k + 1)]
    dp[0][0] = 0

    for j in range(k):

        for soma in range(n + 1):
            somaBinaria = contarValor(soma)

            if not dp[j][somaBinaria]:
                continue

            for valor in range(n + 1):
                valorBinario = contarValor(valor)
                if soma + valor <= n:
                    dp[j + 1][soma + valor] = contarValor

    resposta = 0

    for soma in range(n, -1, -1):
        if dp[k][soma]:
            resposta = soma
            break

    print(resposta)


