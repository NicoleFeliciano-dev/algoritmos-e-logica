t = int(input())

for i in range(t):
    n = int(input())
    tamanho = len(str(n))

    valores = ""
    contagem = 0

    for k in range(tamanho,0,-1):
        base = 10**k + 1

        if n % base == 0:
            valores += f"{n // base} "
            contagem += 1


    linha_formatada = valores

    print(contagem)
    if contagem != 0:
        print(valores[:-1])
    