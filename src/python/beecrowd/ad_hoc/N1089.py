inteiros = int(input())

while inteiros != 0:
    total_picos = 0
    indice = -1;

    magnitudes = input()

    partes = magnitudes.split()
    picos = []

    for i in range(inteiros):
        picos.append(int(partes[i]))

    if picos[0] > picos[1]:
        indice = 0
    else:
        indice = 1

    multiplicador = 1

    if picos[inteiros-1] < picos[0]:
        if indice == 0:
            multiplicador = 2
    else:
        if indice == 1:
            multiplicador = 2

    for i in range(multiplicador):
        picos.append(int(partes[i]))
    #if len(picos) % 2 != 0:
    #    picos.append(int(partes[1]))

    valor_anterior = picos[0]
    indice_anterior = indice

    for i in range(len(picos)):
        if valor_anterior > picos[i]:
            indice = 0
        elif valor_anterior < picos[i]:
            indice = 1

        if indice_anterior != indice:
            total_picos += 1

        valor_anterior = picos[i]
        indice_anterior = indice

    print(total_picos)
    inteiros = int(input())